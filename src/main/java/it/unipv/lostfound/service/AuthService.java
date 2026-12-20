package it.unipv.lostfound.service;

import it.unipv.lostfound.dao.UserDao;
import it.unipv.lostfound.model.Student;
import it.unipv.lostfound.model.User;

/**
 * Registrazione e login (RF01, RF02). GRASP Creator di {@link Student}.
 */
public final class AuthService {

    private final UserDao users;

    /**
     * @param users DAO degli utenti
     */
    public AuthService(UserDao users) {
        this.users = users;
    }

    /**
     * Registra un nuovo studente (RF01).
     * Controlli: nome non vuoto, email valida e unica, password di almeno 8 caratteri.
     *
     * @param name     nome e cognome
     * @param email    email
     * @param password password in chiaro
     * @return lo studente creato
     * @throws IllegalArgumentException se un dato non e valido
     */
    public Student register(String name, String email, String password) {
        // TODO
        throw new UnsupportedOperationException("TODO: AuthService.register");
    }

    /**
     * Accesso di studenti e amministratori (RF02).
     * Stesso messaggio d'errore per email inesistente e password errata.
     *
     * @param email    email
     * @param password password
     * @return l'utente autenticato
     * @throws IllegalArgumentException se le credenziali non sono valide
     */
    public User login(String email, String password) {
        // TODO
        throw new UnsupportedOperationException("TODO: AuthService.login");
    }

    /**
     * Crea admin e studenti di prova se non esiste nessun utente (solo demo).
     */
    public void seedDemoUsers() {
        // TODO
        throw new UnsupportedOperationException("TODO: AuthService.seedDemoUsers");
    }
}
