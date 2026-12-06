import requests

URL = "http://localhost:8080/api/translator/translate"

text = input("Text to translate: ")
response = requests.post(URL, json={"text": text}, auth=("admin", "1234"))  # changed
data = response.json()

print("Original:   ", data["originalText"])
print("Translation:", data["translatedText"])