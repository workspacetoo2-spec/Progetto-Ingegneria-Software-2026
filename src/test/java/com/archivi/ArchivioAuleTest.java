/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.archivi;

import ProgettoIngSoftware2026.entita.Aula;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArchivioAuleTest {

    private ArchivioAule archivio;
    private Aula aulaA101;
    private Aula aulaB202;

    @BeforeEach
    void setUp() {
        archivio = new ArchivioAule();
        aulaA101 = new Aula("A101", "Aula Magna", "Edificio Centrale", "1", 120);
        aulaB202 = new Aula("B202", "Laboratorio Informatica", "Edificio Nord", "2", 45);
    }

    @Test
    void testAggiungiAulaEEsisteCodice() {
        assertTrue(archivio.aggiungiAula(aulaA101));
        assertEquals(1, archivio.getLista().size());
        assertTrue(archivio.esisteCodice("A101"));
        assertTrue(archivio.esisteCodice("a101"));

        // Codice duplicato non deve essere aggiunto
        Aula duplicato = new Aula("A101", "Altra Aula", "Edificio Sud", "0", 30);
        assertFalse(archivio.aggiungiAula(duplicato));
        assertEquals(1, archivio.getLista().size());

        // Aula null o con codice non valido non deve essere aggiunta
        Aula codiceVuoto = new Aula("   ", "Vuota", "Edificio Sud", "0", 20);
        assertFalse(archivio.aggiungiAula(null));
        assertFalse(archivio.aggiungiAula(codiceVuoto));
        assertEquals(1, archivio.getLista().size());
    }

    @Test
    void testGetAulaByCodice() {
        archivio.aggiungiAula(aulaA101);
        archivio.aggiungiAula(aulaB202);

        assertEquals(aulaB202, archivio.getAulaByCodice("B202"));
        assertEquals(aulaB202, archivio.getAulaByCodice("  b202  "));
        assertNull(archivio.getAulaByCodice("C303"));
        assertNull(archivio.getAulaByCodice(null));
    }

    @Test
    void testGetAuleOrdinatePerCodice() {
        Aula aulaC10 = new Aula("C10", "Aula C10", "Edificio Est", "1", 50);
        Aula aulaA02 = new Aula("A02", "Aula A02", "Edificio Centrale", "0", 80);
        Aula aulaB05 = new Aula("b05", "Aula B05", "Edificio Nord", "1", 40);

        archivio.aggiungiAula(aulaC10);
        archivio.aggiungiAula(aulaA02);
        archivio.aggiungiAula(aulaB05);

        List<Aula> ordinate = archivio.getAuleOrdinatePerCodice();
        assertEquals(3, ordinate.size());
        assertEquals(aulaA02, ordinate.get(0));
        assertEquals(aulaB05, ordinate.get(1));
        assertEquals(aulaC10, ordinate.get(2));

        // Verifica che la lista originale mantenga l'ordine di inserimento
        assertEquals(aulaC10, archivio.getLista().get(0));
    }

    @Test
    void testEliminaAula() {
        archivio.aggiungiAula(aulaA101);
        archivio.aggiungiAula(aulaB202);

        assertFalse(archivio.eliminaAula(null));
        assertTrue(archivio.eliminaAula(aulaA101));
        assertFalse(archivio.esisteCodice("A101"));
        assertEquals(1, archivio.getLista().size());
        assertEquals(aulaB202, archivio.getLista().get(0));
    }
}