package it.unipv.lostfound.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Segnalazione generica di un oggetto (classe astratta).
 * Sottoclassi: {@link LostReport} (RF03) e {@link FoundReport} (RF04).
 *
 * <p>GRASP Information Expert: la segnalazione valida i propri dati (regola 7).</p>
 */
public abstract class Report {

    private final String id;
    private final String creatorId;
    private String title;
    private String description;
    private Category category;
    private String location;
    private LocalDate eventDate;
    private final LocalDateTime createdAt;
    private ReportStatus status;

    /**
     * @param id          identificativo univoco
     * @param creatorId   id dello studente che crea la segnalazione
     * @param title       nome dell'oggetto
     * @param description descrizione
     * @param category    categoria
     * @param location    luogo
     * @param eventDate   data dello smarrimento o del ritrovamento, non futura
     * @throws IllegalArgumentException se i dati non sono validi
     */
    protected Report(String id, String creatorId, String title, String description,
                     Category category, String location, LocalDate eventDate) {
        // TODO: assegnare id, creatorId, createdAt, stato APERTO; poi chiamare updateDetails(...).
        throw new UnsupportedOperationException("TODO: costruttore Report");
    }

    /**
     * Valida e aggiorna i dati modificabili (RF06, regola 7).
     * E final perche viene chiamato dal costruttore.
     *
     * @param title       nome dell'oggetto, non vuoto
     * @param description descrizione, non vuota
     * @param category    categoria, non null
     * @param location    luogo, non vuoto
     * @param eventDate   data, non null e non futura
     * @throws IllegalArgumentException se un dato non e valido
     */
    public final void updateDetails(String title, String description, Category category,
                                    String location, LocalDate eventDate) {
        // TODO
        throw new UnsupportedOperationException("TODO: Report.updateDetails");
    }

    /**
     * Tipo della segnalazione: ogni sottoclasse restituisce il proprio.
     *
     * @return SMARRITO o TROVATO
     */
    public abstract ReportType getType();

    /** @return l'identificativo */
    public String getId() { return id; }

    /** @return l'id del creatore */
    public String getCreatorId() { return creatorId; }

    /** @return il nome dell'oggetto */
    public String getTitle() { return title; }

    /** @return la descrizione */
    public String getDescription() { return description; }

    /** @return la categoria */
    public Category getCategory() { return category; }

    /** @return il luogo */
    public String getLocation() { return location; }

    /** @return la data dell'evento */
    public LocalDate getEventDate() { return eventDate; }

    /** @return data e ora di creazione */
    public LocalDateTime getCreatedAt() { return createdAt; }

    /** @return lo stato attuale */
    public ReportStatus getStatus() { return status; }

    /**
     * Serve ai DAO per ricostruire lo stato letto dal database.
     *
     * @param status stato salvato
     */
    protected void restoreStatus(ReportStatus status) {
        // TODO
        throw new UnsupportedOperationException("TODO: Report.restoreStatus");
    }
}
