package it.unipv.lostfound.exception;

/**
 * Operazione non permessa al ruolo o all'utente corrente.
 * Eccezione unchecked: la UI la cattura e mostra il messaggio.
 */
public class AuthorizationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * @param message messaggio da mostrare all'utente
     */
    public AuthorizationException(String message) {
        super(message);
    }

    /**
     * @param message messaggio
     * @param cause   eccezione originale
     */
    public AuthorizationException(String message, Throwable cause) {
        super(message, cause);
    }
}
