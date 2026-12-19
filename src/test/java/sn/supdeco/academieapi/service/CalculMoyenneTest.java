package sn.supdeco.academieapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

class CalculMoyenneTest {

    @Test
    void calculeLaMoyenneDePlusieursNotes() {
        assertEquals(14.0, CalculMoyenne.calculer(List.of(12.0, 14.0, 16.0)));
    }

    @Test
    void conserveLaPrecisionDesNotesDecimales() {
        assertEquals(12.5, CalculMoyenne.calculer(List.of(10.0, 15.0)));
    }

    @Test
    void refuseUneListeVideOuUneNoteInvalide() {
        assertThrows(IllegalArgumentException.class, () -> CalculMoyenne.calculer(List.of()));
        assertThrows(IllegalArgumentException.class,
                () -> CalculMoyenne.calculer(java.util.Arrays.asList(10.0, null)));
    }
}
