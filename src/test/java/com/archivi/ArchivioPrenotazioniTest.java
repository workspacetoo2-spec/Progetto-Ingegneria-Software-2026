/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.archivi;

import ProgettoIngSoftware2026.entita.Prenotazione;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArchivioPrenotazioniTest {

    private ArchivioPrenotazioni archivio;
    private Prenotazione prenotazioneBase;

    @BeforeEach
    void setUp() {
        archivio = new ArchivioPrenotazioni();
        prenotazioneBase = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Lezione",
                "Programmazione Java",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 14),
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                false
        );
    }

    @Test
    void testAggiungiPrenotazioneERifiutoSovrapposizione() {
        assertTrue(archivio.aggiungiPrenotazione(prenotazioneBase));
        assertEquals(1, archivio.getLista().size());

        Prenotazione sovrapposta = new Prenotazione(
                "luigi.verdi@unisa.it",
                "A101",
                "Seminario",
                "Conflitto orario",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 14),
                LocalTime.of(10, 0),
                LocalTime.of(12, 0),
                false
        );

        assertFalse(archivio.aggiungiPrenotazione(sovrapposta));
        assertEquals(1, archivio.getLista().size());
    }

    @Test
    void testEliminaPrenotazione() {
        archivio.aggiungiPrenotazione(prenotazioneBase);

        assertFalse(archivio.eliminaPrenotazione(null));
        assertTrue(archivio.eliminaPrenotazione(prenotazioneBase));
        assertEquals(0, archivio.getLista().size());
    }

    @Test
    void testGetPrenotazioniOrdinatePerDataPoiOra() {
        Prenotazione tardiStessoGiorno = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Lezione",
                "Pomeriggio",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 14),
                LocalTime.of(15, 0),
                LocalTime.of(17, 0),
                false
        );
        Prenotazione giornoDopoMattina = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Lezione",
                "Giorno dopo",
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 15),
                LocalTime.of(8, 30),
                LocalTime.of(10, 30),
                false
        );

        archivio.aggiungiPrenotazione(giornoDopoMattina);
        archivio.aggiungiPrenotazione(tardiStessoGiorno);
        archivio.aggiungiPrenotazione(prenotazioneBase);

        List<Prenotazione> ordinate = archivio.getPrenotazioniOrdinatePerDataPoiOra();
        assertEquals(3, ordinate.size());
        assertEquals(prenotazioneBase, ordinate.get(0));
        assertEquals(tardiStessoGiorno, ordinate.get(1));
        assertEquals(giornoDopoMattina, ordinate.get(2));
    }
}