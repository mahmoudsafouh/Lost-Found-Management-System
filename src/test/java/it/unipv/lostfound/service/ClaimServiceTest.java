package it.unipv.lostfound.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Test di unita per ClaimService (RF07-RF10).
 * Ogni test indica la partizione di equivalenza o il valore limite che copre.
 * Togliere {@code @Disabled} quando il test e scritto.
 */
class ClaimServiceTest {

    /** Partizioni / valori limite: regola 3. */
    @Test
    @Disabled("TODO")
    void richiestaSuSmarritoRifiutata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: regola 4. */
    @Test
    @Disabled("TODO")
    void soloAdminApprova() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: regola 6: l'approvazione rifiuta le altre in attesa. */
    @Test
    @Disabled("TODO")
    void unaSolaApprovata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: regola 5. */
    @Test
    @Disabled("TODO")
    void nessunaRichiestaDopoRestituzione() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: serve una richiesta APPROVATA. */
    @Test
    @Disabled("TODO")
    void restituzioneSenzaApprovazione() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }
}
