<?php
$result = null;

if ($_SERVER["REQUEST_METHOD"] === "POST") {
    $ch = curl_init("http://localhost:8080/api/translator/translate");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_USERPWD, "admin:1234");
    curl_setopt($ch, CURLOPT_HTTPHEADER, ["Content-Type: application/json"]);
    curl_setopt($ch, CURLOPT_POSTFIELDS, json_encode(["text" => $_POST["text"]]));
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    $result = json_decode(curl_exec($ch), true);
    curl_close($ch);
}
?>
<!DOCTYPE html>
<html>
<body>
  <h2>Darija Translator</h2>
  <form method="post">
    <textarea name="text" rows="4" cols="50"></textarea><br>
    <button type="submit">Translate</button>
  </form>

  <?php if ($result): ?>
    <p><b>Original:</b> <?= htmlspecialchars($result["originalText"]) ?></p>
    <p dir="rtl"><b>Translation:</b> <?= htmlspecialchars($result["translatedText"]) ?></p>
  <?php endif; ?>
</body>
</html>