package it.unipv.lostfound.model;

import java.time.LocalDate;

/**
 * Segnalazione di un oggetto ritrovato (RF04). Solo questo tipo puo ricevere richieste
 * di restituzione (regola 3) e diventare RESTITUITO (RF10).
 */
public final class FoundReport extends Report {

    /**
     * @param id          identificativo
     * @param creatorId   id di chi ha trovato l'oggetto
     * @param title       nome dell'oggetto
     * @param description descrizione
     * @param category    categoria
     * @param location    luogo
     * @param eventDate   data
     */
    public FoundReport(String id, String creatorId, String title, String description,
                       Category category, String location, LocalDate eventDate) {
        super(id, creatorId, title, description, category, location, eventDate);
    }

    @Override
    public ReportType getType() {
        // TODO: restituire ReportType.TROVATO
        throw new UnsupportedOperationException("TODO: FoundReport.getType");
    }

    /**
     * Registra la restituzione (RF10).
     *
     * @throws IllegalStateException se l'oggetto e gia restituito (regola 5)
     */
    public void markReturned() {
        // TODO
        throw new UnsupportedOperationException("TODO: FoundReport.markReturned");
    }
}
