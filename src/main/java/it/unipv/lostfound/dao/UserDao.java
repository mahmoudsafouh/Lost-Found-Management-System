package it.unipv.lostfound.dao;

import it.unipv.lostfound.model.User;
import java.util.List;
import java.util.Optional;

/**
 * Accesso ai dati degli utenti (pattern DAO).
 * I servizi dipendono da questa interfaccia, non dall'implementazione (GRASP Protected Variations).
 */
public interface UserDao {

    /**
     * @param user utente da salvare
     */
    void insert(User user);

    /**
     * @param id identificativo
     * @return l'utente, se esiste
     */
    Optional<User> findById(String id);

    /**
     * @param email email (confronto senza maiuscole)
     * @return l'utente, se esiste
     */
    Optional<User> findByEmail(String email);

    /** @return tutti gli utenti */
    List<User> findAll();
}
