package it.unipv.lostfound.dao.jdbc;

import it.unipv.lostfound.dao.UserDao;
import it.unipv.lostfound.model.User;
import java.util.List;
import java.util.Optional;

/**
 * Implementazione JDBC di {@link UserDao} su SQLite.
 * Usare sempre {@code PreparedStatement} (niente concatenazione di stringhe: SQL injection).
 */
public final class JdbcUserDao implements UserDao {

    private final Database db;

    /**
     * @param db gestore della connessione
     */
    public JdbcUserDao(Database db) {
        this.db = db;
    }

    @Override
    public void insert(User user) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcUserDao.insert");
    }

    @Override
    public Optional<User> findById(String id) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcUserDao.findById");
    }

    @Override
    public Optional<User> findByEmail(String email) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcUserDao.findByEmail");
    }

    @Override
    public List<User> findAll() {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcUserDao.findAll");
    }
}
