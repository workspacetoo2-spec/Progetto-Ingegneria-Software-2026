/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Aula;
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
 * @class AulaEditDialogController
 * Controller JavaFX della finestra di creazione e modifica di un'aula.
 */
public class AulaEditDialogController implements Initializable {

    @FXML private TextField AEDcodicefld;
    @FXML private TextField AEDnomefld;
    @FXML private TextField AEDedificiofld;
    @FXML private TextField AEDpianofld;
    @FXML private TextField AEDcapienzafld;

    private Aula aula;
    private List<Aula> auleEsistenti = new ArrayList<>();
    private boolean salvato = false;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
    /**
     * Imposta la lista delle aule esistenti per il controllo univocità del codice.
     * @param auleEsistenti elenco delle aule già presenti
     */

    public void setAuleEsistenti(List<Aula> auleEsistenti) {
        this.auleEsistenti = (auleEsistenti != null) ? auleEsistenti : new ArrayList<>();
    }
    
    /**
     * Prepopola i campi per la modifica o li resetta per una nuova aula.
     * @param aula aula da modificare, oppure {@code null} per crearne una nuova
     */

    public void setAula(Aula aula) {
        this.aula = aula;
        this.salvato = false;
        if (aula == null) {
            AEDcodicefld.setText("");
            AEDcodicefld.setDisable(false);
            AEDnomefld.setText("");
            AEDedificiofld.setText("");
            AEDpianofld.setText("");
            AEDcapienzafld.setText("");
        } else {
            AEDcodicefld.setText(aula.getCodice());
            AEDcodicefld.setDisable(true);
            AEDnomefld.setText(aula.getNome());
            AEDedificiofld.setText(aula.getEdificio());
            AEDpianofld.setText(aula.getPiano());
            AEDcapienzafld.setText(String.valueOf(aula.getCapienza()));
        }
    }
    /**
     * Restituisce l'aula creata o aggiornata.
     * @return istanza di {@link Aula}
     */

    public Aula getAula() {
        return aula;
    }
    /**
     * Indica se l'utente ha confermato e salvato le modifiche.
     * @return {@code true} se salvato, {@code false} altrimenti
     */

    public boolean isSalvato() {
        return salvato;
    }

    @FXML
    private void handleSalva(ActionEvent event) {
        if (salvaSeValido()) {
        salvato = true;
        AEDcodicefld.getScene().getWindow().hide();
    }
    }
    /**
     * Gestisce la chiusura tramite pulsante X marcando l'operazione come non salvata.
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
    /**
     * Valida i campi del form e crea o aggiorna l'oggetto {@link Aula}.
     * @return {@code true} se i dati sono validi, {@code false} in caso di errore
     */

    public boolean salvaSeValido() {
        StringBuilder errorMessage = new StringBuilder();

        String codice = AEDcodicefld.getText() != null ? AEDcodicefld.getText().trim() : "";
        String nome = AEDnomefld.getText() != null ? AEDnomefld.getText().trim() : "";
        String edificio = AEDedificiofld.getText() != null ? AEDedificiofld.getText().trim() : "";
        String piano = AEDpianofld.getText() != null ? AEDpianofld.getText().trim() : "";
        String capStr = AEDcapienzafld.getText() != null ? AEDcapienzafld.getText().trim() : "";

        if (codice.isEmpty()) {
            errorMessage.append("Codice non valido!\n");
        } else if (!AEDcodicefld.isDisabled()) {
            Aula temp = new Aula(codice, nome, edificio, piano, 1);
            if (!temp.isCodiceValido()) {
                errorMessage.append("Formato del codice aula non valido!\n");
            }
        }

        if (nome.isEmpty()) errorMessage.append("Nome non valido!\n");
        if (edificio.isEmpty()) errorMessage.append("Edificio non valido!\n");
        if (piano.isEmpty()) errorMessage.append("Piano non valido!\n");

        if (!AEDcodicefld.isDisabled()) {
            for (Aula a : auleEsistenti) {
                if (a != null && a.getCodice() != null && a.getCodice().equalsIgnoreCase(codice)) {
                    errorMessage.append("Esiste già un'aula con codice ").append(codice).append("!\n");
                    break;
                }
            }
        }

        int capienza = 0;
        try {
            capienza = Integer.parseInt(capStr);
            if (capienza <= 0) {
                errorMessage.append("La capienza deve essere maggiore di 0!\n");
            }
        } catch (NumberFormatException e) {
            errorMessage.append("Capienza deve essere un numero!\n");
        }

        if (errorMessage.length() > 0) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Campi non validi");
            alert.setHeaderText(null);
            alert.setContentText(errorMessage.toString());
            alert.showAndWait();
            return false;
        }

        if (aula == null) {
            aula = new Aula(codice, nome, edificio, piano, capienza);
        } else {
            aula.setNome(nome);
            aula.setEdificio(edificio);
            aula.setPiano(piano);
            aula.setCapienza(capienza);
        }
        return true;
    }
}