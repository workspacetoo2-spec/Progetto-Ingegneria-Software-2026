/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Prenotazione;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.MenuButton;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainControllerViewControllerTest {

    private MainControllerViewController controller;
    private BorderPane mainBorderPane;
    private Pane centerIniziale;

    private Button gestioneDocBtn;
    private Button gestioneAulaBtn;
    private Button gestionePrenBtn;

    private TextField searchBar;
    private MenuButton searchTendina;

    private TableView<Prenotazione> tableAuleLibere;
    private TableColumn<Prenotazione, LocalDate> dateBegCol;
    private TableColumn<Prenotazione, LocalDate> dateFinCol;
    private TableColumn<Prenotazione, LocalTime> hourBegCol;
    private TableColumn<Prenotazione, LocalTime> hourFinCol;
    private TableColumn<Prenotazione, String> aulaCol;

    private RadioButton radioRicorr;
    private Button cercaLibBtn;
    private DatePicker datePickInizio;
    private DatePicker datePickFine;
    private Spinner<Integer> hourPickInizio;
    private Spinner<Integer> hourPickFine;

    private Button btnCrea;
    private Button btnModifica;
    private Button btnElimina;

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
                controller = new MainControllerViewController();

                mainBorderPane = new BorderPane();
                centerIniziale = new Pane();
                mainBorderPane.setCenter(centerIniziale);

                gestioneDocBtn = new Button();
                gestioneAulaBtn = new Button();
                gestionePrenBtn = new Button();

                searchBar = new TextField();
                searchTendina = new MenuButton();

                tableAuleLibere = new TableView<>();
                dateBegCol = new TableColumn<>();
                dateFinCol = new TableColumn<>();
                hourBegCol = new TableColumn<>();
                hourFinCol = new TableColumn<>();
                aulaCol = new TableColumn<>();
                tableAuleLibere.getColumns().addAll(
                        dateBegCol, dateFinCol, hourBegCol, hourFinCol, aulaCol
                );

                radioRicorr = new RadioButton();
                cercaLibBtn = new Button();
                datePickInizio = new DatePicker();
                datePickFine = new DatePicker();
                hourPickInizio = new Spinner<>();
                hourPickFine = new Spinner<>();

                btnCrea = new Button();
                btnModifica = new Button();
                btnElimina = new Button();

                setPrivateField(controller, "mainBorderPane", mainBorderPane);
                setPrivateField(controller, "HMgestioneDOCbutton", gestioneDocBtn);
                setPrivateField(controller, "HMgestioneAULAbutton", gestioneAulaBtn);
                setPrivateField(controller, "HMgestionePRENbutton", gestionePrenBtn);
                setPrivateField(controller, "HMsearchbar", searchBar);
                setPrivateField(controller, "HMsearchtendina", searchTendina);
                setPrivateField(controller, "tableAuleLibere", tableAuleLibere);
                setPrivateField(controller, "HMdatebegclm", dateBegCol);
                setPrivateField(controller, "HMdatefinclm", dateFinCol);
                setPrivateField(controller, "HMhourbegclm", hourBegCol);
                setPrivateField(controller, "HMhourfinclm", hourFinCol);
                setPrivateField(controller, "HMaulaclm", aulaCol);
                setPrivateField(controller, "HMradioricorr", radioRicorr);
                setPrivateField(controller, "HMcercalibbutton", cercaLibBtn);
                setPrivateField(controller, "HMdatapickinizio", datePickInizio);
                setPrivateField(controller, "HMdatapickfine", datePickFine);
                setPrivateField(controller, "HMhourpickinizio", hourPickInizio);
                setPrivateField(controller, "HMhourpickfine", hourPickFine);
                setPrivateField(controller, "HMbuttoncrea", btnCrea);
                setPrivateField(controller, "HMbuttonmodifica", btnModifica);
                setPrivateField(controller, "HMbuttonelimina", btnElimina);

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

    @Test
    void testInitializeImpostaValoriPredefinitiENascondeControlliGestione() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            assertEquals(9, hourPickInizio.getValue());
            assertEquals(11, hourPickFine.getValue());
            assertEquals(LocalDate.now(), datePickInizio.getValue());
            assertEquals(LocalDate.now(), datePickFine.getValue());
            assertEquals(true, datePickFine.isDisabled());
            assertEquals(centerIniziale, mainBorderPane.getCenter());

            assertEquals(true, btnCrea.isDisabled());
            assertEquals(false, btnCrea.isVisible());
            assertEquals(false, btnCrea.isManaged());

            assertEquals(true, btnModifica.isDisabled());
            assertEquals(false, btnModifica.isVisible());
            assertEquals(false, btnModifica.isManaged());

            assertEquals(true, btnElimina.isDisabled());
            assertEquals(false, btnElimina.isVisible());
            assertEquals(false, btnElimina.isManaged());

            assertEquals(true, searchBar.isDisabled());
            assertEquals("Cerca per", searchTendina.getText());
            assertEquals(true, searchTendina.isDisabled());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testGetterSetterEMostraControlliGestione() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            Archivio archivio = new Archivio();
            Path percorso = Paths.get("target/test-archivio.dat");

            controller.setArchivio(archivio);
            controller.setSavePath(percorso);

            assertEquals(archivio, controller.getArchivio());
            assertEquals(percorso, controller.getSavePath());
            assertEquals(searchBar, controller.getHMsearchbar());
            assertEquals(searchTendina, controller.getHMsearchtendina());
            assertEquals(btnCrea, controller.getHMbuttoncrea());
            assertEquals(btnModifica, controller.getHMbuttonmodifica());
            assertEquals(btnElimina, controller.getHMbuttonelimina());

            controller.mostraControlliGestione();
            assertEquals(false, btnCrea.isDisabled());
            assertEquals(true, btnCrea.isVisible());
            assertEquals(true, btnCrea.isManaged());

            assertEquals(false, btnModifica.isDisabled());
            assertEquals(true, btnModifica.isVisible());
            assertEquals(true, btnModifica.isManaged());

            assertEquals(false, btnElimina.isDisabled());
            assertEquals(true, btnElimina.isVisible());
            assertEquals(true, btnElimina.isManaged());

            assertEquals(false, searchBar.isDisabled());
            assertEquals(false, searchTendina.isDisabled());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testSalvaArchivioSistemaConArchivioNulloNonLanciaEccezioni() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setArchivio(null);
            assertDoesNotThrow(() -> controller.salvaArchivioSistema());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testMetodiPrivatiPresentiEGetOwnerWindowNull() throws Exception {
        Method handleCerca = MainControllerViewController.class
                .getDeclaredMethod("handleCercaAuleLibere", ActionEvent.class);
        Method handleApriAule = MainControllerViewController.class
                .getDeclaredMethod("handleApriGestioneAule", ActionEvent.class);
        Method handleApriDocenti = MainControllerViewController.class
                .getDeclaredMethod("handleApriGestioneDocenti", ActionEvent.class);
        Method handleApriPrenotazioni = MainControllerViewController.class
                .getDeclaredMethod("handleApriGestionePrenotazioni", ActionEvent.class);
        Method caricaVista = MainControllerViewController.class
                .getDeclaredMethod("caricaVista", String.class, String.class);
        Method getOwnerWindow = MainControllerViewController.class
                .getDeclaredMethod("getOwnerWindow");

        handleCerca.setAccessible(true);
        handleApriAule.setAccessible(true);
        handleApriDocenti.setAccessible(true);
        handleApriPrenotazioni.setAccessible(true);
        caricaVista.setAccessible(true);
        getOwnerWindow.setAccessible(true);

        assertEquals("handleCercaAuleLibere", handleCerca.getName());
        assertEquals("handleApriGestioneAule", handleApriAule.getName());
        assertEquals("handleApriGestioneDocenti", handleApriDocenti.getName());
        assertEquals("handleApriGestionePrenotazioni", handleApriPrenotazioni.getName());
        assertEquals("caricaVista", caricaVista.getName());
        assertEquals(null, getOwnerWindow.invoke(controller));
    }
}