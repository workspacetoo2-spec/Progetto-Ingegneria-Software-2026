/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Prenotazione;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestionePrenotazioniControllerTest {

    private GestionePrenotazioniController controller;
    private TableView<Prenotazione> tablePrenotazioni;
    private TableColumn<Prenotazione, String> mailCol;
    private TableColumn<Prenotazione, String> codiceCol;
    private TableColumn<Prenotazione, String> attivitaCol;
    private TableColumn<Prenotazione, String> descrizioneCol;
    private TableColumn<Prenotazione, LocalDate> dateBegCol;
    private TableColumn<Prenotazione, LocalDate> dateFinCol;
    private TableColumn<Prenotazione, LocalTime> hourBegCol;
    private TableColumn<Prenotazione, LocalTime> hourFinCol;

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
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                controller = new GestionePrenotazioniController();
                tablePrenotazioni = new TableView<>();
                mailCol = new TableColumn<>();
                codiceCol = new TableColumn<>();
                attivitaCol = new TableColumn<>();
                descrizioneCol = new TableColumn<>();
                dateBegCol = new TableColumn<>();
                dateFinCol = new TableColumn<>();
                hourBegCol = new TableColumn<>();
                hourFinCol = new TableColumn<>();

                tablePrenotazioni.getColumns().addAll(
                        mailCol, codiceCol, attivitaCol, descrizioneCol,
                        dateBegCol, dateFinCol, hourBegCol, hourFinCol
                );

                setPrivateField(controller, "tablePrenotazioni", tablePrenotazioni);
                setPrivateField(controller, "GPmailclm", mailCol);
                setPrivateField(controller, "GPcodiceclm", codiceCol);
                setPrivateField(controller, "GPattivitaclm", attivitaCol);
                setPrivateField(controller, "GPdescrizioneclm", descrizioneCol);
                setPrivateField(controller, "GPdatebegclm", dateBegCol);
                setPrivateField(controller, "GPdatefinclm", dateFinCol);
                setPrivateField(controller, "GPhourbegclm", hourBegCol);
                setPrivateField(controller, "GPhourfinclm", hourFinCol);

                controller.initialize(null, null);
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

    @SuppressWarnings("unchecked")
    private static ObservableList<Prenotazione> getMasterData(GestionePrenotazioniController target) throws Exception {
        Field f = GestionePrenotazioniController.class.getDeclaredField("masterData");
        f.setAccessible(true);
        return (ObservableList<Prenotazione>) f.get(target);
    }

    @Test
    void testInitializeConfiguraColonneEOrdinamento() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                assertEquals(TableView.CONSTRAINED_RESIZE_POLICY, tablePrenotazioni.getColumnResizePolicy());
                assertEquals(TableColumn.SortType.ASCENDING, dateBegCol.getSortType());
                assertEquals(TableColumn.SortType.ASCENDING, hourBegCol.getSortType());
                assertEquals(2, tablePrenotazioni.getSortOrder().size());
                assertEquals(dateBegCol, tablePrenotazioni.getSortOrder().get(0));
                assertEquals(hourBegCol, tablePrenotazioni.getSortOrder().get(1));

                Prenotazione p = new Prenotazione(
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
                getMasterData(controller).add(p);

                assertEquals(1, tablePrenotazioni.getItems().size());
                assertEquals("mario.rossi@unisa.it", mailCol.getCellData(0));
                assertEquals("A101", codiceCol.getCellData(0));
                assertEquals("Lezione", attivitaCol.getCellData(0));
                assertEquals("Programmazione Java", descrizioneCol.getCellData(0));
                assertEquals(LocalDate.of(2026, 12, 14), dateBegCol.getCellData(0));
                assertEquals(LocalDate.of(2026, 12, 14), dateFinCol.getCellData(0));
                assertEquals(LocalTime.of(9, 0), hourBegCol.getCellData(0));
                assertEquals(LocalTime.of(11, 0), hourFinCol.getCellData(0));
                latch.countDown();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testApplicaFiltroRicercaPerAulaEDocente() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                Prenotazione p1 = new Prenotazione(
                        "mario.rossi@unisa.it",
                        "A101",
                        "Lezione",
                        "Java",
                        LocalDate.of(2026, 12, 14),
                        LocalDate.of(2026, 12, 14),
                        LocalTime.of(9, 0),
                        LocalTime.of(11, 0),
                        false
                );
                Prenotazione p2 = new Prenotazione(
                        "anna.verdi@unisa.it",
                        "B202",
                        "Seminario",
                        "Testing",
                        LocalDate.of(2026, 12, 15),
                        LocalDate.of(2026, 12, 15),
                        LocalTime.of(14, 0),
                        LocalTime.of(16, 0),
                        false
                );
                getMasterData(controller).addAll(p1, p2);

                controller.applicaFiltroRicerca("Codice aula", "  b202  ");
                assertEquals(1, tablePrenotazioni.getItems().size());
                assertEquals(p2, tablePrenotazioni.getItems().get(0));

                controller.applicaFiltroRicerca("Email docente", "mario.rossi");
                assertEquals(1, tablePrenotazioni.getItems().size());
                assertEquals(p1, tablePrenotazioni.getItems().get(0));

                controller.applicaFiltroRicerca("Email docente", "");
                assertEquals(2, tablePrenotazioni.getItems().size());
                latch.countDown();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testAttivaGestioneSenzaMainControllerNonLanciaEccezioni() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            assertDoesNotThrow(() -> controller.attivaGestione());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testMetodiPrivatiPresentiEGetOwnerWindowNull() throws Exception {
        Method filtraPrenotazioni = GestionePrenotazioniController.class
                .getDeclaredMethod("filtraPrenotazioni", String.class);
        Method handleCreaPrenotazione = GestionePrenotazioniController.class
                .getDeclaredMethod("handleCreaPrenotazione");
        Method handleModificaPrenotazione = GestionePrenotazioniController.class
                .getDeclaredMethod("handleModificaPrenotazione");
        Method handleEliminaPrenotazione = GestionePrenotazioniController.class
                .getDeclaredMethod("handleEliminaPrenotazione");
        Method getOwnerWindow = GestionePrenotazioniController.class
                .getDeclaredMethod("getOwnerWindow");

        filtraPrenotazioni.setAccessible(true);
        handleCreaPrenotazione.setAccessible(true);
        handleModificaPrenotazione.setAccessible(true);
        handleEliminaPrenotazione.setAccessible(true);
        getOwnerWindow.setAccessible(true);

        assertEquals("filtraPrenotazioni", filtraPrenotazioni.getName());
        assertEquals("handleCreaPrenotazione", handleCreaPrenotazione.getName());
        assertEquals("handleModificaPrenotazione", handleModificaPrenotazione.getName());
        assertEquals("handleEliminaPrenotazione", handleEliminaPrenotazione.getName());
        assertEquals(null, getOwnerWindow.invoke(controller));
    }
}