package it.unipv.lostfound.ui;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JButton;

/**
 * Stile comune della UI (colori, pulsanti, messaggi). Evita codice ripetuto (DRY).
 */
final class UiStyle {

    /** Colore principale. */
    static final Color PRIMARY = new Color(26, 46, 74);

    /** Classe di utilita: non istanziabile. */
    private UiStyle() {
    }

    /**
     * @param text testo del pulsante
     * @return pulsante con lo stile dell'app
     */
    static JButton button(String text) {
        // TODO
        throw new UnsupportedOperationException("TODO: UiStyle.button");
    }

    /**
     * Mostra il messaggio di un'eccezione in un JOptionPane.
     *
     * @param parent componente padre
     * @param ex     eccezione
     */
    static void error(Component parent, Exception ex) {
        // TODO
    }

    /**
     * @param parent  componente padre
     * @param message messaggio informativo
     */
    static void info(Component parent, String message) {
        // TODO
    }
}
