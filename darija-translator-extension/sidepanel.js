
const API_URL = "http://localhost:8080/api/translator/translate";

const USERNAME = "admin";
const PASSWORD = "1234";

const sourceText = document.getElementById("sourceText");
const sourceLanguage = document.getElementById("sourceLanguage");
const translation = document.getElementById("translation");
const translateButton = document.getElementById("translateButton");
const status = document.getElementById("status");

chrome.storage.local.get(["selectedText"], (data) => {
    if (data.selectedText) {
        sourceText.value = data.selectedText;
    }
});


chrome.storage.onChanged.addListener((changes, area) => {
    if (area === "local" && changes.selectedText) {
        sourceText.value = changes.selectedText.newValue || "";
    }
});

chrome.storage.local.get(["selectedText"], (data) => {
    sourceText.value = data.selectedText || "";
});


translateButton.addEventListener("click", async () => {

    const text = sourceText.value.trim();

    if (!text) {
        status.textContent = "Please enter some text.";
        return;
    }

    translateButton.disabled = true;
    translation.value = "";
    status.textContent = "Translating...";

    try {

        const credentials = btoa(`${USERNAME}:${PASSWORD}`);

        const response = await fetch(API_URL, {
            method: "POST",

            headers: {
                "Content-Type": "application/json",
                "Authorization": `Basic ${credentials}`
            },

            body: JSON.stringify({
                text: text,
            })
        });

        const responseText = await response.text();

        let data;

        try {
            data = JSON.parse(responseText);
        } catch (error) {
            console.error("Invalid server response:", responseText);

            throw new Error(
                "Backend returned HTML instead of JSON. Check WildFly deployment and API URL."
            );
        }

        if (!response.ok) {
            throw new Error(
                data.error || data.details || `HTTP ${response.status}`
            );
        }

        translation.value = data.translatedText || "No translation returned.";

        status.textContent = "Translation completed successfully.";

    } catch (error) {

        console.error("Translation error:", error);

        status.textContent = "Error: " + error.message;

    } finally {

        translateButton.disabled = false;

    }
});
