/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import ProgettoIngSoftware2026.entita.Docente;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class DocenteEditDialogController implements Initializable {

    @FXML private TextField DEDmailfld;
    @FXML private TextField DEDcognomefld;
    @FXML private TextField DEDnomefld;

    private Docente docente;
    private List<Docente> docentiEsistenti;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    public void setDocentiEsistenti(List<Docente> docentiEsistenti) {
        this.docentiEsistenti = docentiEsistenti;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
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

    public boolean salvaSeValido() {
        String errorMessage = "";

        String email = DEDmailfld.getText() != null ? DEDmailfld.getText().trim() : "";
        String cognome = DEDcognomefld.getText() != null ? DEDcognomefld.getText().trim() : "";
        String nome = DEDnomefld.getText() != null ? DEDnomefld.getText().trim() : "";

        if (cognome.isEmpty()) errorMessage += "Cognome non valido!\n";
        if (nome.isEmpty()) errorMessage += "Nome non valido!\n";

        Docente temp = new Docente(cognome, nome, email);
        if (email.isEmpty() || !temp.isEmailValida()) {
            errorMessage += "L'email deve terminare con " + Docente.DOMINIO_DOCENTI + "\n";
        }

        if (!DEDmailfld.isDisabled() && docentiEsistenti != null) {
            for (Docente d : docentiEsistenti) {
                if (d.getEmail() != null && d.getEmail().equalsIgnoreCase(email)) {
                    errorMessage += "Esiste già un docente con email " + email + "!\n";
                    break;
                }
            }
        }

        if (!errorMessage.isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Campi non validi");
            alert.setHeaderText(null);
            alert.setContentText(errorMessage);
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