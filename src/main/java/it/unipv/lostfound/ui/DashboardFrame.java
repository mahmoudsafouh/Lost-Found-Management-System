package it.unipv.lostfound.ui;

import it.unipv.lostfound.controller.AppController;
import it.unipv.lostfound.model.User;
import javax.swing.JFrame;

/**
 * Finestra principale dopo il login: intestazione, pulsante Esci, JTabbedPane con 3 schede.
 * Dipende solo da {@link AppController} (Low Coupling). Gli errori si mostrano con
 * {@code UiStyle.error(...)}.
 */
public final class DashboardFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final transient AppController controller;
    private final transient User user;

    /**
     * @param controller facade dell'applicazione
     * @param user       utente autenticato
     */
    public DashboardFrame(AppController controller, User user) {
        this.controller = controller;
        this.user = user;
        // TODO: costruire i componenti e collegare i listener.
    }
}
