package it.unipv.lostfound.service;

import it.unipv.lostfound.dao.ClaimDao;
import it.unipv.lostfound.dao.ReportDao;
import it.unipv.lostfound.dao.UserDao;
import it.unipv.lostfound.model.Claim;
import it.unipv.lostfound.model.User;
import java.util.List;

/**
 * Richieste di restituzione e consegna (RF07, RF08, RF09, RF10; regole 3, 4, 5, 6).
 */
public final class ClaimService {

    private final UserDao users;
    private final ReportDao reports;
    private final ClaimDao claims;
    private final NotificationService notifications;

    /**
     * @param users         DAO utenti
     * @param reports       DAO segnalazioni
     * @param claims        DAO richieste
     * @param notifications servizio notifiche
     */
    public ClaimService(UserDao users, ReportDao reports, ClaimDao claims, NotificationService notifications) {
        this.users = users;
        this.reports = reports;
        this.claims = claims;
        this.notifications = notifications;
    }

    /**
     * Invia una richiesta (RF07). Controlli: studente; oggetto esistente, TROVATO, non restituito;
     * non trovato da lui; nessuna sua richiesta precedente; nessuna richiesta gia approvata.
     *
     * @param student       richiedente
     * @param foundReportId oggetto ritrovato
     * @param proof         prova di proprieta
     * @return la richiesta IN_ATTESA
     */
    public Claim submit(User student, String foundReportId, String proof) {
        // TODO
        throw new UnsupportedOperationException("TODO: ClaimService.submit");
    }

    /**
     * @param student studente
     * @return le sue richieste (RF08)
     */
    public List<Claim> mine(User student) {
        // TODO
        throw new UnsupportedOperationException("TODO: ClaimService.mine");
    }

    /**
     * @param admin amministratore
     * @return tutte le richieste
     */
    public List<Claim> all(User admin) {
        // TODO
        throw new UnsupportedOperationException("TODO: ClaimService.all");
    }

    /**
     * Approva o rifiuta (RF09). Se approva: rifiuta le altre IN_ATTESA sullo stesso oggetto
     * e avvisa tutti gli interessati.
     *
     * @param admin    amministratore
     * @param claimId  richiesta
     * @param approved true per approvare
     */
    public void review(User admin, String claimId, boolean approved) {
        // TODO
        throw new UnsupportedOperationException("TODO: ClaimService.review");
    }

    /**
     * Conferma la consegna fisica (RF10). Serve una richiesta APPROVATA.
     *
     * @param admin         amministratore
     * @param foundReportId oggetto
     */
    public void confirmReturn(User admin, String foundReportId) {
        // TODO
        throw new UnsupportedOperationException("TODO: ClaimService.confirmReturn");
    }
}
