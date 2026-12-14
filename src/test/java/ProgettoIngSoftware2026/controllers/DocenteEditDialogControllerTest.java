/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Docente;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocenteEditDialogControllerTest {

    private DocenteEditDialogController controller;
    private TextField mailField;
    private TextField cognomeField;
    private TextField nomeField;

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
                controller = new DocenteEditDialogController();
                mailField = new TextField();
                cognomeField = new TextField();
                nomeField = new TextField();

                setPrivateField(controller, "DEDmailfld", mailField);
                setPrivateField(controller, "DEDcognomefld", cognomeField);
                setPrivateField(controller, "DEDnomefld", nomeField);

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
    void testSetDocenteNullAbilitaEmailESvuotaCampi() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setDocente(null);
            assertEquals("", mailField.getText());
            assertEquals(false, mailField.isDisabled());
            assertEquals("", cognomeField.getText());
            assertEquals("", nomeField.getText());
            assertEquals(null, controller.getDocente());
            assertEquals(false, controller.isSalvato());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testSetDocenteEsistentePopolaEDisabilitaEmail() throws Exception {
        String email = "mario.rossi" + Docente.DOMINIO_DOCENTI;
        Docente esistente = new Docente("Rossi", "Mario", email);

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setDocente(esistente);
            assertEquals(email, mailField.getText());
            assertEquals(true, mailField.isDisabled());
            assertEquals("Rossi", cognomeField.getText());
            assertEquals("Mario", nomeField.getText());
            assertEquals(esistente, controller.getDocente());
            assertEquals(false, controller.isSalvato());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testSalvaSeValidoCreaNuovoDocenteConTrim() throws Exception {
        String emailValida = "luca.bianchi" + Docente.DOMINIO_DOCENTI;
        Docente altro = new Docente("Verdi", "Anna", "anna.verdi" + Docente.DOMINIO_DOCENTI);

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setDocente(null);
            controller.setDocentiEsistenti(List.of(altro));

            mailField.setText("  " + emailValida + "  ");
            cognomeField.setText("  Bianchi  ");
            nomeField.setText("  Luca  ");

            assertEquals(true, controller.salvaSeValido());
            assertEquals("Bianchi", controller.getDocente().getCognome());
            assertEquals("Luca", controller.getDocente().getNome());
            assertEquals(emailValida, controller.getDocente().getEmail());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testSalvaSeValidoModificaDocenteEsistente() throws Exception {
        String email = "mario.rossi" + Docente.DOMINIO_DOCENTI;
        Docente esistente = new Docente("Rossi", "Mario", email);

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.setDocente(esistente);
            cognomeField.setText("Rossi Modificato");
            nomeField.setText("Marco");

            assertEquals(true, controller.salvaSeValido());
            assertEquals(esistente, controller.getDocente());
            assertEquals("Rossi Modificato", esistente.getCognome());
            assertEquals("Marco", esistente.getNome());
            assertEquals(email, esistente.getEmail());
            latch.countDown();
        });
        assertEquals(true, latch.await(5, TimeUnit.SECONDS));
    }

    @Test
    void testMetodoPrivatoHandleSalvaPresente() throws Exception {
        Method handleSalva = DocenteEditDialogController.class
                .getDeclaredMethod("handleSalva", ActionEvent.class);
        handleSalva.setAccessible(true);

        assertEquals("handleSalva", handleSalva.getName());
    }
}