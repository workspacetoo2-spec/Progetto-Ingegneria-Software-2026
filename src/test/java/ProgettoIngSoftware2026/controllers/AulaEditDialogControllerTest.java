/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Aula;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AulaEditDialogControllerTest {

    private AulaEditDialogController controller;
    private TextField codiceField;
    private TextField nomeField;
    private TextField edificioField;
    private TextField pianoField;
    private TextField capienzaField;

    @BeforeAll
    static void initJavaFx() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        try {
            Platform.startup(latch::countDown);
        } catch (IllegalStateException alreadyStarted) {
            latch.countDown();
        }
        assertTrue(latch.await(5, TimeUnit.SECONDS));
    }

    @BeforeEach
    void setUp() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                controller = new AulaEditDialogController();
                codiceField = new TextField();
                nomeField = new TextField();
                edificioField = new TextField();
                pianoField = new TextField();
                capienzaField = new TextField();

                setPrivateField(controller, "AEDcodicefld", codiceField);
                setPrivateField(controller, "AEDnomefld", nomeField);
                setPrivateField(controller, "AEDedificiofld", edificioField);
                setPrivateField(controller, "AEDpianofld", pianoField);
                setPrivateField(controller, "AEDcapienzafld", capienzaField);

                controller.initialize(null, null);
                latch.countDown();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        assertTrue(latch.await(5, TimeUnit.SECONDS));
    }

    private static void setPrivateField(Object target, String fieldName, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(fieldName);
        f.setAccessible(true);
        f.set(target, value);
    }

    @Test
    void testMetodoPubblicoSetAulaEGetAula() throws Exception {
        Aula aula = new Aula("A101", "Aula Magna", "Centrale", "1", 100);
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setAula(aula);
            assertEquals(aula, controller.getAula());
            assertEquals("A101", codiceField.getText());
            assertTrue(codiceField.isDisabled());
            assertFalse(controller.isSalvato());
            latch.countDown();
        });
        assertTrue(latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testMetodoPubblicoSalvaSeValido() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setAula(null);
            controller.setAuleEsistenti(List.of(new Aula("B202", "Lab", "Nord", "2", 40)));
            codiceField.setText("A101");
            nomeField.setText("Aula Magna");
            edificioField.setText("Centrale");
            pianoField.setText("1");
            capienzaField.setText("100");

            assertTrue(controller.salvaSeValido());
            assertEquals("A101", controller.getAula().getCodice());
            latch.countDown();
        });
        assertTrue(latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testInvocazioneMetodoPrivatoConReflection() throws Exception {
        Method metodo = AulaEditDialogController.class
                .getDeclaredMethod("handleSalva", javafx.event.ActionEvent.class);
        metodo.setAccessible(true);

        assertNotNull(metodo);
        assertEquals("handleSalva", metodo.getName());
    }
}