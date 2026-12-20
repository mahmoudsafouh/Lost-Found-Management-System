package it.unipv.lostfound.exception;

/**
 * Errore del livello di persistenza (avvolge SQLException).
 * Eccezione unchecked: la UI la cattura e mostra il messaggio.
 */
public class DataAccessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * @param message messaggio da mostrare all'utente
     */
    public DataAccessException(String message) {
        super(message);
    }

    /**
     * @param message messaggio
     * @param cause   eccezione originale
     */
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
