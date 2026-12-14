/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.main;

import com.Archivio;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    private App app;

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
    void setUp() {
        app = new App();
    }

    private static Object getPrivateField(Object target, String fieldName) throws Exception {
        Field f = target.getClass().getDeclaredField(fieldName);
        f.setAccessible(true);
        return f.get(target);
    }

    private static void setPrivateField(Object target, String fieldName, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(fieldName);
        f.setAccessible(true);
        f.set(target, value);
    }

    @Test
    void testInitInizializzaArchivioAutomaticamente() throws Exception {
        assertDoesNotThrow(() -> app.init());

        Object archivio = getPrivateField(app, "archivio");
        assertNotNull(archivio);
        assertEquals(Archivio.class, archivio.getClass());
    }

    @Test
    void testCaricaArchivioAutomaticoRestituisceArchivioNonNullo() throws Exception {
        Method carica = App.class.getDeclaredMethod("caricaArchivioAutomatico");
        carica.setAccessible(true);

        Object risultato = carica.invoke(app);
        assertNotNull(risultato);
        assertEquals(Archivio.class, risultato.getClass());
    }

    @Test
    void testSalvaArchivioAutomaticoConArchivioNulloNonLanciaEccezioni() throws Exception {
        setPrivateField(app, "archivio", null);

        Method salva = App.class.getDeclaredMethod("salvaArchivioAutomatico");
        salva.setAccessible(true);

        assertDoesNotThrow(() -> salva.invoke(app));
    }

    @Test
    void testStopConArchivioNulloNonLanciaEccezioni() throws Exception {
        setPrivateField(app, "archivio", null);

        assertDoesNotThrow(() -> app.stop());
    }

    @Test
    void testCostanteFxmlPrincipaleDefinita() throws Exception {
        Field fxmlField = App.class.getDeclaredField("FXML_PRINCIPALE");
        fxmlField.setAccessible(true);

        String path = (String) fxmlField.get(null);
        assertNotNull(path);
        assertEquals(true, path.endsWith(".fxml"));
    }

    @Test
    void testMetodoMainPresente() throws Exception {
        Method mainMethod = App.class.getMethod("main", String[].class);
        assertEquals("main", mainMethod.getName());
    }
}