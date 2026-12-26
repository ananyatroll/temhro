import { PptxViewer, RECOMMENDED_ZIP_LIMITS } from '@aiden0z/pptx-renderer'
import { drawOldPictures } from './pictures.js'
import { bookOf, desk, run } from './shared.js'

const kind = new URLSearchParams(location.search).get('kind')

run(async bytes => {
  const pages = desk()
  if (kind === 'ppt') {
    const read = new DOMParser().parseFromString(new TextDecoder().decode(bytes), 'text/html')
    pages.append(...[...read.body.children].map(node => document.importNode(node, true)))
    drawOldPictures(pages)
    return bookOf([...pages.querySelectorAll('.slide')], pages.querySelector('.slide').offsetHeight)
  }
  pages.style.width = '960px'
  const show = await PptxViewer.open(bytes, pages, { renderMode: 'slide', zipLimits: RECOMMENDED_ZIP_LIMITS, pdfjs: false, lazySlides: true, lazyMedia: true })
  return { element: pages, count: show.slideCount, width: () => 960, height: () => 960 * show.slideHeight / show.slideWidth, show: i => show.goToSlide(i) }
})
