

package com.main;

import ProgettoIngSoftware2026.controllers.MainControllerViewController;
import com.Archivio;
import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * @class App
 * Punto di ingresso JavaFX dell'applicazione con caricamento e salvataggio automatico dell'archivio.
 */

public class App extends Application {

    private static final String FXML_PRINCIPALE = "/views/MainControllerView.fxml";

    private Archivio archivio;
    
    
    @Override
    public void init() {
        this.archivio = caricaArchivioAutomatico();
    }
    
    /**
     * Inizializza il controller principale, la scena e il salvataggio alla chiusura.
     * @param stage finestra principale dell'applicazione
     */


    @Override
    public void start(Stage stage) throws IOException {
        if (this.archivio == null) {
            this.archivio = caricaArchivioAutomatico();
        }

        URL fxmlUrl = getClass().getResource(FXML_PRINCIPALE);
        if (fxmlUrl == null) {
            throw new IllegalStateException("FXML principale non trovato: " + FXML_PRINCIPALE);
        }

        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Parent root = loader.load();

        MainControllerViewController controller = loader.getController();
        if (controller != null) {
            controller.setArchivio(archivio);
            controller.setSavePath(Archivio.defaultPath());
        }

        Scene scene = new Scene(root);
        stage.setTitle("Gestione Aule, Docenti e Prenotazioni");
        stage.setScene(scene);

        // Salvataggio automatico quando l'utente chiude la finestra
        stage.setOnCloseRequest(event -> salvaArchivioAutomatico());
        stage.show();
    }
    /**
     * Esegue il salvataggio finale alla chiusura del ciclo di vita JavaFX.
     */

    @Override
    public void stop() {
        // Ultimo salvataggio automatico alla chiusura del ciclo JavaFX
        salvaArchivioAutomatico();
    }

    private Archivio caricaArchivioAutomatico() {
        try {
            return Archivio.caricaDefault();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new Archivio();
        }
    }

    private void salvaArchivioAutomatico() {
        if (archivio == null) {
            return;
        }
        try {
            archivio.salvaDefault();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Avvia l'applicazione JavaFX.
     * @param args argomenti da riga di comando
     */

    public static void main(String[] args) {
        launch(args);
    }
}