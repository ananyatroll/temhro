import { EMFJS } from './metafiles.js'
import { WMFJS } from './metafiles.js'

/** Clipart from old Office is a list of drawing steps, which a phone cannot show itself. Here it becomes an SVG. */
export function drawOldPictures(where) {
  for (const picture of where.querySelectorAll('img[src^="data:"]')) {
    const code = picture.src.slice(picture.src.indexOf(',') + 1)
    const start = code.slice(0, 80)
    const isWmf = start.startsWith('183G') || start.startsWith('AQAJAA')
    const isEmf = start.startsWith('AQAAA')
    if (!isWmf && !isEmf) continue
    try {
      const bytes = Uint8Array.from(atob(code), letter => letter.charCodeAt(0))
      const view = new DataView(bytes.buffer)
      const at = place => isWmf ? view.getInt16(place, true) : view.getInt32(place, true)
      const [left, top, right, bottom] = isWmf ? (start.startsWith('183G') ? [6, 8, 10, 12].map(at) : [0, 0, 1000, 1000]) : [8, 12, 16, 20].map(at)
      const wide = Math.max(1, Math.abs(right - left)), high = Math.max(1, Math.abs(bottom - top))
      const size = { width: '100%', height: '100%', xExt: wide, yExt: high, wExt: wide, hExt: high, mapMode: 8 }
      const made = new (isWmf ? WMFJS : EMFJS).Renderer(bytes.buffer).render(size)
      const holder = document.createElement('span')
      holder.style.cssText = picture.style.cssText
      if (!holder.style.position) holder.style.display = 'inline-block'
      if (!holder.style.width) holder.style.width = `${picture.width > 24 ? picture.width : 200}px`
      if (!holder.style.height) holder.style.height = `${picture.height > 24 ? picture.height : 150}px`
      made.setAttribute('width', '100%')
      made.setAttribute('height', '100%')
      holder.append(made)
      picture.replaceWith(holder)
      // Many of these say the wrong size, so what was really drawn decides
      const drawn = made.getBBox()
      if (drawn.width > 1 && drawn.height > 1) made.setAttribute('viewBox', [drawn.x, drawn.y, drawn.width, drawn.height].join(' '))
    } catch (error) {
      picture.style.visibility = 'hidden'
    }
  }
}
