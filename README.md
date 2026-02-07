# WAHL-O-MAT - BACKEND



## Überblick
Dieses Repository enthält das Backend des Wahl-O-Mat-Projekts.
Das Backend stellt REST-Schnittstellen zur Verwaltung von Wählern,
Kandidaten, Wahllisten, Aussagen sowie zum Matching zwischen Wählern und Kandidaten bereit.

Die Anwendung basiert auf **Spring Boot** und dient als zentrale Geschäftslogik- und Datenzugriffsschicht 
für das Frontend.

---

## Projektkontext
Dieses Backend ist Teil eines universitären Softwareprojekts mit folgendem Rahmen:

- **Modul:** Softwareentwicklungsprojekt
- **Hochschule:** HTW Berlin
- **Semester:** 3
- **Projektform:** Gruppenprojekt (8 Personen)

Ziel des Projekts ist die konzeptionelle und praktische Umsetzung einer
mehrschichtigen Softwarearchitektur unter Anwendung moderner
Softwareentwicklungs- und Versionsverwaltungspraktiken.

---

## Tech Stack
- **Java 21** - Programmiersprache 
- **Spring Boot 3.5.6** - Framework für das Backend
- **Spring Web (REST)** - Umsetzung der REST API
- **Spring Security Crypto** (BCrypt) - Passwortverschlüsselung
- **Hibernate / JPA - ORM** für Datenbankzugriffe
- **AWS S3 SDK (S3 API)** - Zugriff auf den Objektspeicher
- **Swagger / OpenApi** - Dokumentation der REST-API

---

## Speicherung 

- **PostgreSQL** - Relationale Datenbank für Fachdaten und Metadaten (z.B. Bild-URLs)  
(Zugriff aus dem Backend über JPA / Hybernate)
- **Cloudflare R2 (S3-kompaltibel)** - Objektspeicher für Bilddateien  
(Zugriff aus dem Backend über **S3 API (SDK)**)

---

## Build & Projektinfrastruktur

- **Maven Wrapper** - Einheitliche Build-umgebung ohne Lokale Maven-Installation 
- Maven-Version: **3.9.11**
- Maven-Version: **3.3.2**

---

## Voraussetzungen

Bevor du mit der Installation und Ausführung des Backends beginnst, stelle sicher,
dass die folgenden Komponenten auf deinem System installiert sind:

**Java 21**  
Wird für die Ausführung des Spring-Boot-Backends benötigt.

**Maven oder Maven Wrapper**  
Dient zum Build und Starten der Anwendung. Eine lokale Maven-Installation
ist nicht zwingend erforderlich, da der Maven Wrapper im Projekt enthalten ist.

**PostgreSQL**  
Relationale Datenbank zur Speicherung der Anwendungsdaten.
Die Datenbank muss lokal installiert und erreichbar sein.

**IDE**   
Eine Entwicklungsumgebung wie IntelliJ IDEA wird empfohlen,
um das Projekt komfortabel bearbeiten und starten zu können.

Starte das Backend aus der IDE. Dann ist der Server unter der Adresse `http://localhost:8080` erreichbar.

---

## Projektstruktur

Die Backend-Architektur folgt einer klaren Schichtenstruktur, bei der
jede Komponente eine eindeutig definierte Aufgabe besitzt.

```text
src/main/java/de/htw/wahlomat
├── config        # Zentrale Konfigurationsklassen (z. B. Security, CORS)
├── controller    # REST-Endpunkte und API-Schicht
├── dto           # Data Transfer Objects für API-Kommunikation
├── model         # Domänenmodelle / Entitäten
├── repository    # Datenzugriffsschicht (JPA / Persistence)
├── service       # Geschäftslogik und Anwendungslogik
├── tools         # Hilfsklassen (z. B. UUID-Generierung, Passwort-Hashing)
├── resources     # Konfigurationsdateien (Spring-konfigurationen, application.properties)
```

---

## Zusammenarbeit & Versionsverwaltung

Die Entwicklung erfolgt teamorientiert mit Git und einer klaren
Versionsverwaltungsstrategie:

- **Branch-Strategie:**  
  Entwicklung in Feature-Branches, die per Merge Request in den `main`-Branch
  integriert werden

- **Commits:**  
  Kurze, prägnante und beschreibende Commit-Messages zur besseren Nachvollziehbarkeit

---

## Team

- Beheshta Rahsepar – Product Owner, Developer
- Dana Klesly – SCRUM-Master, Developer
- Erdelina Zenuni – Developer
- Josephine Jorzig – Developer
- Sára Ahmad – Developer
- Jubayda Ali – Developer
- Yasmine Bergaoui – Developer
- Silan Bulut – Developer
