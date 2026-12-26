import { build } from 'esbuild'
import { cpSync, mkdirSync, readFileSync, writeFileSync } from 'node:fs'

/** Small repairs to the libraries while they are packed. Each one must still fit, or the build stops. */
const repairs = {
  name: 'repairs',
  setup(builder) {
    const change = (text, from, to) => { if (!text.includes(from)) throw new Error(`Not found: ${from}`); return text.replaceAll(from, to) }
    // A picture without its usual parts is left out, instead of the whole document
    builder.onLoad({ filter: /docx-preview\.m?js$/ }, ({ path }) => ({
      contents: change(readFileSync(path, 'utf8'), 'element(elem, localName) {\n', 'element(elem, localName) {\n        if (!elem) return null;\n').replace('attr(elem, localName) {\n', 'attr(elem, localName) {\n        if (!elem) return null;\n')
    }))
    // The tables of old alphabets are 2 MB, and every phone already has them as TextDecoder
    builder.onLoad({ filter: /RTFJS\.bundle\.js$/ }, ({ path }) => {
      let text = readFileSync(path, 'utf8')
      const from = text.indexOf('/***/ "./node_modules/codepage/cptable.js":')
      const to = text.indexOf('/***/ "./src/rtfjs/Document.ts":')
      if (from < 0 || to < from) throw new Error('The tables have moved')
      text = text.slice(0, from) + '"./node_modules/codepage/cputils.js": ((module) => { module.exports = window.alphabets }),\n' + text.slice(to)
      return { contents: text }
    })
  }
}

const out = '../../app/src/main/assets/reader'
mkdirSync(out, { recursive: true })
await build({
  entryPoints: { word: 'word.js', slides: 'slides.js', rtf: 'rtf.js' }, bundle: true, minify: true, format: 'iife', target: 'chrome70', outdir: out,
  define: { 'process.env.NODE_ENV': '"production"', 'import.meta.url': '"https://reader.invalid/"' }, external: ['pdfjs-dist', 'pdfjs-dist/*'], legalComments: 'none', plugins: [repairs]
})
for (const file of ['index.html', 'start.js']) cpSync(file, `${out}/${file}`)
const texts = {
  'docx-preview (Apache-2.0)': 'docx-preview/LICENSE',
  'pptx-renderer (Apache-2.0)': '@aiden0z/pptx-renderer/THIRD_PARTY_NOTICES.md',
  'echarts (Apache-2.0)': 'echarts/NOTICE',
  'zrender (BSD-3-Clause)': 'zrender/LICENSE',
  'jszip (MIT)': 'jszip/LICENSE.markdown',
  'mtx-decompressor (MPL-2.0)': '@aiden0z/pptx-renderer/licenses/mtx-decompressor-MPL-2.0.txt',
  'rtf.js (MIT)': 'rtf.js/dist/RTFJS.bundle.min.js.LICENSE.txt'
}
writeFileSync(`${out}/licenses.txt`, Object.entries(texts).map(([name, file]) => `${name}\n\n${readFileSync(`node_modules/${file}`, 'utf8')}`).join('\n\n----------\n\n'))
