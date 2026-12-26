import { renderAsync } from 'docx-preview'
import JSZip from 'jszip'
import { drawOldPictures } from './pictures.js'
import { bookOf, desk, run } from './shared.js'

const kind = new URLSearchParams(location.search).get('kind')

async function docx(bytes) {
  const pages = desk()
  await renderAsync(bytes, pages, null, { renderAltChunks: false, useBase64URL: true, experimental: true, ignoreLastRenderedPageBreak: false })
  drawOldPictures(pages)
  return bookOf([...pages.querySelectorAll('section.docx')])
}

/** Pages the app made ready itself. Only their words and looks are taken over, never anything that runs. */
function html(text) {
  const read = new DOMParser().parseFromString(text, 'text/html')
  read.querySelectorAll('script, iframe, object, embed, link, meta, base').forEach(node => node.remove())
  const sheet = document.createElement('div')
  sheet.className = 'sheet'
  read.querySelectorAll('style').forEach(style => sheet.append(document.importNode(style, true)))
  sheet.append(...[...read.body.childNodes].map(node => document.importNode(node, true)))
  desk().append(sheet)
  drawOldPictures(sheet)
  // White letters stood on a dark cell, which this kind of file does not bring along
  for (const text of sheet.querySelectorAll('span')) if (getComputedStyle(text).color === 'rgb(255, 255, 255)') text.style.background = '#333'
  return bookOf([sheet], 1056)
}

const byName = (node, name) => node.getElementsByTagName(name)

/** OpenDocument text, as LibreOffice and Google Docs save it. */
async function odt(bytes) {
  const zip = await JSZip.loadAsync(bytes)
  const parse = async name => zip.file(name) && new DOMParser().parseFromString(await zip.file(name).async('string'), 'application/xml')
  const content = await parse('content.xml')
  const looks = {}
  for (const part of [await parse('styles.xml'), content]) if (part) for (const style of byName(part, 'style:style')) {
    const css = { ...looks[style.getAttribute('style:parent-style-name')] }
    for (const kind of ['style:text-properties', 'style:paragraph-properties']) for (const node of byName(style, kind)) for (const { name, value } of node.attributes) {
      const property = name.replace(/^fo:/, '')
      if (/^(font-size|font-weight|font-style|color|background-color|text-align|text-indent|margin(-\w+)?)$/.test(property)) css[property] = value.replace(/^start$/, 'left').replace(/^end$/, 'right')
      if (name === 'style:font-name') css['font-family'] = `"${value.replace(/["\\]/g, '')}"`
      if (name === 'style:text-underline-style' && value !== 'none') css['text-decoration'] = 'underline'
    }
    looks[style.getAttribute('style:name')] = css
  }
  const sheet = document.createElement('div')
  sheet.className = 'sheet'
  const tags = { 'text:p': 'p', 'text:h': 'h', 'text:span': 'span', 'text:list': 'ul', 'text:list-item': 'li', 'table:table': 'table', 'table:table-row': 'tr', 'table:table-cell': 'td', 'text:a': 'span' }
  const walk = async (from, to) => {
    for (const node of from.childNodes) {
      if (node.nodeType === 3) { to.append(node.data); continue }
      if (node.nodeType !== 1 || /^(text:sequence-decls|office:annotation|text:tracked-changes)$/.test(node.nodeName)) continue
      if (node.nodeName === 'text:s') { to.append('\u00a0'.repeat(Math.min(+node.getAttribute('text:c') || 1, 200))); continue }
      if (node.nodeName === 'text:tab') { to.append('\u00a0\u00a0\u00a0\u00a0'); continue }
      if (node.nodeName === 'text:line-break') { to.append(document.createElement('br')); continue }
      if (node.nodeName === 'draw:image') {
        const file = zip.file(node.getAttribute('xlink:href') || '')
        if (file) {
          const picture = document.createElement('img')
          const type = file.name.split('.').pop().toLowerCase()
          picture.src = `data:image/${type === 'jpg' ? 'jpeg' : type === 'svg' ? 'svg+xml' : type};base64,${await file.async('base64')}`
          const frame = node.parentNode
          picture.style.width = frame.getAttribute('svg:width') || ''
          to.append(picture)
        }
        continue
      }
      let tag = tags[node.nodeName]
      if (tag === 'h') tag = `h${Math.min(+node.getAttribute('text:outline-level') || 1, 6)}`
      const made = tag ? document.createElement(tag) : to
      if (tag) {
        Object.entries(looks[node.getAttribute('text:style-name') || node.getAttribute('table:style-name')] || {}).forEach(([name, value]) => made.style.setProperty(name, value))
        if (tag === 'p') { made.style.minHeight = '1em'; if (!made.style.margin) made.style.margin = made.style.margin || '0' }
        if (tag === 'table') made.style.cssText += 'border-collapse:collapse;width:100%'
        if (tag === 'td') { made.style.cssText += 'border:1px solid #999;padding:4px'; made.colSpan = +node.getAttribute('table:number-columns-spanned') || 1 }
        to.append(made)
      }
      await walk(node, made)
    }
  }
  await walk(byName(content, 'office:text')[0], sheet)
  desk().append(sheet)
  return bookOf([sheet], 1056)
}

run(bytes => ({ docx, odt, html: () => html(new TextDecoder().decode(bytes)) })[kind](bytes))
