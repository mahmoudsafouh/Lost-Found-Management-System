package it.unipv.lostfound.dao.jdbc;

import it.unipv.lostfound.dao.ReportDao;
import it.unipv.lostfound.model.Category;
import it.unipv.lostfound.model.Report;
import it.unipv.lostfound.model.ReportType;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Implementazione JDBC di {@link ReportDao} su SQLite.
 * Usare sempre {@code PreparedStatement} (niente concatenazione di stringhe: SQL injection).
 */
public final class JdbcReportDao implements ReportDao {

    private final Database db;

    /**
     * @param db gestore della connessione
     */
    public JdbcReportDao(Database db) {
        this.db = db;
    }

    @Override
    public void insert(Report report) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcReportDao.insert");
    }

    @Override
    public void update(Report report) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcReportDao.update");
    }

    @Override
    public Optional<Report> findById(String id) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcReportDao.findById");
    }

    @Override
    public List<Report> search(String text, Category category, String location, LocalDate date, ReportType type) {
        // TODO: SQL con PreparedStatement + try-with-resources
        throw new UnsupportedOperationException("TODO: JdbcReportDao.search");
    }
}
