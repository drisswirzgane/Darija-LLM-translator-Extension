import { useState } from "react";
import { View, TextInput, Button, Text, StyleSheet } from "react-native";

const URL = "http://localhost:8080/api/translator/translate";
// const URL = "http://192.168.100.66:8080/api/translator/translate"; // for Android Testing
const AUTH = "Basic YWRtaW46MTIzNA=="; // base64 of "admin:1234"

export default function App() {
  const [text, setText] = useState("");
  const [result, setResult] = useState("");

  const translate = async () => {
    try {
      const res = await fetch(URL, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: AUTH,
        },
        body: JSON.stringify({ text }),
      });
      const data = await res.json();
      setResult(data.translatedText);
    } catch (e) {
      setResult("Error");
    }
  };

  return (
    <View style={styles.container}>
      <TextInput
        style={styles.input}
        placeholder="Enter text"
        value={text}
        onChangeText={setText}
        multiline
      />
      <Button title="Translate" onPress={translate} />
      <Text style={styles.result}>{result}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: "center", padding: 20 },
  input: { borderWidth: 1, padding: 10, marginBottom: 10, minHeight: 80 },
  result: { marginTop: 20, fontSize: 20, textAlign: "right" },
});