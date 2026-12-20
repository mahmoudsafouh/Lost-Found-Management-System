package it.unipv.lostfound.exception;

/**
 * Elemento cercato (utente, segnalazione, richiesta) inesistente.
 * Eccezione unchecked: la UI la cattura e mostra il messaggio.
 */
public class NotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * @param message messaggio da mostrare all'utente
     */
    public NotFoundException(String message) {
        super(message);
    }

    /**
     * @param message messaggio
     * @param cause   eccezione originale
     */
    public NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
