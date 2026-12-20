package it.unipv.lostfound.dao.jdbc;

import it.unipv.lostfound.dao.ClaimDao;
import it.unipv.lostfound.model.Claim;
import java.util.List;
import java.util.Optional;

/**
 * Implementazione JDBC di {@link ClaimDao} su SQLite.
 * Usare sempre {@code PreparedStatement} (niente concatenazione di stringhe: SQL injection).
 */
public final class JdbcClaimDao implements ClaimDao {

    private final Database db;

    /**
     * @param db gestore della connessione
     */
    public JdbcClaimDao(Database db) {
        this.db = db;
    }

    @Override
    public void insert(Claim claim) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcClaimDao.insert");
    }

    @Override
    public void update(Claim claim) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcClaimDao.update");
    }

    @Override
    public Optional<Claim> findById(String id) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcClaimDao.findById");
    }

    @Override
    public List<Claim> findByStudent(String studentId) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcClaimDao.findByStudent");
    }

    @Override
    public List<Claim> findByReport(String foundReportId) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcClaimDao.findByReport");
    }

    @Override
    public List<Claim> findAll() {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcClaimDao.findAll");
    }
}
