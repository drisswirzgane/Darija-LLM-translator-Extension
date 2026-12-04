
const MENU_ID = "translate-to-darija";

chrome.runtime.onInstalled.addListener(() => {
    chrome.contextMenus.create({
        id: MENU_ID,
        title: "Translate to Darija",
        contexts: ["selection"]
    });
});

chrome.contextMenus.onClicked.addListener((info, tab) => {
    if (info.menuItemId !== MENU_ID || !tab?.id) return;

    chrome.sidePanel.open({ tabId: tab.id });

    chrome.storage.local.set({
        selectedText: info.selectionText || ""
    });
});

chrome.action.onClicked.addListener((tab) => {
    if (!tab?.id) return;

    chrome.sidePanel.open({ tabId: tab.id });

    chrome.storage.local.set({
        selectedText: ""
    });
});
