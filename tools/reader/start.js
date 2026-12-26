// Written so that even the oldest phone can read it
var name = (/[?&]script=(word|slides|rtf)(&|$)/.exec(location.search) || [])[1]
document.addEventListener('error', function (event) { if (event.target.tagName === 'IMG') event.target.style.visibility = 'hidden' }, true)
var script = document.createElement('script')
script.async = false
script.src = name + '.js'
document.body.appendChild(script)
