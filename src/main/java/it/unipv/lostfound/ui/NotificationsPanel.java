package it.unipv.lostfound.ui;

import it.unipv.lostfound.controller.AppController;
import it.unipv.lostfound.model.User;
import javax.swing.JPanel;

/**
 * Scheda Notifiche. Si registra come NotificationListener (Observer).
 * Dipende solo da {@link AppController} (Low Coupling). Gli errori si mostrano con
 * {@code UiStyle.error(...)}.
 */
public final class NotificationsPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final transient AppController controller;
    private final transient User user;

    /**
     * @param controller facade dell'applicazione
     * @param user       utente autenticato
     */
    public NotificationsPanel(AppController controller, User user) {
        this.controller = controller;
        this.user = user;
        // TODO: costruire i componenti e collegare i listener.
    }

    /** TODO: descrivere. */
    public void refresh() {
        // TODO
    }
}
