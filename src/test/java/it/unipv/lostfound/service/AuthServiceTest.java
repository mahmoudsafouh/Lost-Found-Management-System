package it.unipv.lostfound.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Test di unita per AuthService (RF01, RF02).
 * Ogni test indica la partizione di equivalenza o il valore limite che copre.
 * Togliere {@code @Disabled} quando il test e scritto.
 */
class AuthServiceTest {

    /** Partizioni / valori limite: nome, email, password validi. */
    @Test
    @Disabled("TODO")
    void registrazioneValida() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: lunghezza 7 (limite non valido) e 8 (limite valido). */
    @Test
    @Disabled("TODO")
    void passwordTroppoCorta() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: email gia usata, anche con maiuscole diverse. */
    @Test
    @Disabled("TODO")
    void emailDuplicata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: email inesistente e password errata: stesso messaggio. */
    @Test
    @Disabled("TODO")
    void loginErrato() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }
}
