package it.unipv.lostfound.ui;

import it.unipv.lostfound.controller.AppController;
import it.unipv.lostfound.model.User;
import javax.swing.JPanel;

/**
 * Scheda Richieste: lo studente vede le sue (RF08), l'admin approva, rifiuta, conferma (RF09, RF10).
 * Dipende solo da {@link AppController} (Low Coupling). Gli errori si mostrano con
 * {@code UiStyle.error(...)}.
 */
public final class ClaimsPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final transient AppController controller;
    private final transient User user;

    /**
     * @param controller facade dell'applicazione
     * @param user       utente autenticato
     */
    public ClaimsPanel(AppController controller, User user) {
        this.controller = controller;
        this.user = user;
        // TODO: costruire i componenti e collegare i listener.
    }

    /** TODO: descrivere. */
    public void refresh() {
        // TODO
    }

    /** TODO: descrivere. */
    private void review(boolean approve) {
        // TODO
    }

    /** TODO: descrivere. */
    private void confirmReturn() {
        // TODO
    }
}
