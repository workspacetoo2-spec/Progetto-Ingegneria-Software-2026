/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Aula;
import ProgettoIngSoftware2026.entita.Docente;
import ProgettoIngSoftware2026.entita.Prenotazione;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SchedaPrenotazioneControllerTest {

    private SchedaPrenotazioneController controller;
    private TextField mailField;
    private TextField codiceField;
    private TextField attivitaField;
    private TextField pianoField;
    private DatePicker datePickBeg;
    private Spinner<Integer> hourPickBeg;
    private DatePicker datePickFin;
    private Spinner<Integer> hourPickFin;
    private RadioButton radioRicorr;

    private Archivio archivio;
    private Docente docenteMario;
    private Aula aulaA101;

    @BeforeAll
    static void initJavaFx() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        try {
            Platform.startup(latch::countDown);
        } catch (IllegalStateException alreadyStarted) {
            latch.countDown();
        }
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @BeforeEach
    void setUp() throws Exception {
        archivio = new Archivio();
        docenteMario = new Docente("Rossi", "Mario", "mario.rossi" + Docente.DOMINIO_DOCENTI);
        aulaA101 = new Aula("A101", "Aula Magna", "Centrale", "1", 120);
        archivio.getDocentiArchivio().aggiungiDocente(docenteMario);
        archivio.getAuleArchivio().aggiungiAula(aulaA101);

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                controller = new SchedaPrenotazioneController();
                mailField = new TextField();
                codiceField = new TextField();
                attivitaField = new TextField();
                pianoField = new TextField();
                datePickBeg = new DatePicker();
                hourPickBeg = new Spinner<>();
                datePickFin = new DatePicker();
                hourPickFin = new Spinner<>();
                radioRicorr = new RadioButton();

                setPrivateField(controller, "SPmailfld", mailField);
                setPrivateField(controller, "SPcodicefld", codiceField);
                setPrivateField(controller, "SPattivitafld", attivitaField);
                setPrivateField(controller, "SPpianofld", pianoField);
                setPrivateField(controller, "SPdatapickbeg", datePickBeg);
                setPrivateField(controller, "SPhourpickbeg", hourPickBeg);
                setPrivateField(controller, "SPdatapickfin", datePickFin);
                setPrivateField(controller, "SPhourpickfin", hourPickFin);
                setPrivateField(controller, "SPradioricorr", radioRicorr);

                controller.initialize(null, null);
                controller.setArchivio(archivio);
                latch.countDown();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    private static void setPrivateField(Object target, String fieldName, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(fieldName);
        f.setAccessible(true);
        f.set(target, value);
    }

    @Test
    void testInitializeESetPrenotazioneNull() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setPrenotazione(null);

            assertEquals("", mailField.getText());
            assertEquals("", codiceField.getText());
            assertEquals("", attivitaField.getText());
            assertEquals("", pianoField.getText());
            assertEquals(LocalDate.now(), datePickBeg.getValue());
            assertEquals(LocalDate.now(), datePickFin.getValue());
            assertEquals(false, radioRicorr.isSelected());
            assertEquals(true, datePickFin.isDisabled());
            assertEquals(9, hourPickBeg.getValue());
            assertEquals(11, hourPickFin.getValue());
            assertEquals(null, controller.getPrenotazione());
            assertEquals(false, controller.isSalvato());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testSetPrenotazioneEsistentePopolaCampi() throws Exception {
        Prenotazione p = new Prenotazione(
                docenteMario.getEmail(),
                aulaA101.getCodice(),
                "Lezione",
                "Ingegneria del Software",
                LocalDate.of(2026, 12, 14),
                LocalDate.of(2026, 12, 28),
                LocalTime.of(10, 0),
                LocalTime.of(12, 0),
                true
        );

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setPrenotazione(p);

            assertEquals(docenteMario.getEmail(), mailField.getText());
            assertEquals(aulaA101.getCodice(), codiceField.getText());
            assertEquals("Lezione", attivitaField.getText());
            assertEquals("Ingegneria del Software", pianoField.getText());
            assertEquals(LocalDate.of(2026, 12, 14), datePickBeg.getValue());
            assertEquals(LocalDate.of(2026, 12, 28), datePickFin.getValue());
            assertEquals(true, radioRicorr.isSelected());
            assertEquals(false, datePickFin.isDisabled());
            assertEquals(10, hourPickBeg.getValue());
            assertEquals(12, hourPickFin.getValue());
            assertEquals(p, controller.getPrenotazione());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testSalvaSeValidoCreaNuovaPrenotazioneSingola() throws Exception {
        LocalDate giorno = LocalDate.of(2026, 12, 16);

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setPrenotazione(null);
            mailField.setText("  " + docenteMario.getEmail().toUpperCase() + "  ");
            codiceField.setText("  a101  ");
            attivitaField.setText("  Seminario  ");
            pianoField.setText("  Testing JUnit  ");
            radioRicorr.setSelected(false);
            datePickBeg.setValue(giorno);
            datePickFin.setValue(giorno);
            hourPickBeg.getValueFactory().setValue(14);
            hourPickFin.getValueFactory().setValue(16);

            assertEquals(true, controller.salvaSeValido());
            assertNotNull(controller.getPrenotazione());
            assertEquals(docenteMario.getEmail(), controller.getPrenotazione().getEmailDocente());
            assertEquals(aulaA101.getCodice(), controller.getPrenotazione().getCodiceAula());
            assertEquals("Seminario", controller.getPrenotazione().getAttivita());
            assertEquals("Testing JUnit", controller.getPrenotazione().getDescrizione());
            assertEquals(giorno, controller.getPrenotazione().getDataInizio());
            assertEquals(giorno, controller.getPrenotazione().getDataFine());
            assertEquals(LocalTime.of(14, 0), controller.getPrenotazione().getOraInizio());
            assertEquals(LocalTime.of(16, 0), controller.getPrenotazione().getOraFine());
            assertEquals(false, controller.getPrenotazione().isRicorrenzaSettimanale());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testSalvaSeValidoModificaPrenotazioneEsistenteSenzaConflittoConSeStessa() throws Exception {
        LocalDate giorno = LocalDate.of(2026, 12, 18);
        Prenotazione esistente = new Prenotazione(
                docenteMario.getEmail(),
                aulaA101.getCodice(),
                "Lezione",
                "Vecchia descrizione",
                giorno,
                giorno,
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                false
        );
        archivio.getPrenotazioniArchivio().aggiungiPrenotazione(esistente);

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setPrenotazione(esistente);
            attivitaField.setText("Laboratorio");
            pianoField.setText("Nuova descrizione");
            hourPickBeg.getValueFactory().setValue(10);
            hourPickFin.getValueFactory().setValue(12);

            assertEquals(true, controller.salvaSeValido());
            assertEquals(esistente, controller.getPrenotazione());
            assertEquals("Laboratorio", esistente.getAttivita());
            assertEquals("Nuova descrizione", esistente.getDescrizione());
            assertEquals(LocalTime.of(10, 0), esistente.getOraInizio());
            assertEquals(LocalTime.of(12, 0), esistente.getOraFine());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testMetodiPrivatiOccupazioneEHandleSalva() throws Exception {
        LocalDate giorno = LocalDate.of(2026, 12, 20);
        Prenotazione occupata = new Prenotazione(
                docenteMario.getEmail(),
                aulaA101.getCodice(),
                "Lezione",
                "Occupata",
                giorno,
                giorno,
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                false
        );
        archivio.getPrenotazioniArchivio().aggiungiPrenotazione(occupata);

        Method isAulaOccupata = SchedaPrenotazioneController.class
                .getDeclaredMethod("isAulaOccupata", String.class, LocalDate.class, LocalTime.class, LocalTime.class);
        Method isDocenteOccupato = SchedaPrenotazioneController.class
                .getDeclaredMethod("isDocenteOccupato", String.class, LocalDate.class, LocalTime.class, LocalTime.class);
        Method handleSalva = SchedaPrenotazioneController.class
                .getDeclaredMethod("handleSalva", ActionEvent.class);

        isAulaOccupata.setAccessible(true);
        isDocenteOccupato.setAccessible(true);
        handleSalva.setAccessible(true);

        assertEquals(true, isAulaOccupata.invoke(controller, "A101", giorno, LocalTime.of(10, 0), LocalTime.of(12, 0)));
        assertEquals(false, isAulaOccupata.invoke(controller, "A101", giorno, LocalTime.of(11, 0), LocalTime.of(13, 0)));
        assertEquals(true, isDocenteOccupato.invoke(controller, docenteMario.getEmail(), giorno, LocalTime.of(9, 30), LocalTime.of(10, 30)));
        assertEquals(false, isDocenteOccupato.invoke(controller, docenteMario.getEmail(), giorno, LocalTime.of(11, 0), LocalTime.of(12, 0)));
        assertEquals("handleSalva", handleSalva.getName());
    }
}