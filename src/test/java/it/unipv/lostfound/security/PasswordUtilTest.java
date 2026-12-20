package it.unipv.lostfound.security;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Test di unita per PasswordUtil.
 * Ogni test indica la partizione di equivalenza o il valore limite che copre.
 * Togliere {@code @Disabled} quando il test e scritto.
 */
class PasswordUtilTest {

    /** Partizioni / valori limite: password uguale (valida). */
    @Test
    @Disabled("TODO")
    void passwordCorrettaRiconosciuta() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: password diversa / valore salvato malformato (non valida). */
    @Test
    @Disabled("TODO")
    void passwordErrataRifiutata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: il sale rende diversi due hash della stessa password. */
    @Test
    @Disabled("TODO")
    void stessaPasswordHashDiversi() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }
}
