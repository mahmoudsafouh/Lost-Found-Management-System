package it.unipv.lostfound.ui;

import it.unipv.lostfound.controller.AppController;
import javax.swing.JFrame;

/**
 * Finestra di accesso e registrazione (RF01, RF02).
 * Dipende solo da {@link AppController} (Low Coupling). Gli errori si mostrano con
 * {@code UiStyle.error(...)}.
 */
public final class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final transient AppController controller;

    /**
     * @param controller facade dell'applicazione
     */
    public LoginFrame(AppController controller) {
        this.controller = controller;
        // TODO: costruire i componenti e collegare i listener.
    }

    /** TODO: descrivere. */
    private void login() {
        // TODO
    }

    /** TODO: descrivere. */
    private void register() {
        // TODO
    }
}
