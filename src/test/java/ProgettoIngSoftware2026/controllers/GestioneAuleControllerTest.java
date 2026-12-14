/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Aula;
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

public class GestioneAuleControllerTest {

    private GestioneAuleController controller;
    private TableView<Aula> tableAule;
    private TableColumn<Aula, String> codiceCol;
    private TableColumn<Aula, String> nomeCol;
    private TableColumn<Aula, String> edificioCol;
    private TableColumn<Aula, String> pianoCol;
    private TableColumn<Aula, Integer> capienzaCol;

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
                controller = new GestioneAuleController();
                tableAule = new TableView<>();
                codiceCol = new TableColumn<>();
                nomeCol = new TableColumn<>();
                edificioCol = new TableColumn<>();
                pianoCol = new TableColumn<>();
                capienzaCol = new TableColumn<>();

                tableAule.getColumns().addAll(codiceCol, nomeCol, edificioCol, pianoCol, capienzaCol);

                setPrivateField(controller, "tableAule", tableAule);
                setPrivateField(controller, "GAcodiceclm", codiceCol);
                setPrivateField(controller, "GAnomeclm", nomeCol);
                setPrivateField(controller, "GAedificoclm", edificioCol);
                setPrivateField(controller, "GApianoclm", pianoCol);
                setPrivateField(controller, "GAcapienzaclm", capienzaCol);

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
    private static ObservableList<Aula> getMasterData(GestioneAuleController target) throws Exception {
        Field f = GestioneAuleController.class.getDeclaredField("masterData");
        f.setAccessible(true);
        return (ObservableList<Aula>) f.get(target);
    }

    @Test
    void testInitializeConfiguraTabellaEOrdinamento() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                assertEquals(TableView.CONSTRAINED_RESIZE_POLICY, tableAule.getColumnResizePolicy());
                assertEquals(TableColumn.SortType.ASCENDING, codiceCol.getSortType());
                assertEquals(true, tableAule.getSortOrder().contains(codiceCol));
                assertNotNull(tableAule.getItems());

                Aula aula = new Aula("A101", "Aula Magna", "Centrale", "1", 120);
                ObservableList<Aula> master = getMasterData(controller);
                master.add(aula);

                assertEquals(1, tableAule.getItems().size());
                assertEquals("A101", codiceCol.getCellData(0));
                assertEquals("Aula Magna", nomeCol.getCellData(0));
                assertEquals("Centrale", edificioCol.getCellData(0));
                assertEquals("1", pianoCol.getCellData(0));
                assertEquals(120, capienzaCol.getCellData(0));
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
    void testMetodiPrivatiPresenti() throws Exception {
        Method filtraAule = GestioneAuleController.class.getDeclaredMethod("filtraAule", String.class);
        Method handleCreaAula = GestioneAuleController.class.getDeclaredMethod("handleCreaAula");
        Method handleModificaAula = GestioneAuleController.class.getDeclaredMethod("handleModificaAula");
        Method handleEliminaAula = GestioneAuleController.class.getDeclaredMethod("handleEliminaAula");
        Method getOwnerWindow = GestioneAuleController.class.getDeclaredMethod("getOwnerWindow");

        filtraAule.setAccessible(true);
        handleCreaAula.setAccessible(true);
        handleModificaAula.setAccessible(true);
        handleEliminaAula.setAccessible(true);
        getOwnerWindow.setAccessible(true);

        assertEquals("filtraAule", filtraAule.getName());
        assertEquals("handleCreaAula", handleCreaAula.getName());
        assertEquals("handleModificaAula", handleModificaAula.getName());
        assertEquals("handleEliminaAula", handleEliminaAula.getName());
        assertEquals(null, getOwnerWindow.invoke(controller));
    }
}