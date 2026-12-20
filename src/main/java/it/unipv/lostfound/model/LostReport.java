package it.unipv.lostfound.model;

import java.time.LocalDate;

/**
 * Segnalazione di un oggetto smarrito (RF03).
 */
public final class LostReport extends Report {

    /**
     * Vedi {@link Report#Report(String, String, String, String, Category, String, LocalDate)}.
     *
     * @param id          identificativo
     * @param creatorId   id del creatore
     * @param title       nome dell'oggetto
     * @param description descrizione
     * @param category    categoria
     * @param location    luogo
     * @param eventDate   data
     */
    public LostReport(String id, String creatorId, String title, String description,
                      Category category, String location, LocalDate eventDate) {
        super(id, creatorId, title, description, category, location, eventDate);
    }

    @Override
    public ReportType getType() {
        // TODO: restituire ReportType.SMARRITO
        throw new UnsupportedOperationException("TODO: LostReport.getType");
    }

    // TODO (estensione): chiudere una segnalazione smarrita quando l'oggetto e stato ritrovato.
}
