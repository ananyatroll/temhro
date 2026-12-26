import * as emf from 'rtf.js/dist/EMFJS.bundle.js'
import * as wmf from 'rtf.js/dist/WMFJS.bundle.js'

export const EMFJS = emf.Renderer ? emf : emf.default
export const WMFJS = wmf.Renderer ? wmf : wmf.default
EMFJS.loggingEnabled(false)
WMFJS.loggingEnabled(false)
