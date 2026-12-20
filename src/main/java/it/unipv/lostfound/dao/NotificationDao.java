package it.unipv.lostfound.dao;

import it.unipv.lostfound.model.Notification;
import java.util.List;

/**
 * Accesso ai dati delle notifiche (pattern DAO).
 */
public interface NotificationDao {

    /** @param notification notifica da salvare */
    void insert(Notification notification);

    /**
     * @param userId destinatario
     * @return le sue notifiche, dalla piu recente
     */
    List<Notification> findByUser(String userId);
}
