package it.unipv.lostfound.model;

/**
 * Utente con ruolo {@link Role#AMMINISTRATORE}.
 */
public final class Administrator extends User {

    /**
     * @param id           identificativo univoco
     * @param name         nome e cognome
     * @param email        email normalizzata
     * @param passwordHash hash della password
     */
    public Administrator(String id, String name, String email, String passwordHash) {
        super(id, name, email, passwordHash);
    }

    @Override
    public Role getRole() {
        // TODO: restituire Role.AMMINISTRATORE
        throw new UnsupportedOperationException("TODO: Administrator.getRole");
    }
}
