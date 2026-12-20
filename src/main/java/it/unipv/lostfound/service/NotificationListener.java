package it.unipv.lostfound.service;

import it.unipv.lostfound.model.Notification;

/**
 * Osservatore delle nuove notifiche (pattern GoF Observer).
 * La view si registra su {@link NotificationService} e si aggiorna da sola.
 */
@FunctionalInterface
public interface NotificationListener {

    /**
     * Chiamato quando viene creata una notifica.
     *
     * @param notification la nuova notifica
     */
    void onNotification(Notification notification);
}
