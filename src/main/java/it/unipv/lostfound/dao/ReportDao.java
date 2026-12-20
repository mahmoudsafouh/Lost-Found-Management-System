package it.unipv.lostfound.dao;

import it.unipv.lostfound.model.Category;
import it.unipv.lostfound.model.Report;
import it.unipv.lostfound.model.ReportType;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Accesso ai dati delle segnalazioni (pattern DAO).
 */
public interface ReportDao {

    /** @param report segnalazione da inserire */
    void insert(Report report);

    /** @param report segnalazione da aggiornare (dati e stato) */
    void update(Report report);

    /**
     * @param id identificativo
     * @return la segnalazione, se esiste
     */
    Optional<Report> findById(String id);

    /**
     * Ricerca con filtri combinati (RF05). Un filtro null o vuoto viene ignorato.
     *
     * @param text     testo cercato in titolo e descrizione
     * @param category categoria
     * @param location luogo (contiene)
     * @param date     data esatta
     * @param type     tipo
     * @return le segnalazioni trovate, dalla piu recente
     */
    List<Report> search(String text, Category category, String location, LocalDate date, ReportType type);
}
