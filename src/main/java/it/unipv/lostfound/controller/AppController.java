package it.unipv.lostfound.controller;

import it.unipv.lostfound.model.Category;
import it.unipv.lostfound.model.Claim;
import it.unipv.lostfound.model.Notification;
import it.unipv.lostfound.model.Report;
import it.unipv.lostfound.model.ReportType;
import it.unipv.lostfound.model.Student;
import it.unipv.lostfound.model.User;
import it.unipv.lostfound.service.AuthService;
import it.unipv.lostfound.service.ClaimService;
import it.unipv.lostfound.service.NotificationListener;
import it.unipv.lostfound.service.NotificationService;
import it.unipv.lostfound.service.ReportService;
import java.time.LocalDate;
import java.util.List;

/**
 * Facade dell'applicazione e Controller GRASP: la UI conosce solo questa classe.
 * Ogni metodo delega al servizio giusto.
 */
public final class AppController {

    private final AuthService auth;
    private final ReportService reports;
    private final ClaimService claims;
    private final NotificationService notifications;

    /**
     * @param auth          servizio di autenticazione
     * @param reports       servizio segnalazioni
     * @param claims        servizio richieste
     * @param notifications servizio notifiche
     */
    public AppController(AuthService auth, ReportService reports, ClaimService claims,
                         NotificationService notifications) {
        this.auth = auth;
        this.reports = reports;
        this.claims = claims;
        this.notifications = notifications;
    }

    /** Crea utenti e segnalazioni demo se il database e vuoto. */
    public void seedDemo() {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.seedDemo");
    }

    /**
     * @param email    email
     * @param password password
     * @return utente autenticato (RF02)
     */
    public User login(String email, String password) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.login");
    }

    /**
     * @param name     nome
     * @param email    email
     * @param password password
     * @return studente registrato (RF01)
     */
    public Student register(String name, String email, String password) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.register");
    }

    /**
     * RF03/RF04.
     *
     * @param user        studente
     * @param type        tipo
     * @param title       titolo
     * @param description descrizione
     * @param category    categoria
     * @param location    luogo
     * @param date        data
     * @return la segnalazione
     */
    public Report createReport(User user, ReportType type, String title, String description,
                               Category category, String location, LocalDate date) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.createReport");
    }

    /**
     * RF06.
     *
     * @param user        autore
     * @param reportId    segnalazione
     * @param title       titolo
     * @param description descrizione
     * @param category    categoria
     * @param location    luogo
     * @param date        data
     */
    public void editReport(User user, String reportId, String title, String description,
                           Category category, String location, LocalDate date) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.editReport");
    }

    /**
     * RF05.
     *
     * @param text     testo
     * @param category categoria
     * @param location luogo
     * @param date     data
     * @param type     tipo
     * @return risultati
     */
    public List<Report> searchReports(String text, Category category, String location, LocalDate date,
                                      ReportType type) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.searchReports");
    }

    /**
     * @param id identificativo
     * @return la segnalazione
     */
    public Report findReport(String id) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.findReport");
    }

    /**
     * RF07.
     *
     * @param user     studente
     * @param reportId oggetto ritrovato
     * @param proof    prova
     * @return la richiesta
     */
    public Claim submitClaim(User user, String reportId, String proof) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.submitClaim");
    }

    /**
     * RF08.
     *
     * @param user studente
     * @return le sue richieste
     */
    public List<Claim> myClaims(User user) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.myClaims");
    }

    /**
     * @param admin amministratore
     * @return tutte le richieste
     */
    public List<Claim> allClaims(User admin) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.allClaims");
    }

    /**
     * RF09.
     *
     * @param admin    amministratore
     * @param claimId  richiesta
     * @param approved esito
     */
    public void reviewClaim(User admin, String claimId, boolean approved) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.reviewClaim");
    }

    /**
     * RF10.
     *
     * @param admin         amministratore
     * @param foundReportId oggetto
     */
    public void confirmReturn(User admin, String foundReportId) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.confirmReturn");
    }

    /**
     * @param user utente
     * @return le sue notifiche
     */
    public List<Notification> notifications(User user) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.notifications");
    }

    /** @param listener osservatore delle nuove notifiche */
    public void addNotificationListener(NotificationListener listener) {
        // TODO
        throw new UnsupportedOperationException("TODO: AppController.addNotificationListener");
    }
}
