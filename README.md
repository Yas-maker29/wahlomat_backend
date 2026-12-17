# 🗳️ HTWahl-O-Mat – Backend

REST-API für den **HTWahl-O-Mat**: eine Wahlhilfe für die **Gremienwahlen der HTW Berlin**.
Studierende bewerten Aussagen zu Hochschulthemen und sehen danach, welche Kandidierenden für die einzelnen Gremien am besten zu ihnen passen, ähnlich wie beim bekannten Wahl-O-Mat, aber für die Hochschule.

> **Gruppenprojekt** (8 Personen) im Modul *Softwareentwicklungsprojekt*, 3. Semester, HTW Berlin
> Frontend: [wahlomat_frontend](https://github.com/Yas-maker29/wahlomat_frontend)

---

## ✨ Funktionen

**Für Wählerinnen und Wähler**
- Fachbereich auswählen
- Aussagen bewerten (Skala von 0 bis 10 Punkten)
- **Matching:** Übereinstimmung mit den Kandidierenden in Prozent, pro Gremium die **Top 3**
- Fachbereichsgebundene Gremien zeigen nur Kandidierende aus dem eigenen Fachbereich

**Für Kandidierende**
- Registrierung und Login (mit Einmalpasswort)
- Profil pflegen: Name, Studiengang, Matrikelnummer, Fachbereich, Freitext, **Profilbild**
- Aussagen bewerten (Grundlage für das Matching)
- Wahllisten beitreten und verlassen

**Für Admins**
- Aussagen erstellen und löschen
- Kandidierende und Wahllisten verwalten

---

## 🛠️ Technologien

| Bereich | Technologie |
|---|---|
| Sprache | Java 21 |
| Framework | Spring Boot 3.5 (Web, Validation) |
| Sicherheit | Spring Security, Passwort-Hashing |
| Datenbank | PostgreSQL |
| Datenzugriff | Spring Data JPA / Hibernate |
| Datei-Speicher | Cloudflare R2 (S3-kompatibel, AWS SDK) für Profilbilder |
| API-Dokumentation | springdoc-openapi (Swagger UI) |
| Konfiguration | spring-dotenv (Umgebungsvariablen) |
| Build | Maven (Maven Wrapper) |
| Tests | Spring Boot Test, JUnit |

---

## 🏗️ Architektur

Klassische **Schichtenarchitektur**:

```
Controller  →  Service  →  Repository  →  PostgreSQL
   (REST)     (Logik)     (Spring Data JPA)
```

```
src/main/java/de/htw/wahlomat/
├── controller/   # REST-Endpunkte (14 Controller)
├── service/      # Geschäftslogik, z. B. MatchingService
├── repository/   # Datenbankzugriff
├── model/        # JPA-Entitäten (Wähler, Kandidat, Aussage, Gremium, Wahlliste …)
├── dto/          # Request- und Response-Objekte
├── config/       # Security- und R2-Konfiguration
└── tools/        # Hilfsklassen (Passwort-Hasher, UUID-Generator)
```

### Datenmodell (Auszug)

- **Wähler**: gehört zu einem Fachbereich, bewertet Aussagen
- **Kandidat**: Profil, Profilbild, bewertet Aussagen, ist auf Wahllisten
- **Aussage**: wird von Admins erstellt
- **Gremium**: z. B. Akademischer Senat, Fachbereichsrat
- **Wahlliste**: gehört zu einem Gremium (optional fachbereichsgebunden)
- **Bewertungen** von Wählern und Kandidierenden zu jeder Aussage (zusammengesetzte Schlüssel)

### Matching-Algorithmus

Wähler und Kandidierende bewerten dieselben Aussagen mit 0 bis 10 Punkten. Für jede Aussage gilt:

```
Punkte = 10 − |Bewertung Wähler − Bewertung Kandidat|
Übereinstimmung (%) = Summe der Punkte / (Anzahl gemeinsamer Aussagen × 10) × 100
```

Aussagen, die eine kandidierende Person nicht bewertet hat, werden nicht mitgezählt. Pro Gremium werden die **3 Kandidierenden mit der höchsten Übereinstimmung** zurückgegeben.

---

## 🔌 API (Auswahl)

| Methode | Pfad | Beschreibung |
|---|---|---|
| `POST` | `/api/login` | Login |
| `POST` | `/api/einmalpasswort/pruefen` | Einmalpasswort prüfen |
| `GET` | `/api/aussagen` | alle Aussagen |
| `POST` | `/api/admins/{adminId}/aussagen` | Aussage erstellen (Admin) |
| `POST` | `/waehler` | Wähler anlegen |
| `POST` | `/api/registrieren` | Kandidat registrieren |
| `GET` | `/api/matching/{waehlerId}` | Matching-Ergebnis berechnen |
| `GET` | `/api/gremien` | alle Gremien |
| `GET` | `/api/fachbereiche` | alle Fachbereiche |
| `POST` | `/api/profil/kandidaten/{id}/profilbild` | Profilbild hochladen |
| `POST` | `/api/wahlliste/{wahllisteId}/kandidat/{kandidatId}` | Kandidat zur Wahlliste hinzufügen |

Die vollständige Dokumentation gibt es nach dem Start unter **Swagger UI**:
`http://localhost:8080/swagger-ui.html`

---

## 🚀 Lokal starten

**Voraussetzungen:** Java 21, PostgreSQL

1. Repository klonen
   ```bash
   git clone https://github.com/Yas-maker29/wahlomat_backend.git
   cd wahlomat_backend
   ```

2. Eine `.env`-Datei im Projektordner anlegen (wird **nicht** ins Repository hochgeladen):
   ```
   DB_URL=jdbc:postgresql://localhost:5432/wahlomat
   DB_USER=dein_benutzer
   DB_PASSWORD=dein_passwort

   R2_ACCESS_KEY=...
   R2_SECRET_KEY=...
   R2_BUCKET_NAME=...
   R2_ENDPOINT=...
   ```

3. Starten
   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
   ```
   (Windows: `mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev`)

Die API läuft dann unter `http://localhost:8080`.

---

## 👥 Team

| Name | Rolle |
|---|---|
| Beheshta Rahsepar | Product Owner, Developer |
| Dana Klesly | Scrum Master, Developer |
| Erdelina Zenuni | Developer |
| Josephine Jorzig | Developer |
| Sára Ahmad | Developer |
| **Yasmine (Aya) Bergaoui** | Developer |
| Silan Bulut | Developer |
| Jubayda Ali | Developer |

Arbeitsweise: Scrum, Feature-Branches und Merge Requests in GitLab.

### Mein Anteil (Yasmine Bergaoui)

- **Datenbank:** Entwurf und Erstellung von Tabellen in PostgreSQL
- **Backend:** Implementierung von REST-Endpunkten und Service-Methoden in Spring Boot
- **Frontend:** UI-Design und Umsetzung von Seiten in Angular (siehe Frontend-Repository)

---

## 📌 Hinweis

Kopie des Original-Repositorys aus dem GitLab der HTW Berlin, mit Zustimmung des Teams veröffentlicht. Studienprojekt ohne Verbindung zum offiziellen Wahl-O-Mat der Bundeszentrale für politische Bildung.
