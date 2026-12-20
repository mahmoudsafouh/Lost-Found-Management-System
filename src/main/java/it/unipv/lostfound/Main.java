package it.unipv.lostfound;

/**
 * Punto di avvio dell'applicazione Lost &amp; Found.
 *
 * <p>Responsabilita: creare gli oggetti e collegarli (iniezione delle dipendenze dal costruttore),
 * poi aprire la finestra di login sull'Event Dispatch Thread di Swing.</p>
 *
 * <p>Ordine previsto:</p>
 * <ol>
 *   <li>controllare che ci sia un ambiente grafico ({@code GraphicsEnvironment.isHeadless()});</li>
 *   <li>creare la connessione al database ({@code dao.jdbc.Database});</li>
 *   <li>creare i DAO JDBC, i servizi e l'{@code AppController};</li>
 *   <li>caricare i dati demo se il database e vuoto;</li>
 *   <li>{@code SwingUtilities.invokeLater(...)} e aprire {@code LoginFrame}.</li>
 * </ol>
 */
public final class Main {

    /** Classe non istanziabile. */
    private Main() {
    }

    /**
     * Avvia l'applicazione.
     *
     * @param args argomenti da riga di comando (non usati)
     */
    public static void main(String[] args) {
        // TODO: implementare i passi descritti nel Javadoc della classe.
    }
}
