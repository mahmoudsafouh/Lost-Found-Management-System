package it.unipv.lostfound.security;

/**
 * Hash delle password con PBKDF2WithHmacSHA256 e sale casuale.
 *
 * <p>Formato salvato: {@code Base64(sale) + ":" + Base64(chiave)}.
 * Confronto a tempo costante con {@code MessageDigest.isEqual}.</p>
 */
public final class PasswordUtil {

    /** Numero di iterazioni PBKDF2. */
    private static final int ITERATIONS = 120_000;

    /** Classe di utilita: non istanziabile. */
    private PasswordUtil() {
    }

    /**
     * @param password password in chiaro
     * @return stringa sale:hash da salvare
     */
    public static String hash(String password) {
        // TODO
        throw new UnsupportedOperationException("TODO: PasswordUtil.hash");
    }

    /**
     * @param password  password inserita
     * @param stored    valore salvato da {@link #hash(String)}
     * @return true se corrispondono
     */
    public static boolean matches(String password, String stored) {
        // TODO
        throw new UnsupportedOperationException("TODO: PasswordUtil.matches");
    }
}
