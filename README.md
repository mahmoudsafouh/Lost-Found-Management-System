# Lost & Found Management System

Progetto del corso **Programmazione a Oggetti e Ingegneria del Software** (Universita di Pavia, Prof. Antonino Nocera).

Applicazione desktop Java Swing per segnalare oggetti smarriti e ritrovati nel campus e gestire le richieste di restituzione,
con la verifica di un amministratore.

**Autori:** Mahmoud Khaled Mohamed Safouh, Saif Aiman Mohamed Ahmed Ghoneam

> Stato: **scheletro**. Classi, interfacce, firme e Javadoc sono pronti; le implementazioni sono `TODO`.

## Requisiti tecnici
- JDK 17 o superiore
- Maven 3.9+ (oppure importare il progetto Maven in Eclipse / IntelliJ)

## Comandi
```bash
mvn compile          # compila
mvn test             # esegue i test JUnit
mvn javadoc:javadoc  # genera la documentazione in target/site/apidocs
mvn package          # crea il JAR
```

## Struttura
```text
src/main/java/it/unipv/lostfound/
  Main.java                avvio e collegamento delle dipendenze
  model/                   entita del dominio ed enum
  exception/               eccezioni del dominio
  dao/                     interfacce DAO (persistenza)
    jdbc/                  implementazioni JDBC su SQLite
  service/                 logica e regole di business + Observer delle notifiche
  security/                hash delle password (PBKDF2)
  io/                      esportazione CSV
  controller/              AppController (Facade)
  ui/                      interfaccia Swing
src/main/resources/schema.sql   schema del database
src/test/java/...          test JUnit 5
docs/                      visione, requisiti, glossario, casi d'uso, dominio, progettazione, E-R, test, processo
presentazione/             slide (5 minuti)
```

## Architettura
UI (Swing) -> AppController (Facade) -> Service -> DAO (interfacce) -> JDBC / SQLite

## Tracciabilita requisiti -> codice
| Requisito | Dove |
|---|---|
| RF01 Registrazione | `AuthService.register` |
| RF02 Accesso | `AuthService.login` |
| RF03 Oggetto smarrito | `ReportService.create` -> `LostReport` |
| RF04 Oggetto ritrovato | `ReportService.create` -> `FoundReport` |
| RF05 Ricerca | `ReportService.search` / `ReportDao.search` |
| RF06 Gestione segnalazioni | `ReportService.edit` |
| RF07 Richiesta di restituzione | `ClaimService.submit` |
| RF08 Stato richieste | `ClaimService.mine` |
| RF09 Valutazione | `ClaimService.review` + `NotificationService` |
| RF10 Conferma restituzione | `ClaimService.confirmReturn` + `FoundReport.markReturned` |

## Ordine consigliato di implementazione
1. `model` (enum, `User`, `Report`, `Claim`, `Notification`) + test `ReportTest`, `ClaimTest`
2. `security/PasswordUtil` + `PasswordUtilTest`
3. `schema.sql`, `Database`, DAO JDBC
4. `service` + test dei servizi
5. `controller/AppController`
6. `ui` e `Main`
7. Javadoc, documenti in `docs/`, presentazione
