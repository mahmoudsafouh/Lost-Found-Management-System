package it.unipv.lostfound.exception;

/**
 * Violazione di una regola di funzionamento (es. richiesta su oggetto gia restituito).
 * Eccezione unchecked: la UI la cattura e mostra il messaggio.
 */
public class BusinessRuleException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * @param message messaggio da mostrare all'utente
     */
    public BusinessRuleException(String message) {
        super(message);
    }

    /**
     * @param message messaggio
     * @param cause   eccezione originale
     */
    public BusinessRuleException(String message, Throwable cause) {
        super(message, cause);
    }
}
