package it.unipv.lostfound.service;

import it.unipv.lostfound.dao.UserDao;
import it.unipv.lostfound.model.User;

/**
 * Controlli di ruolo centralizzati (regole 1 e 4).
 * Mai fidarsi solo dei pulsanti della UI: le regole si controllano nei servizi.
 * Visibilita di package: la UI non la vede.
 */
final class Access {

    /** Classe di utilita: non istanziabile. */
    private Access() {
    }

    /**
     * @param users DAO utenti
     * @param user  utente corrente
     * @throws it.unipv.lostfound.exception.AuthorizationException se non e uno studente registrato
     */
    static void requireStudent(UserDao users, User user) {
        // TODO
        throw new UnsupportedOperationException("TODO: Access.requireStudent");
    }

    /**
     * @param users DAO utenti
     * @param user  utente corrente
     * @throws it.unipv.lostfound.exception.AuthorizationException se non e un amministratore
     */
    static void requireAdmin(UserDao users, User user) {
        // TODO
        throw new UnsupportedOperationException("TODO: Access.requireAdmin");
    }
}
