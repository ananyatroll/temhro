const special = { 10000: 'macintosh', 932: 'shift_jis', 936: 'gbk', 949: 'euc-kr', 950: 'big5', 874: 'windows-874', 65001: 'utf-8', 20866: 'koi8-r' }
const made = {}

window.alphabets = new Proxy({}, {
  get(_, page) {
    if (typeof page !== 'string' || !/^\d+$/.test(page)) return undefined
    return made[page] ??= {
      dec: new Proxy({}, {
        get(_, code) {
          const number = +code
          const bytes = number > 255 ? [number >> 8, number & 255] : [number]
          let decoder
          try { decoder = new TextDecoder(special[page] || `windows-${page}`) } catch (error) { decoder = new TextDecoder('windows-1252') }
          const text = decoder.decode(new Uint8Array(bytes))
          return number > 255 && (text.length !== 1 || text === '\ufffd') ? undefined : text
        }
      })
    }
  }
})
