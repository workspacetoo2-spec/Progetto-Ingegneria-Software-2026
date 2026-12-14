/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrenotazioneTest {

    private Prenotazione prenotazione;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private LocalTime oraInizio;
    private LocalTime oraFine;

    @BeforeEach
    void setUp() {
        dataInizio = LocalDate.of(2026, 12, 14);
        dataFine = LocalDate.of(2026, 12, 14);
        oraInizio = LocalTime.of(9, 0);
        oraFine = LocalTime.of(11, 0);

        prenotazione = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Lezione",
                "Programmazione Java",
                dataInizio,
                dataFine,
                oraInizio,
                oraFine,
                false
        );
    }

    @Test
    void testCostruttoreGettersESetters() {
        assertEquals("mario.rossi@unisa.it", prenotazione.getEmailDocente());
        assertEquals("A101", prenotazione.getCodiceAula());
        assertEquals("Lezione", prenotazione.getAttivita());
        assertEquals("Programmazione Java", prenotazione.getDescrizione());
        assertEquals(dataInizio, prenotazione.getDataInizio());
        assertEquals(dataFine, prenotazione.getDataFine());
        assertEquals(oraInizio, prenotazione.getOraInizio());
        assertEquals(oraFine, prenotazione.getOraFine());
        assertFalse(prenotazione.isRicorrenzaSettimanale());

        prenotazione.setEmailDocente("luigi.verdi@unisa.it");
        prenotazione.setCodiceAula("B202");
        prenotazione.setAttivita("Seminario");
        prenotazione.setDescrizione("Ingegneria del Software");
        prenotazione.setDataInizio(LocalDate.of(2026, 12, 15));
        prenotazione.setDataFine(LocalDate.of(2026, 12, 16));
        prenotazione.setOraInizio(LocalTime.of(14, 0));
        prenotazione.setOraFine(LocalTime.of(16, 0));
        prenotazione.setRicorrenzaSettimanale(true);

        assertEquals("luigi.verdi@unisa.it", prenotazione.getEmailDocente());
        assertEquals("B202", prenotazione.getCodiceAula());
        assertEquals("Seminario", prenotazione.getAttivita());
        assertEquals("Ingegneria del Software", prenotazione.getDescrizione());
        assertEquals(LocalDate.of(2026, 12, 15), prenotazione.getDataInizio());
        assertEquals(LocalDate.of(2026, 12, 16), prenotazione.getDataFine());
        assertEquals(LocalTime.of(14, 0), prenotazione.getOraInizio());
        assertEquals(LocalTime.of(16, 0), prenotazione.getOraFine());
        assertTrue(prenotazione.isRicorrenzaSettimanale());
    }

    @Test
    void testOccupaData() {
        // Prenotazione singola sul 2026-12-14
        assertTrue(prenotazione.occupaData(LocalDate.of(2026, 12, 14)));
        assertFalse(prenotazione.occupaData(LocalDate.of(2026, 12, 15)));

        // Prenotazione non ricorrente su più giorni (14-16 dicembre)
        Prenotazione multiGiorno = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Workshop",
                "Tre giorni",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 16),
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                false
        );
        assertTrue(multiGiorno.occupaData(LocalDate.of(2026, 12, 14)));
        assertTrue(multiGiorno.occupaData(LocalDate.of(2026, 12, 15)));
        assertTrue(multiGiorno.occupaData(LocalDate.of(2026, 12, 16)));
        assertFalse(multiGiorno.occupaData(LocalDate.of(2026, 12, 17)));

        // Prenotazione ricorrente settimanale (14-28 dicembre)
        Prenotazione settimanale = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Laboratorio",
                "Settimanale",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 28),
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                true
        );
        assertTrue(settimanale.occupaData(LocalDate.of(2026, 12, 21)));
        assertTrue(settimanale.occupaData(LocalDate.of(2026, 12, 28)));
        assertFalse(settimanale.occupaData(LocalDate.of(2026, 12, 15)));
    }

    @Test
    void testSiSovrapponeESiSovrapponeInDataEOra() {
        // Sovrapposizione su stessa aula, data e fascia oraria (09:00-11:00 vs 10:00-12:00)
        assertTrue(prenotazione.siSovrappone(
                "A101",
                LocalDate.of(2026, 12, 14),
                LocalTime.of(10, 0),
                LocalTime.of(12, 0)
        ));

        // Nessuna sovrapposizione su fascia contigua (11:00-13:00)
        assertFalse(prenotazione.siSovrappone(
                "A101",
                LocalDate.of(2026, 12, 14),
                LocalTime.of(11, 0),
                LocalTime.of(13, 0)
        ));

        // Nessuna sovrapposizione su aula diversa
        assertFalse(prenotazione.siSovrappone(
                "A102",
                LocalDate.of(2026, 12, 14),
                LocalTime.of(9, 30),
                LocalTime.of(10, 30)
        ));

        // Verifica siSovrapponeInDataEOra
        assertTrue(prenotazione.siSovrapponeInDataEOra(
                LocalDate.of(2026, 12, 14),
                LocalTime.of(8, 30),
                LocalTime.of(9, 30)
        ));
        assertFalse(prenotazione.siSovrapponeInDataEOra(
                LocalDate.of(2026, 12, 14),
                LocalTime.of(11, 0),
                LocalTime.of(12, 0)
        ));
    }

    @Test
    void testGetDateCoinvolte() {
        List<LocalDate> singola = prenotazione.getDateCoinvolte();
        assertEquals(1, singola.size());
        assertEquals(LocalDate.of(2026, 12, 14), singola.get(0));

        Prenotazione settimanale = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Lezione",
                "Corso",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 28),
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                true
        );

        List<LocalDate> dateSettimanali = settimanale.getDateCoinvolte();
        assertEquals(3, dateSettimanali.size());
        assertEquals(LocalDate.of(2026, 12, 14), dateSettimanali.get(0));
        assertEquals(LocalDate.of(2026, 12, 21), dateSettimanali.get(1));
        assertEquals(LocalDate.of(2026, 12, 28), dateSettimanali.get(2));
    }

    @Test
    void testEqualsEHashCode() {
        // equals() e hashCode() confrontano codiceAula, emailDocente, dataInizio e oraInizio
        Prenotazione stessaChiave = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Altra attivita",
                "Altra descrizione",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 20),
                LocalTime.of(9, 0),
                LocalTime.of(12, 0),
                false
        );

        Prenotazione diversaOraInizio = new Prenotazione(
                "mario.rossi@unisa.it",
                "A101",
                "Lezione",
                "Programmazione Java",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 14),
                LocalTime.of(14, 0),
                LocalTime.of(16, 0),
                false
        );

        assertEquals(prenotazione, stessaChiave);
        assertNotEquals(prenotazione, diversaOraInizio);
        assertEquals(prenotazione.hashCode(), stessaChiave.hashCode());
    }
}