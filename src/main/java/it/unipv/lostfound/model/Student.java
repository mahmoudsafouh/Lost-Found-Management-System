package it.unipv.lostfound.model;

/**
 * Utente con ruolo {@link Role#STUDENTE}.
 */
public final class Student extends User {

    /**
     * @param id           identificativo univoco
     * @param name         nome e cognome
     * @param email        email normalizzata
     * @param passwordHash hash della password
     */
    public Student(String id, String name, String email, String passwordHash) {
        super(id, name, email, passwordHash);
    }

    @Override
    public Role getRole() {
        // TODO: restituire Role.STUDENTE
        throw new UnsupportedOperationException("TODO: Student.getRole");
    }
}
