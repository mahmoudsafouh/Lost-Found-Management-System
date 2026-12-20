package it.unipv.lostfound.dao.jdbc;

import it.unipv.lostfound.dao.NotificationDao;
import it.unipv.lostfound.model.Notification;
import java.util.List;

/**
 * Implementazione JDBC di {@link NotificationDao} su SQLite.
 * Usare sempre {@code PreparedStatement} (niente concatenazione di stringhe: SQL injection).
 */
public final class JdbcNotificationDao implements NotificationDao {

    private final Database db;

    /**
     * @param db gestore della connessione
     */
    public JdbcNotificationDao(Database db) {
        this.db = db;
    }

    @Override
    public void insert(Notification notification) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcNotificationDao.insert");
    }

    @Override
    public List<Notification> findByUser(String userId) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcNotificationDao.findByUser");
    }
}
