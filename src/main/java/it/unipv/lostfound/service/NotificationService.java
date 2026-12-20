package it.unipv.lostfound.service;

import it.unipv.lostfound.dao.NotificationDao;
import it.unipv.lostfound.dao.UserDao;
import it.unipv.lostfound.model.Notification;
import it.unipv.lostfound.model.User;
import java.util.ArrayList;
import java.util.List;

/**
 * Notifiche interne (RF09, RF10). E il soggetto del pattern Observer.
 */
public final class NotificationService {

    private final UserDao users;
    private final NotificationDao notifications;
    private final List<NotificationListener> listeners = new ArrayList<>();

    /**
     * @param users         DAO utenti
     * @param notifications DAO notifiche
     */
    public NotificationService(UserDao users, NotificationDao notifications) {
        this.users = users;
        this.notifications = notifications;
    }

    /**
     * Crea e salva una notifica, poi avvisa i listener. Visibile solo nel package.
     *
     * @param userId  destinatario
     * @param message testo
     */
    void send(String userId, String message) {
        // TODO
        throw new UnsupportedOperationException("TODO: NotificationService.send");
    }

    /**
     * @param user utente autenticato
     * @return le sue notifiche
     */
    public List<Notification> forUser(User user) {
        // TODO
        throw new UnsupportedOperationException("TODO: NotificationService.forUser");
    }

    /** @param listener osservatore da registrare */
    public void addListener(NotificationListener listener) {
        // TODO
        throw new UnsupportedOperationException("TODO: NotificationService.addListener");
    }

    /** @param listener osservatore da rimuovere */
    public void removeListener(NotificationListener listener) {
        // TODO
        throw new UnsupportedOperationException("TODO: NotificationService.removeListener");
    }
}
