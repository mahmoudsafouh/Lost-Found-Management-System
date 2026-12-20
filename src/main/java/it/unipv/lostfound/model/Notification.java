package it.unipv.lostfound.model;

import java.time.LocalDateTime;

/**
 * Notifica interna per un utente (RF09, RF10). Oggetto immutabile.
 */
public final class Notification {

    private final String id;
    private final String userId;
    private final String message;
    private final LocalDateTime createdAt;

    /**
     * @param id        identificativo
     * @param userId    destinatario
     * @param message   testo
     * @param createdAt data e ora
     */
    public Notification(String id, String userId, String message, LocalDateTime createdAt) {
        // TODO
        throw new UnsupportedOperationException("TODO: costruttore Notification");
    }

    /** @return l'identificativo */
    public String getId() { return id; }

    /** @return il destinatario */
    public String getUserId() { return userId; }

    /** @return il testo */
    public String getMessage() { return message; }

    /** @return data e ora */
    public LocalDateTime getCreatedAt() { return createdAt; }
}
