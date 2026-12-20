package it.unipv.lostfound.ui;

import it.unipv.lostfound.controller.AppController;
import it.unipv.lostfound.model.User;
import javax.swing.JPanel;

/**
 * Scheda Segnalazioni: filtri, JTable, dettagli, nuova, modifica, richiedi restituzione (RF03-RF07).
 * Dipende solo da {@link AppController} (Low Coupling). Gli errori si mostrano con
 * {@code UiStyle.error(...)}.
 */
public final class ReportsPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final transient AppController controller;
    private final transient User user;

    /**
     * @param controller facade dell'applicazione
     * @param user       utente autenticato
     */
    public ReportsPanel(AppController controller, User user) {
        this.controller = controller;
        this.user = user;
        // TODO: costruire i componenti e collegare i listener.
    }

    /** TODO: descrivere. */
    public void refresh() {
        // TODO
    }

    /** TODO: descrivere. */
    private void showDetails() {
        // TODO
    }

    /** TODO: descrivere. */
    private void openEditDialog() {
        // TODO
    }

    /** TODO: descrivere. */
    private void submitClaim() {
        // TODO
    }
}
