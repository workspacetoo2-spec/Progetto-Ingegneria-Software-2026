/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Docente;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;

/**
 * @class DocenteEditDialogController
 * Controller JavaFX della finestra di creazione e modifica di un docente.
 */
public class DocenteEditDialogController implements Initializable {

    @FXML private TextField DEDmailfld;
    @FXML private TextField DEDcognomefld;
    @FXML private TextField DEDnomefld;

    private Docente docente;
    private List<Docente> docentiEsistenti = new ArrayList<>();
    private boolean salvato = false;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
    /**
     * Imposta la lista dei docenti esistenti per verificare l'univocità dell'email.
     * @param docentiEsistenti elenco dei docenti già presenti
     */

    public void setDocentiEsistenti(List<Docente> docentiEsistenti) {
        this.docentiEsistenti = (docentiEsistenti != null) ? docentiEsistenti : new ArrayList<>();
    }
    
    /**
     * Prepopola i campi per la modifica o li azzera per un nuovo docente.
     * @param docente docente da modificare, oppure {@code null} per un nuovo inserimento
     */

    public void setDocente(Docente docente) {
        this.docente = docente;
        this.salvato = false;
        if (docente == null) {
            DEDmailfld.setText("");
            DEDmailfld.setDisable(false);
            DEDcognomefld.setText("");
            DEDnomefld.setText("");
        } else {
            DEDmailfld.setText(docente.getEmail());
            DEDmailfld.setDisable(true);
            DEDcognomefld.setText(docente.getCognome());
            DEDnomefld.setText(docente.getNome());
        }
    }

    public Docente getDocente() {
        return docente;
    }
    /**
     * Indica se l'operazione è stata confermata e salvata.
     * @return {@code true} se salvato, {@code false} altrimenti
     */

    public boolean isSalvato() {
        return salvato;
    }
    
    /**
     * Gestisce la chiusura da X senza considerare l'operazione salvata.
     * @param dialog finestra di dialogo associata
     */
    public void abilitaChiusuraX(Dialog<ButtonType> dialog) {
    DialogPane pane = dialog.getDialogPane();
    if (!pane.getButtonTypes().contains(ButtonType.CANCEL)) {
        pane.getButtonTypes().add(ButtonType.CANCEL);
    }
    Node cancelBtn = pane.lookupButton(ButtonType.CANCEL);
    if (cancelBtn != null) {
        cancelBtn.setVisible(false);
        cancelBtn.setManaged(false);
    }

    dialog.setResultConverter(buttonType -> {
        if (buttonType == null || buttonType.getButtonData().isCancelButton()) {
            salvato = false;
            return null;
        }
        return buttonType;
    });
}

    @FXML
    private void handleSalva(ActionEvent event) {
        if (salvaSeValido()) {
            salvato = true;
            DEDmailfld.getScene().getWindow().hide();
        }
    }
    
    /**
     * Valida i campi inseriti e crea o aggiorna l'oggetto {@link Docente}.
     * @return {@code true} se valido, {@code false} in caso di errore
     */

    public boolean salvaSeValido() {
        StringBuilder errorMessage = new StringBuilder();

        String email = DEDmailfld.getText() != null ? DEDmailfld.getText().trim() : "";
        String cognome = DEDcognomefld.getText() != null ? DEDcognomefld.getText().trim() : "";
        String nome = DEDnomefld.getText() != null ? DEDnomefld.getText().trim() : "";

        if (cognome.isEmpty()) errorMessage.append("Cognome non valido!\n");
        if (nome.isEmpty()) errorMessage.append("Nome non valido!\n");

        Docente temp = new Docente(cognome, nome, email);
        if (email.isEmpty() || !temp.isEmailValida()) {
            errorMessage.append("L'email deve terminare con ").append(Docente.DOMINIO_DOCENTI).append("\n");
        }

        if (!DEDmailfld.isDisabled()) {
            for (Docente d : docentiEsistenti) {
                if (d != null && d.getEmail() != null && d.getEmail().equalsIgnoreCase(email)) {
                    errorMessage.append("Esiste già un docente con email ").append(email).append("!\n");
                    break;
                }
            }
        }

        if (errorMessage.length() > 0) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Campi non validi");
            alert.setHeaderText(null);
            alert.setContentText(errorMessage.toString());
            alert.showAndWait();
            return false;
        }

        if (docente == null) {
            docente = temp;
        } else {
            docente.setCognome(cognome);
            docente.setNome(nome);
        }
        return true;
    }
}