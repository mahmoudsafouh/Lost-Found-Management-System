package it.unipv.lostfound.model;

import java.time.LocalDateTime;

/**
 * Richiesta di restituzione di un oggetto ritrovato (RF07).
 *
 * <p>Macchina a stati: IN_ATTESA -&gt; APPROVATA oppure IN_ATTESA -&gt; RIFIUTATA.
 * GRASP Information Expert: la richiesta controlla le proprie transizioni.
 * Estensione possibile: pattern State.</p>
 */
public final class Claim {

    private final String id;
    private final String foundReportId;
    private final String studentId;
    private final String proof;
    private final LocalDateTime createdAt;
    private ClaimStatus status;
    private String reviewedBy;
    private LocalDateTime reviewedAt;

    /**
     * @param id            identificativo
     * @param foundReportId id della segnalazione TROVATO
     * @param studentId     id dello studente richiedente
     * @param proof         prova di proprieta, non vuota
     * @throws IllegalArgumentException se la prova e vuota
     */
    public Claim(String id, String foundReportId, String studentId, String proof) {
        // TODO: validare, assegnare, stato iniziale IN_ATTESA.
        throw new UnsupportedOperationException("TODO: costruttore Claim");
    }

    /**
     * Approva o rifiuta la richiesta (RF09).
     *
     * @param newStatus APPROVATA o RIFIUTATA
     * @param adminId   id dell'amministratore che valuta
     * @throws IllegalStateException    se la richiesta non e piu IN_ATTESA
     * @throws IllegalArgumentException se newStatus e IN_ATTESA
     */
    public void review(ClaimStatus newStatus, String adminId) {
        // TODO
        throw new UnsupportedOperationException("TODO: Claim.review");
    }

    /** @return l'identificativo */
    public String getId() { return id; }

    /** @return l'id della segnalazione TROVATO */
    public String getFoundReportId() { return foundReportId; }

    /** @return l'id del richiedente */
    public String getStudentId() { return studentId; }

    /** @return la prova di proprieta */
    public String getProof() { return proof; }

    /** @return data e ora di creazione */
    public LocalDateTime getCreatedAt() { return createdAt; }

    /** @return lo stato */
    public ClaimStatus getStatus() { return status; }

    /** @return l'id dell'admin che ha valutato, o null */
    public String getReviewedBy() { return reviewedBy; }

    /** @return data e ora della valutazione, o null */
    public LocalDateTime getReviewedAt() { return reviewedAt; }
}
