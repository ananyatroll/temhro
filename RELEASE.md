# Temhiro release

Website keeps signed 4.6 until a signed APK from the ORIGINAL keystore exists.
Never replace website temhiro.apk with a debug APK or a new-keystore APK:
Android refuses it as an update and users would have to uninstall first.

## Debug build (testing only)
Push to main, or Actions > Build Temhiro > Run workflow > debug.
Download artifact temhiro-apk-<sha>. Check apk-verification.txt for
version, size, sha256 and lesson count.

## Signed release (when original keystore is recovered)
GitHub repo > Settings > Secrets and variables > Actions > New repository secret.
Add exactly these four secrets, values never in chat or code:
- RELEASE_KEYSTORE_B64 : base64 of original keystore file
  (Linux: base64 -w0 my-upload-key.jks ; macOS: base64 -i my-upload-key.jks)
- RELEASE_STORE_PASSWORD : keystore password
- RELEASE_KEY_ALIAS : key alias inside keystore (was upload)
- RELEASE_KEY_PASSWORD : key password

Then Actions > Build Temhiro > Run workflow > release.
Verify artifact versionName/versionCode and signer matches 4.6:
apksigner verify --print-certs temhiro.apk
Only then replace website public/temhiro.apk and regenerate public/version.json.

## One-time workflow install
The Muse GitHub App cannot create .github/workflows files (403, no workflows
permission). Repo owner: GitHub > temhro > Actions > New workflow > set up a
workflow yourself, name it build.yml, paste the prepared build.yml content
(delivered with this report), commit to main. That first push triggers the
debug build automatically. After that, everything above works from Actions.
