export const pages = document.getElementById('pages')
const options = new URLSearchParams(location.search)
const isCalm = window.matchMedia('(prefers-reduced-motion: reduce)').matches
const GAP = 48
let book, now = 0

/** Every page fills the width of the phone, whatever paper it was made for. A slide is also never higher than the screen, for a phone on its side. */
function place() {
  let scale = window.innerWidth / book.width(now)
  if (options.get('script') === 'slides') scale = Math.min(scale, window.innerHeight / book.height(now))
  pages.style.width = `${book.width(now) * scale}px`
  pages.style.height = `${book.height(now) * scale}px`
  book.element.style.transform = `scale(${scale})`
}

/** The app only hears how many pages there are, or that it did not work, through the title of the page. */
export function run(draw) {
  document.title = 'drawing'
  const fail = error => { console.error(error); if (!book) document.title = 'failed' }
  window.addEventListener('unhandledrejection', event => fail(event.reason))
  if (options.get('dark') === '1') pages.style.filter = 'brightness(.85)'
  fetch('file').then(answer => answer.arrayBuffer()).then(draw).then(async made => {
    if (!made.count) throw new Error('No pages')
    await made.show(0)
    book = made
    place()
    window.addEventListener('resize', place)
    window.show = async page => {
      const next = Math.min(Math.max(page, 1), book.count) - 1
      if (next === now) return
      const way = next > now ? 1 : -1
      now = next
      await book.show(now)
      if (now !== next) return
      place()
      window.scrollTo(0, 0)
      if (!isCalm) pages.animate([{ transform: `translateX(${32 * way}px)`, opacity: 0.2 }, { transform: 'none', opacity: 1 }], { duration: 220, easing: 'cubic-bezier(.2,.8,.2,1)' })
    }
    document.title = `ready ${book.count}`
  }).catch(fail)
}

/** Lets the words of one long sheet run on over pages of the same height. The browser breaks them like newspaper columns, so no line is cut in two. */
function split(sheet, high) {
  const isEdge = node => /^(HEADER|FOOTER)$/.test(node.tagName)
  const body = [...sheet.children].filter(node => !isEdge(node) && node.tagName !== 'STYLE')
  const one = () => [{ sheet, high, turn: () => {} }]
  if (!body.length || sheet.offsetHeight <= high + 4) return one()
  // Other letters than on the computer make a page a few lines longer. Slightly smaller they fit again
  if (sheet.tagName === 'SECTION' && sheet.offsetHeight < high * 1.25) {
    for (const size of [0.96, 0.92, 0.88, 0.84]) {
      body.forEach(node => { node.style.zoom = size })
      if (sheet.offsetHeight <= high + 4) return one()
    }
    body.forEach(node => { node.style.zoom = '' })
  }
  const look = getComputedStyle(sheet)
  const wide = sheet.clientWidth - parseFloat(look.paddingLeft) - parseFloat(look.paddingRight)
  const clip = document.createElement('div')
  body[0].before(clip)
  const hasColumns = body.length === 1 && +getComputedStyle(body[0]).columnCount > 1
  const flow = hasColumns ? body[0] : document.createElement('div')
  if (!hasColumns) flow.append(...body)
  clip.append(flow)
  sheet.style.minHeight = '0'
  clip.style.cssText = 'overflow:hidden;height:0;flex:none'
  const room = Math.max(high - sheet.offsetHeight, high / 3)
  clip.style.height = `${room}px`
  sheet.style.height = `${high}px`
  const gap = hasColumns ? parseFloat(getComputedStyle(flow).columnGap) || 16 : GAP
  flow.style.cssText += `;height:${room}px;width:${wide}px;column-gap:${gap}px;column-fill:auto;${hasColumns ? '' : `column-width:${wide}px`}`
  for (const node of flow.querySelectorAll('[style*="break"]')) for (const side of ['breakBefore', 'breakAfter']) if (/page|always|left|right/.test(node.style[side])) node.style[side] = 'column'
  for (const picture of flow.querySelectorAll('img, svg')) picture.style.maxHeight = `${room - 8}px`
  const count = Math.max(1, Math.round((flow.scrollWidth + gap) / (wide + gap)))
  return Array.from({ length: count }, (_, i) => ({ sheet, high, turn: () => { flow.style.transform = `translateX(${-i * (wide + gap)}px)` } }))
}

/** A book out of sheets that are all drawn already. [high] is the height of the paper when the sheet does not say it. */
export function bookOf(sheets, high) {
  const all = sheets.flatMap(sheet => split(sheet, high || parseFloat(getComputedStyle(sheet).minHeight) || sheet.offsetHeight))
  const widths = new Map(sheets.map(sheet => [sheet, sheet.offsetWidth]))
  sheets.forEach(sheet => { sheet.style.display = 'none' })
  let shown
  return {
    element: pages.firstElementChild, count: all.length,
    width: i => widths.get(all[i].sheet), height: i => all[i].high,
    show(i) {
      if (shown) shown.style.display = 'none'
      shown = all[i].sheet
      shown.style.display = ''
      all[i].turn()
    }
  }
}

/** The place where sheets are drawn, as wide as their paper and made smaller afterwards. */
export function desk() {
  const made = document.createElement('div')
  made.id = 'desk'
  pages.append(made)
  return made
}
