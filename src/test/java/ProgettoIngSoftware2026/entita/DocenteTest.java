/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocenteTest {

    private Docente docente;

    @BeforeEach
    void setUp() {
        docente = new Docente("Rossi", "Mario", "mario.rossi" + Docente.DOMINIO_DOCENTI);
    }

    @Test
    void testStatoIniziale() {
        assertEquals("Rossi", docente.getCognome());
        assertEquals("Mario", docente.getNome());
        assertEquals("mario.rossi" + Docente.DOMINIO_DOCENTI, docente.getEmail());
        assertTrue(docente.isEmailValida(), "L'email con dominio docenti deve essere valida");
    }

    @Test
    void testSettersEValidazioneEmail() {
        docente.setCognome("Bianchi");
        docente.setNome("Luca");
        assertEquals("Bianchi", docente.getCognome());
        assertEquals("Luca", docente.getNome());

        Docente emailNonValida = new Docente("Verdi", "Anna", "anna.verdi@esterno.it");
        assertFalse(emailNonValida.isEmailValida(), "Un dominio diverso da DOMINIO_DOCENTI non deve essere valido");
    }

    @Test
    void testEquals() {
        Docente stessoDocente = new Docente("Rossi", "Mario", "mario.rossi" + Docente.DOMINIO_DOCENTI);
        Docente altroDocente = new Docente("Rossi", "Mario", "altro.docente" + Docente.DOMINIO_DOCENTI);

        assertEquals(docente, stessoDocente, "Docenti con stessa email identificativa devono essere uguali");
        assertNotEquals(docente, altroDocente, "Docenti con email diversa devono essere diversi");
    }
}