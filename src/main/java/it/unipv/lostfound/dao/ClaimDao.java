package it.unipv.lostfound.dao;

import it.unipv.lostfound.model.Claim;
import java.util.List;
import java.util.Optional;

/**
 * Accesso ai dati delle richieste di restituzione (pattern DAO).
 */
public interface ClaimDao {

    /** @param claim richiesta da inserire */
    void insert(Claim claim);

    /** @param claim richiesta da aggiornare (stato, revisore, data) */
    void update(Claim claim);

    /**
     * @param id identificativo
     * @return la richiesta, se esiste
     */
    Optional<Claim> findById(String id);

    /**
     * @param studentId id dello studente
     * @return le sue richieste (RF08)
     */
    List<Claim> findByStudent(String studentId);

    /**
     * @param foundReportId id dell'oggetto ritrovato
     * @return tutte le richieste per quell'oggetto
     */
    List<Claim> findByReport(String foundReportId);

    /** @return tutte le richieste, dalla piu recente */
    List<Claim> findAll();
}
