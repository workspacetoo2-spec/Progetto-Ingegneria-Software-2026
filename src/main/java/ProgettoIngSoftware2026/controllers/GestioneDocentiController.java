/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Docente;
import ProgettoIngSoftware2026.entita.Prenotazione;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class GestioneDocentiController implements Initializable {

    @FXML private TableView<Docente> tableDocenti;
    @FXML private TableColumn<Docente, String> GDcognomeclm;
    @FXML private TableColumn<Docente, String> GDnomeclm;
    @FXML private TableColumn<Docente, String> GDmailclm;

    private MainControllerViewController mainController;
    private Archivio archivio;

    private final ObservableList<Docente> masterData = FXCollections.observableArrayList();
    private FilteredList<Docente> filteredData;
    private String filtroAttivo = "COGNOME";

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        GDcognomeclm.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getCognome()));
        GDnomeclm.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getNome()));
        GDmailclm.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getEmail()));
        GDcognomeclm.setComparator(String.CASE_INSENSITIVE_ORDER);
        GDnomeclm.setComparator(String.CASE_INSENSITIVE_ORDER);
        tableDocenti.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        filteredData = new FilteredList<>(masterData, p -> true);
        SortedList<Docente> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tableDocenti.comparatorProperty());
        tableDocenti.setItems(sortedData);

        GDcognomeclm.setSortType(TableColumn.SortType.ASCENDING);
        GDnomeclm.setSortType(TableColumn.SortType.ASCENDING);
        tableDocenti.getSortOrder().addAll(GDcognomeclm, GDnomeclm);
    }

    public void setMainController(MainControllerViewController mainController) {
        this.mainController = mainController;
        this.archivio = mainController.getArchivio();

        masterData.setAll(archivio.getDocentiArchivio().getLista());
        tableDocenti.sort();

        configuraBarraRicerca();
        configuraBottoni();
    }
    
    
    public void applicaFiltroRicerca(String criterio, String query) {
    if ("Cognome".equals(criterio)) {
        filtroAttivo = "COGNOME";
    } else if ("Email".equals(criterio)) {
        filtroAttivo = "EMAIL";
    }

    String q = (query == null) ? "" : query.trim().toLowerCase();

    if (filteredData == null) {
        return;
    }

    filteredData.setPredicate(d -> {
        if (q.isEmpty()) {
            return true;
        }
        switch (filtroAttivo) {
            case "COGNOME":
                return d.getCognome() != null
                        && d.getCognome().toLowerCase().contains(q);
            case "EMAIL":
                return d.getEmail() != null
                        && d.getEmail().toLowerCase().contains(q);
            default:
                return true;
        }
    });
}

    private void configuraBarraRicerca() {
        TextField searchBar = mainController.getHMsearchbar();
        MenuButton tendina = mainController.getHMsearchtendina();

        filtroAttivo = "COGNOME";
        tendina.setText("Cognome");

        MenuItem itemCognome = new MenuItem("Cognome");
        MenuItem itemEmail = new MenuItem("E-mail");

        itemCognome.setOnAction(e -> {
            filtroAttivo = "COGNOME";
            tendina.setText("Cognome");
            filtraDocenti(searchBar.getText());
        });

        itemEmail.setOnAction(e -> {
            filtroAttivo = "EMAIL";
            tendina.setText("E-mail");
            filtraDocenti(searchBar.getText());
        });

        tendina.getItems().setAll(itemCognome, itemEmail);
        tendina.setDisable(false);

        searchBar.setDisable(false);
        searchBar.clear();
        searchBar.setOnKeyReleased(e -> filtraDocenti(searchBar.getText()));
    }

    private void configuraBottoni() {
        Button btnCrea = mainController.getHMbuttoncrea();
        Button btnModifica = mainController.getHMbuttonmodifica();
        Button btnElimina = mainController.getHMbuttonelimina();

        btnCrea.setDisable(false);
        btnModifica.setDisable(false);
        btnElimina.setDisable(false);

        btnCrea.setOnAction(e -> handleCreaDocente());
        btnModifica.setOnAction(e -> handleModificaDocente());
        btnElimina.setOnAction(e -> handleEliminaDocente());
    }

    private void filtraDocenti(String testo) {
        String cerca = (testo == null) ? "" : testo.trim().toLowerCase();

        filteredData.setPredicate(docente -> {
            if (cerca.isEmpty()) return true;
            if ("EMAIL".equals(filtroAttivo)) {
                return docente.getEmail() != null && docente.getEmail().toLowerCase().contains(cerca);
            } else {
                return docente.getCognome() != null && docente.getCognome().toLowerCase().contains(cerca);
            }
        });
    }

    private void handleCreaDocente() {
        apriDialogDocente(null);
    }

    private void handleModificaDocente() {
        Docente selezionato = tableDocenti.getSelectionModel().getSelectedItem();
        if (selezionato == null) {
            mostraAvviso("Nessuna selezione", "Seleziona un docente da modificare.");
            return;
        }
        apriDialogDocente(selezionato);
    }

    private void apriDialogDocente(Docente docente) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ProgettoIngSoftware2026/views/DocenteEditDialog.fxml"));
            DialogPane pane = loader.load();

            DocenteEditDialogController controller = loader.getController();
            controller.setDocentiEsistenti(archivio.getDocentiArchivio().getLista());
            controller.setDocente(docente);

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(pane);
            dialog.setTitle(docente == null ? "Nuovo Docente" : "Modifica Docente");

            Button btnOk = (Button) pane.lookupButton(ButtonType.OK);
            btnOk.addEventFilter(javafx.event.ActionEvent.ACTION, event -> {
                if (!controller.salvaSeValido()) {
                    event.consume();
                }
            });

            Optional<ButtonType> result = dialog.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                if (docente == null) {
                    Docente nuovo = controller.getDocente();
                    archivio.getDocentiArchivio().aggiungiDocente(nuovo);
                    masterData.add(nuovo);
                }
                tableDocenti.sort();
                tableDocenti.refresh();
                mainController.salvaArchivioSistema();
            }
        } catch (IOException e) {
            e.printStackTrace();
            mostraAvviso("Errore", "Impossibile aprire la scheda docente.");
        }
    }

    private void handleEliminaDocente() {
        Docente selezionato = tableDocenti.getSelectionModel().getSelectedItem();
        if (selezionato == null) {
            mostraAvviso("Nessuna selezione", "Seleziona un docente da eliminare.");
            return;
        }

        if (archivio.getPrenotazioniArchivio().haPrenotazioniInCorsoPerDocente(selezionato.getEmail())) {
            mostraAvviso("Operazione bloccata", "Impossibile eliminare il docente: ha prenotazioni in corso.");
            return;
        }

        Alert conferma = new Alert(AlertType.CONFIRMATION);
        conferma.setTitle("Conferma eliminazione");
        conferma.setHeaderText("Eliminare il docente " + selezionato.getCognome() + " " + selezionato.getNome() + "?");
        conferma.setContentText("L'operazione non è reversibile.");

        Optional<ButtonType> res = conferma.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            archivio.getDocentiArchivio().eliminaDocente(selezionato);
            masterData.remove(selezionato);
            mainController.salvaArchivioSistema();
        }
    }

    private void mostraAvviso(String titolo, String msg) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}