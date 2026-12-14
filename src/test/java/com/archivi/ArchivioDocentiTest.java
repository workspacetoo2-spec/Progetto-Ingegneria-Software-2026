/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.archivi;

import ProgettoIngSoftware2026.entita.Docente;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArchivioDocentiTest {

    private ArchivioDocenti archivio;
    private Docente rossiMario;
    private Docente bianchiLuca;

    @BeforeEach
    void setUp() {
        archivio = new ArchivioDocenti();
        rossiMario = new Docente("Rossi", "Mario", "mario.rossi" + Docente.DOMINIO_DOCENTI);
        bianchiLuca = new Docente("Bianchi", "Luca", "luca.bianchi" + Docente.DOMINIO_DOCENTI);
    }

    @Test
    void testAggiungiDocenteEEsisteEmail() {
        assertTrue(archivio.aggiungiDocente(rossiMario));
        assertEquals(1, archivio.getLista().size());
        assertTrue(archivio.esisteEmail("mario.rossi" + Docente.DOMINIO_DOCENTI));
        assertTrue(archivio.esisteEmail(("MARIO.ROSSI" + Docente.DOMINIO_DOCENTI)));

        // Email duplicata non deve essere aggiunta
        Docente duplicato = new Docente("Altro", "Nome", "mario.rossi" + Docente.DOMINIO_DOCENTI);
        assertFalse(archivio.aggiungiDocente(duplicato));
        assertEquals(1, archivio.getLista().size());

        // Docente null o con email non valida non deve essere aggiunto
        Docente emailEsterna = new Docente("Verdi", "Anna", "anna.verdi@esterno.it");
        assertFalse(archivio.aggiungiDocente(null));
        assertFalse(archivio.aggiungiDocente(emailEsterna));
        assertEquals(1, archivio.getLista().size());
    }

    @Test
    void testGetDocenteByEmail() {
        archivio.aggiungiDocente(rossiMario);
        archivio.aggiungiDocente(bianchiLuca);

        String emailLuca = "luca.bianchi" + Docente.DOMINIO_DOCENTI;
        assertEquals(bianchiLuca, archivio.getDocenteByEmail(emailLuca));
        assertEquals(bianchiLuca, archivio.getDocenteByEmail("  " + emailLuca.toUpperCase() + "  "));
        assertNull(archivio.getDocenteByEmail("inesistente" + Docente.DOMINIO_DOCENTI));
        assertNull(archivio.getDocenteByEmail(null));
    }

    @Test
    void testGetDocentiOrdinati() {
        Docente rossiAnna = new Docente("Rossi", "Anna", "anna.rossi" + Docente.DOMINIO_DOCENTI);
        Docente rossiMarioBis = new Docente("rossi", "Mario", "mario.bis" + Docente.DOMINIO_DOCENTI);
        Docente bianchiZoe = new Docente("Bianchi", "Zoe", "zoe.bianchi" + Docente.DOMINIO_DOCENTI);

        archivio.aggiungiDocente(rossiMarioBis);
        archivio.aggiungiDocente(bianchiZoe);
        archivio.aggiungiDocente(rossiAnna);

        List<Docente> ordinati = archivio.getDocentiOrdinati();
        assertEquals(3, ordinati.size());
        assertEquals(bianchiZoe, ordinati.get(0));
        assertEquals(rossiAnna, ordinati.get(1));
        assertEquals(rossiMarioBis, ordinati.get(2));

        // La lista originale non viene riordinata sul posto
        assertEquals(rossiMarioBis, archivio.getLista().get(0));
    }

    @Test
    void testEliminaDocente() {
        archivio.aggiungiDocente(rossiMario);
        archivio.aggiungiDocente(bianchiLuca);

        assertFalse(archivio.eliminaDocente(null));
        assertTrue(archivio.eliminaDocente(rossiMario));
        assertFalse(archivio.esisteEmail("mario.rossi" + Docente.DOMINIO_DOCENTI));
        assertEquals(1, archivio.getLista().size());
        assertEquals(bianchiLuca, archivio.getLista().get(0));
    }
}