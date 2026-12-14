/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Docente;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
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

public class GestioneDocentiControllerTest {

    private GestioneDocentiController controller;
    private TableView<Docente> tableDocenti;
    private TableColumn<Docente, String> cognomeCol;
    private TableColumn<Docente, String> nomeCol;
    private TableColumn<Docente, String> mailCol;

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
                controller = new GestioneDocentiController();
                tableDocenti = new TableView<>();
                cognomeCol = new TableColumn<>();
                nomeCol = new TableColumn<>();
                mailCol = new TableColumn<>();

                tableDocenti.getColumns().addAll(cognomeCol, nomeCol, mailCol);

                setPrivateField(controller, "tableDocenti", tableDocenti);
                setPrivateField(controller, "GDcognomeclm", cognomeCol);
                setPrivateField(controller, "GDnomeclm", nomeCol);
                setPrivateField(controller, "GDmailclm", mailCol);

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
    private static ObservableList<Docente> getMasterData(GestioneDocentiController target) throws Exception {
        Field f = GestioneDocentiController.class.getDeclaredField("masterData");
        f.setAccessible(true);
        return (ObservableList<Docente>) f.get(target);
    }

    @Test
    void testInitializeConfiguraTabellaColonneEOrdinamento() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                assertEquals(TableView.CONSTRAINED_RESIZE_POLICY, tableDocenti.getColumnResizePolicy());
                assertEquals(TableColumn.SortType.ASCENDING, cognomeCol.getSortType());
                assertEquals(TableColumn.SortType.ASCENDING, nomeCol.getSortType());
                assertEquals(2, tableDocenti.getSortOrder().size());
                assertEquals(cognomeCol, tableDocenti.getSortOrder().get(0));
                assertEquals(nomeCol, tableDocenti.getSortOrder().get(1));

                Docente d1 = new Docente("Rossi", "Mario", "mario.rossi" + Docente.DOMINIO_DOCENTI);
                Docente d2 = new Docente("Bianchi", "Luca", "luca.bianchi" + Docente.DOMINIO_DOCENTI);
                ObservableList<Docente> master = getMasterData(controller);
                master.addAll(d1, d2);

                assertEquals(2, tableDocenti.getItems().size());
                assertEquals("Bianchi", cognomeCol.getCellData(0));
                assertEquals("Luca", nomeCol.getCellData(0));
                assertEquals("luca.bianchi" + Docente.DOMINIO_DOCENTI, mailCol.getCellData(0));
                latch.countDown();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testApplicaFiltroRicercaPerCognomeEEmail() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                Docente rossi = new Docente("Rossi", "Mario", "mario.rossi" + Docente.DOMINIO_DOCENTI);
                Docente bianchi = new Docente("Bianchi", "Luca", "luca.bianchi" + Docente.DOMINIO_DOCENTI);
                Docente verdi = new Docente("Verdi", "Anna", "anna.verdi" + Docente.DOMINIO_DOCENTI);

                ObservableList<Docente> master = getMasterData(controller);
                master.addAll(rossi, bianchi, verdi);

                // Filtro per cognome (case-insensitive e con spazi)
                controller.applicaFiltroRicerca("Cognome", "  ross  ");
                assertEquals(1, tableDocenti.getItems().size());
                assertEquals(rossi, tableDocenti.getItems().get(0));

                // Filtro per e-mail
                controller.applicaFiltroRicerca("E-mail", "luca.bianchi");
                assertEquals(1, tableDocenti.getItems().size());
                assertEquals(bianchi, tableDocenti.getItems().get(0));

                // Query vuota ripristina tutti gli elementi
                controller.applicaFiltroRicerca("Email", "");
                assertEquals(3, tableDocenti.getItems().size());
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
        Method filtraDocenti = GestioneDocentiController.class.getDeclaredMethod("filtraDocenti", String.class);
        Method handleCreaDocente = GestioneDocentiController.class.getDeclaredMethod("handleCreaDocente");
        Method handleModificaDocente = GestioneDocentiController.class.getDeclaredMethod("handleModificaDocente");
        Method handleEliminaDocente = GestioneDocentiController.class.getDeclaredMethod("handleEliminaDocente");
        Method getOwnerWindow = GestioneDocentiController.class.getDeclaredMethod("getOwnerWindow");

        filtraDocenti.setAccessible(true);
        handleCreaDocente.setAccessible(true);
        handleModificaDocente.setAccessible(true);
        handleEliminaDocente.setAccessible(true);
        getOwnerWindow.setAccessible(true);

        assertEquals("filtraDocenti", filtraDocenti.getName());
        assertEquals("handleCreaDocente", handleCreaDocente.getName());
        assertEquals("handleModificaDocente", handleModificaDocente.getName());
        assertEquals("handleEliminaDocente", handleEliminaDocente.getName());
        assertEquals(null, getOwnerWindow.invoke(controller));
    }
}