import './alphabets.js'
import * as rtf from 'rtf.js/dist/RTFJS.bundle.js'
import { bookOf, desk, run } from './shared.js'

const RTFJS = rtf.Document ? rtf : rtf.default

run(async bytes => {
  RTFJS.loggingEnabled(false)
  const parts = await new RTFJS.Document(bytes, {}).render()
  const sheet = document.createElement('div')
  sheet.className = 'sheet'
  sheet.append(...parts)
  desk().append(sheet)
  return bookOf([sheet], 1056)
})
