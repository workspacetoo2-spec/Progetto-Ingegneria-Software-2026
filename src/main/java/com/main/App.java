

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

public class App extends Application {

    private static final String FXML_PRINCIPALE = "/ProgettoIngSoftware2026/views/MainControllerView.fxml";

    private Archivio archivio;

    @Override
    public void init() {
        this.archivio = caricaArchivioAutomatico();
    }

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

    public static void main(String[] args) {
        launch(args);
    }
}