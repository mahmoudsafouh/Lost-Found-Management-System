package it.unipv.lostfound.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Test di unita per ReportService (RF03-RF06).
 * Ogni test indica la partizione di equivalenza o il valore limite che copre.
 * Togliere {@code @Disabled} quando il test e scritto.
 */
class ReportServiceTest {

    /** Partizioni / valori limite: tipo SMARRITO -> LostReport. */
    @Test
    @Disabled("TODO")
    void creaSmarrito() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: autore diverso -> AuthorizationException. */
    @Test
    @Disabled("TODO")
    void modificaAltruiVietata() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }

    /** Partizioni / valori limite: ogni filtro null ignorato; combinazioni. */
    @Test
    @Disabled("TODO")
    void ricercaFiltriCombinati() {
        // TODO: arrange, act, assert (assertEquals / assertThrows)
    }
}
