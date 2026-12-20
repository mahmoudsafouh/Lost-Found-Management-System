package it.unipv.lostfound.model;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Test di unita per Claim.review.
 * Ogni test indica la partizione di equivalenza o il valore limite che copre.
 * Togliere {@code @Disabled} quando il test e scritto.
 */
class ClaimTest {

    /** Partizioni / valori limite: prova: null, vuota, solo spazi (non valide) - testo (valida). */
    @Test
    @Disabled("TODO")
    void provaVuotaRifiutata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: IN_ATTESA -> APPROVATA (valida). */
    @Test
    @Disabled("TODO")
    void approvazioneDaInAttesa() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: APPROVATA/RIFIUTATA -> qualsiasi (non valida). */
    @Test
    @Disabled("TODO")
    void secondaValutazioneRifiutata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }
}
