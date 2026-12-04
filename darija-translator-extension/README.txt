DARija Translator - Chrome Extension (Manifest V3)

FILES
- manifest.json: extension permissions and side panel configuration
- background.js: context-menu item and side-panel opening
- sidepanel.html/css/js: translation interface and backend request

INSTALL
1. Start/deploy your darija-translator-backend on localhost:8080.
2. Open Chrome and visit chrome://extensions
3. Enable Developer mode.
4. Click Load unpacked.
5. Select this darija-translator-extension folder.
6. Open any webpage, select text, right-click, then choose "Translate to Darija".

CONFIGURATION
The extension currently calls:
http://localhost:8080/darija-translator-backend/api/translator/translate
Basic Auth: admin / 1234

If your WAR context root or backend port differs, update API_URL in sidepanel.js.

NOTE
This simple student-project version keeps the Basic Auth credentials in the extension.
Do not use these hardcoded credentials for a publicly deployed service.
