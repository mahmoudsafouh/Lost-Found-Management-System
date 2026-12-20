package it.unipv.lostfound.model;

/**
 * Utente generico del sistema (classe astratta: non si istanzia direttamente).
 *
 * <p>Concetti OOP: astrazione, incapsulamento (campi privati, nessun setter),
 * ereditarieta ({@link Student}, {@link Administrator}), polimorfismo ({@link #getRole()}).</p>
 */
public abstract class User {

    private final String id;
    private final String name;
    private final String email;
    /** Hash della password (mai la password in chiaro). */
    private final String passwordHash;

    /**
     * Crea un utente. Usato solo dalle sottoclassi.
     *
     * @param id           identificativo univoco (es. UUID o chiave del database)
     * @param name         nome e cognome, non vuoto
     * @param email        email normalizzata in minuscolo
     * @param passwordHash hash della password prodotto da {@code PasswordUtil}
     * @throws IllegalArgumentException se un parametro e null o vuoto
     */
    protected User(String id, String name, String email, String passwordHash) {
        // TODO: validare i parametri e assegnare i campi.
        throw new UnsupportedOperationException("TODO: costruttore User");
    }

    /** @return l'identificativo univoco */
    public String getId() { return id; }

    /** @return il nome dell'utente */
    public String getName() { return name; }

    /** @return l'email dell'utente */
    public String getEmail() { return email; }

    /** @return l'hash della password */
    public String getPasswordHash() { return passwordHash; }

    /**
     * Ruolo dell'utente: ogni sottoclasse restituisce il proprio (polimorfismo).
     *
     * @return il ruolo
     */
    public abstract Role getRole();

    // TODO: ridefinire equals/hashCode (basati su id) e toString.
}
