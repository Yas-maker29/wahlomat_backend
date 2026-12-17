# 🗳️ Wahl-O-Mat – Backend

REST-API für eine Wahl-O-Mat-Web-App. Das Backend speichert Thesen, Parteien und deren Positionen und berechnet, wie gut die Antworten einer Nutzerin oder eines Nutzers zu den einzelnen Parteien passen.

> **Gruppenprojekt** im Studiengang [Studiengang] an der HTW Berlin, [Kurs, z. B. „Webtechnologien“], [Semester, z. B. WiSe 2025/26]
> Das Frontend findest du hier: [wahlomat_frontend](https://github.com/Yas-maker29/wahlomat_frontend)

## ✨ Funktionen

- Verwaltung von **Thesen**, **Parteien** und **Parteipositionen**
- **Berechnung der Übereinstimmung** zwischen Nutzerantworten und Parteien
- Unterstützung von übersprungenen und doppelt gewichteten Thesen
- [weitere Funktion, z. B. Validierung der Eingaben, Tests]

## 🛠️ Technologien

| Bereich | Technologie |
|---|---|
| Sprache | [z. B. Java 17] |
| Framework | [z. B. Spring Boot 3] |
| Datenbank | [z. B. PostgreSQL / H2] |
| Datenzugriff | [z. B. Spring Data JPA] |
| Build-Tool | [z. B. Gradle / Maven] |
| Tests | [z. B. JUnit 5, Mockito] |
| Deployment | [z. B. Render, Docker – oder weglassen] |

## 🔌 API-Endpunkte

| Methode | Pfad | Beschreibung |
|---|---|---|
| `GET` | `/[api/]theses` | alle Thesen abrufen |
| `GET` | `/[api/]parties` | alle Parteien abrufen |
| `POST` | `/[api/]result` | Antworten senden und Ergebnis erhalten |
| [`…`] | [`…`] | [weitere Endpunkte] |

**Beispiel-Anfrage** an `POST /[api/]result`:

```json
{
  "answers": [
    { "thesisId": 1, "answer": "AGREE", "doubleWeight": false },
    { "thesisId": 2, "answer": "DISAGREE", "doubleWeight": true }
  ]
}
```

## 🚀 Lokal starten

**Voraussetzungen:** [Java 17], [PostgreSQL]

```bash
git clone https://github.com/Yas-maker29/wahlomat_backend.git
cd wahlomat_backend
```

Datenbank-Zugangsdaten als **Umgebungsvariablen** setzen (nicht in den Code schreiben):

```
DB_URL=jdbc:postgresql://localhost:5432/[wahlomat]
DB_USER=[benutzer]
DB_PASSWORD=[passwort]
```

Dann starten:

```bash
./gradlew bootRun      # oder: ./mvnw spring-boot:run
```

Die API läuft unter `http://localhost:8080`.

Tests ausführen:

```bash
./gradlew test         # oder: ./mvnw test
```

## 👥 Team

| Name | Schwerpunkt |
|---|---|
| Beheshta Rahsepar | [Aufgabe] |
| [Name] | [Aufgabe] |
| Yasmine (Aya) Bergaoui | [Aufgabe] |

### Mein Anteil

- [z. B. Datenmodell für Thesen, Parteien und Positionen]
- [z. B. Algorithmus zur Berechnung der Übereinstimmung]
- [z. B. REST-Endpunkte und Tests]

## 📌 Hinweis

Dies ist eine Kopie des Original-Repositorys aus dem HTW-GitLab, mit Zustimmung des Teams veröffentlicht. Das Projekt ist ein Studienprojekt und steht in keiner Verbindung zum offiziellen Wahl-O-Mat der Bundeszentrale für politische Bildung.
