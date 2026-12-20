package it.unipv.lostfound.io;

import it.unipv.lostfound.model.Report;
import java.nio.file.Path;
import java.util.List;

/**
 * Esporta le segnalazioni in CSV (input/output semi-strutturati, linee guida del progetto).
 */
public final class CsvReportExporter {

    /**
     * @param reports segnalazioni da esportare
     * @param file    file di destinazione
     * @throws java.io.UncheckedIOException in caso di errore di scrittura
     */
    public void export(List<Report> reports, Path file) {
        // TODO: intestazione + una riga per segnalazione; gestire virgole e virgolette.
        throw new UnsupportedOperationException("TODO: CsvReportExporter.export");
    }
}
