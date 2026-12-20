package it.unipv.lostfound.model;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Test di unita per Report.updateDetails e FoundReport.markReturned.
 * Ogni test indica la partizione di equivalenza o il valore limite che copre.
 * Togliere {@code @Disabled} quando il test e scritto.
 */
class ReportTest {

    /** Partizioni / valori limite: titolo: vuoto / solo spazi (non valida) - testo (valida). */
    @Test
    @Disabled("TODO")
    void titoloVuotoRifiutato() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: data: passato (valida), oggi (limite valido), domani (limite non valido), null. */
    @Test
    @Disabled("TODO")
    void dataFuturaRifiutata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: stato: APERTO -> RESTITUITO (valida), RESTITUITO -> RESTITUITO (non valida). */
    @Test
    @Disabled("TODO")
    void oggettoRestituitoDueVolte() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }
}
