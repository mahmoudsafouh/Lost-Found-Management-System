package it.unipv.lostfound.service;

import it.unipv.lostfound.dao.ClaimDao;
import it.unipv.lostfound.dao.ReportDao;
import it.unipv.lostfound.dao.UserDao;
import it.unipv.lostfound.model.Category;
import it.unipv.lostfound.model.Report;
import it.unipv.lostfound.model.ReportType;
import it.unipv.lostfound.model.User;
import java.time.LocalDate;
import java.util.List;

/**
 * Gestione delle segnalazioni (RF03, RF04, RF05, RF06).
 */
public final class ReportService {

    private final UserDao users;
    private final ReportDao reports;
    private final ClaimDao claims;

    /**
     * @param users   DAO utenti (per i controlli di ruolo)
     * @param reports DAO segnalazioni
     * @param claims  DAO richieste (per bloccare la modifica dopo una richiesta)
     */
    public ReportService(UserDao users, ReportDao reports, ClaimDao claims) {
        this.users = users;
        this.reports = reports;
        this.claims = claims;
    }

    /**
     * Crea una segnalazione (RF03/RF04). Sceglie LostReport o FoundReport (Simple Factory).
     *
     * @param student     studente autenticato
     * @param type        SMARRITO o TROVATO
     * @param title       nome dell'oggetto
     * @param description descrizione
     * @param category    categoria
     * @param location    luogo
     * @param eventDate   data
     * @return la segnalazione creata
     */
    public Report create(User student, ReportType type, String title, String description,
                         Category category, String location, LocalDate eventDate) {
        // TODO
        throw new UnsupportedOperationException("TODO: ReportService.create");
    }

    /**
     * Modifica una segnalazione propria (RF06, regola 2).
     *
     * @param student     autore
     * @param reportId    segnalazione
     * @param title       nuovo titolo
     * @param description nuova descrizione
     * @param category    nuova categoria
     * @param location    nuovo luogo
     * @param eventDate   nuova data
     */
    public void edit(User student, String reportId, String title, String description,
                     Category category, String location, LocalDate eventDate) {
        // TODO
        throw new UnsupportedOperationException("TODO: ReportService.edit");
    }

    /**
     * Ricerca con filtri (RF05).
     *
     * @param text     testo
     * @param category categoria o null
     * @param location luogo o vuoto
     * @param date     data o null
     * @param type     tipo o null
     * @return risultati
     */
    public List<Report> search(String text, Category category, String location, LocalDate date, ReportType type) {
        // TODO
        throw new UnsupportedOperationException("TODO: ReportService.search");
    }

    /**
     * @param id identificativo
     * @return la segnalazione
     * @throws it.unipv.lostfound.exception.NotFoundException se non esiste
     */
    public Report requireReport(String id) {
        // TODO
        throw new UnsupportedOperationException("TODO: ReportService.requireReport");
    }
}
