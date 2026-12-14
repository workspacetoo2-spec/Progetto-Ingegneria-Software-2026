/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Aula;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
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
import javafx.stage.Window;

public class GestioneAuleController implements Initializable {

    @FXML private TableView<Aula> tableAule;
    @FXML private TableColumn<Aula, String> GAcodiceclm;
    @FXML private TableColumn<Aula, String> GAnomeclm;
    @FXML private TableColumn<Aula, String> GAedificoclm;
    @FXML private TableColumn<Aula, String> GApianoclm;
    @FXML private TableColumn<Aula, Integer> GAcapienzaclm;

    private MainControllerViewController mainController;
    private Archivio archivio;

    private final ObservableList<Aula> masterData = FXCollections.observableArrayList();
    private FilteredList<Aula> filteredData;
    private String filtroAttivo = "CODICE";

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        GAcodiceclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getCodice(), "")));
        GAnomeclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getNome(), "")));
        GAedificoclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getEdificio(), "")));
        GApianoclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getPiano(), "")));
        GAcapienzaclm.setCellValueFactory(cd ->
                new SimpleIntegerProperty(cd.getValue().getCapienza()).asObject());

        tableAule.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        filteredData = new FilteredList<>(masterData, p -> true);
        SortedList<Aula> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tableAule.comparatorProperty());
        tableAule.setItems(sortedData);

        GAcodiceclm.setSortType(TableColumn.SortType.ASCENDING);
        tableAule.getSortOrder().add(GAcodiceclm);
    }

    public void setMainController(MainControllerViewController mainController) {
        this.mainController = mainController;
        this.archivio = mainController.getArchivio();

        masterData.setAll(archivio.getAuleArchivio().getLista());
        tableAule.sort();

        configuraBarraRicerca();
        configuraBottoni();
    }

    private void configuraBarraRicerca() {
        TextField searchBar = mainController.getHMsearchbar();
        MenuButton tendina = mainController.getHMsearchtendina();

        filtroAttivo = "CODICE";
        tendina.setText("Codice");

        MenuItem itemCodice = new MenuItem("Codice");
        MenuItem itemNome = new MenuItem("Nome");
        MenuItem itemCapienza = new MenuItem("Capienza");

        itemCodice.setOnAction(e -> {
            filtroAttivo = "CODICE";
            tendina.setText("Codice");
            filtraAule(searchBar.getText());
        });

        itemNome.setOnAction(e -> {
            filtroAttivo = "NOME";
            tendina.setText("Nome");
            filtraAule(searchBar.getText());
        });

        itemCapienza.setOnAction(e -> {
            filtroAttivo = "CAPIENZA";
            tendina.setText("Capienza");
            filtraAule(searchBar.getText());
        });

        tendina.getItems().setAll(itemCodice, itemNome, itemCapienza);
        tendina.setDisable(false);

        searchBar.setDisable(false);
        searchBar.clear();
        searchBar.setOnKeyReleased(e -> filtraAule(searchBar.getText()));
    }

    private void configuraBottoni() {
        if (mainController == null) {
            return;
        }
        Button btnCrea = mainController.getHMbuttoncrea();
        Button btnModifica = mainController.getHMbuttonmodifica();
        Button btnElimina = mainController.getHMbuttonelimina();

        btnCrea.setDisable(false);
        btnModifica.setDisable(false);
        btnElimina.setDisable(false);

        btnCrea.setOnAction(e -> handleCreaAula());
        btnModifica.setOnAction(e -> handleModificaAula());
        btnElimina.setOnAction(e -> handleEliminaAula());
    }

    private void filtraAule(String testo) {
        String cerca = (testo == null) ? "" : testo.trim().toLowerCase();

        filteredData.setPredicate(aula -> {
            if (aula == null) {
                return false;
            }
            if (cerca.isEmpty()) {
                return true;
            }
            if ("NOME".equals(filtroAttivo)) {
                return aula.getNome() != null && aula.getNome().toLowerCase().contains(cerca);
            } else if ("CAPIENZA".equals(filtroAttivo)) {
                return String.valueOf(aula.getCapienza()).contains(cerca);
            } else {
                return aula.getCodice() != null && aula.getCodice().toLowerCase().contains(cerca);
            }
        });
    }

    public void attivaGestione() {
        if (mainController == null) {
            return;
        }
        mainController.mostraControlliGestione();
        configuraBarraRicerca();
        configuraBottoni();
    }

    private void handleCreaAula() {
        apriDialogAula(null);
    }

    private void handleModificaAula() {
        Aula selezionata = tableAule.getSelectionModel().getSelectedItem();
        if (selezionata == null) {
            mostraAvviso("Nessuna selezione", "Seleziona un'aula da modificare.");
            return;
        }
        apriDialogAula(selezionata);
    }

    private void apriDialogAula(Aula aula) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ProgettoIngSoftware2026/views/AulaEditDialog.fxml"));
            DialogPane pane = loader.load();

            AulaEditDialogController controller = loader.getController();
            controller.setAuleEsistenti(archivio.getAuleArchivio().getLista());
            controller.setAula(aula);

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(pane);
            dialog.setTitle(aula == null ? "Nuova Aula" : "Modifica Aula");
            Window owner = getOwnerWindow();
            if (owner != null) {
                dialog.initOwner(owner);
            }

            Button btnOk = (Button) pane.lookupButton(ButtonType.OK);
            if (btnOk != null) {
                btnOk.addEventFilter(ActionEvent.ACTION, event -> {
                    if (!controller.salvaSeValido()) {
                        event.consume();
                    }
                });
            }

            Optional<ButtonType> result = dialog.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                if (aula == null) {
                    Aula nuova = controller.getAula();
                    archivio.getAuleArchivio().aggiungiAula(nuova);
                    masterData.add(nuova);
                } else {
                    Aula aggiornata = controller.getAula();
                    int idx = masterData.indexOf(aula);
                    if (idx >= 0) {
                        if (aggiornata != null) {
                            masterData.set(idx, aggiornata);
                        } else {
                            masterData.set(idx, aula);
                        }
                    }
                }
                tableAule.sort();
                tableAule.refresh();
                mainController.salvaArchivioSistema();
            }
        } catch (IOException e) {
            e.printStackTrace();
            mostraAvviso("Errore", "Impossibile aprire la scheda aula.");
        }
    }

    private void handleEliminaAula() {
        Aula selezionata = tableAule.getSelectionModel().getSelectedItem();
        if (selezionata == null) {
            mostraAvviso("Nessuna selezione", "Seleziona un'aula da eliminare.");
            return;
        }

        if (archivio.getPrenotazioniArchivio().haPrenotazioniInCorsoPerAula(selezionata.getCodice())) {
            mostraAvviso("Operazione bloccata", "Impossibile eliminare l'aula: ha prenotazioni in corso.");
            return;
        }

        Alert conferma = new Alert(AlertType.CONFIRMATION);
        conferma.setTitle("Conferma eliminazione");
        conferma.setHeaderText("Eliminare l'aula " + selezionata.getCodice() + "?");
        conferma.setContentText("L'operazione non è reversibile.");
        Window owner = getOwnerWindow();
        if (owner != null) {
            conferma.initOwner(owner);
        }

        Optional<ButtonType> res = conferma.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            archivio.getAuleArchivio().eliminaAula(selezionata);
            masterData.remove(selezionata);
            mainController.salvaArchivioSistema();
        }
    }

    private Window getOwnerWindow() {
        if (tableAule != null && tableAule.getScene() != null) {
            return tableAule.getScene().getWindow();
        }
        return null;
    }

    private void mostraAvviso(String titolo, String msg) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        Window owner = getOwnerWindow();
        if (owner != null) {
            alert.initOwner(owner);
        }
        alert.showAndWait();
    }
}