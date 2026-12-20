# Progettazione

## 1. Architettura a livelli
UI (Swing) -> AppController -> Service -> DAO (interfacce) -> JDBC / SQLite

TODO: diagramma dei componenti e motivazione.

## 2. Diagramma delle classi
TODO

## 3. Diagrammi di sequenza
- Login: TODO
- Nuova segnalazione: TODO
- Richiesta di restituzione: TODO
- Valutazione: TODO
- Conferma restituzione: TODO

## 4. Diagrammi di stato
- Claim: TODO
- FoundReport: TODO

## 5. Pattern usati e motivazione
| Pattern | Dove | Perche |
|---|---|---|
| Facade / Controller GRASP | AppController | TODO |
| DAO | dao/ | TODO |
| Observer | NotificationService, NotificationListener | TODO |
| Simple Factory / Creator | ReportService.create | TODO |
| Information Expert | Report, Claim | TODO |
| Protected Variations | interfacce DAO | TODO |
