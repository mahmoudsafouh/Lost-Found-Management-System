package it.unipv.lostfound.dao.jdbc;

import java.sql.Connection;

/**
 * Gestisce la connessione JDBC al database SQLite (file locale) e crea le tabelle.
 *
 * <p>URL tipico: {@code jdbc:sqlite:lostfound.db}. Lo schema e in
 * {@code src/main/resources/schema.sql}.</p>
 */
public final class Database {

    private final String url;

    /**
     * @param url URL JDBC, es. {@code jdbc:sqlite:lostfound.db}
     */
    public Database(String url) {
        this.url = url;
    }

    /**
     * Apre una nuova connessione.
     *
     * @return la connessione (da chiudere con try-with-resources)
     * @throws it.unipv.lostfound.exception.DataAccessException in caso di errore SQL
     */
    public Connection getConnection() {
        // TODO: DriverManager.getConnection(url)
        throw new UnsupportedOperationException("TODO: Database.getConnection");
    }

    /**
     * Crea le tabelle se non esistono, leggendo schema.sql.
     */
    public void initSchema() {
        // TODO
        throw new UnsupportedOperationException("TODO: Database.initSchema");
    }
}
