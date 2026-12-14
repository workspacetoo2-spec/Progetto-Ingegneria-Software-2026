/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Prenotazione;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleObjectProperty;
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

/**
 * Controller JavaFX per la visualizzazione, ricerca, modifica ed eliminazione delle prenotazioni.
 */

public class GestionePrenotazioniController implements Initializable {

    @FXML private TableView<Prenotazione> tablePrenotazioni;
    @FXML private TableColumn<Prenotazione, String> GPmailclm;
    @FXML private TableColumn<Prenotazione, String> GPcodiceclm;
    @FXML private TableColumn<Prenotazione, String> GPattivitaclm;
    @FXML private TableColumn<Prenotazione, String> GPdescrizioneclm;
    @FXML private TableColumn<Prenotazione, LocalDate> GPdatebegclm;
    @FXML private TableColumn<Prenotazione, LocalDate> GPdatefinclm;
    @FXML private TableColumn<Prenotazione, LocalTime> GPhourbegclm;
    @FXML private TableColumn<Prenotazione, LocalTime> GPhourfinclm;

    private MainControllerViewController mainController;
    private Archivio archivio;

    private final ObservableList<Prenotazione> masterData = FXCollections.observableArrayList();
    private FilteredList<Prenotazione> filteredData;
    private String filtroAttivo = "AULA";
    
    /**
     * Inizializza colonne, filtro, ordinamento per data e ora e ridimensionamento tabella.
     * @param url posizione del file FXML
     * @param rb risorse per la localizzazione
     */

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        GPmailclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getEmailDocente(), "")));
        GPcodiceclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getCodiceAula(), "")));
        GPattivitaclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getAttivita(), "")));
        GPdescrizioneclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getDescrizione(), "")));
        GPdatebegclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getDataInizio()));
        GPdatefinclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getDataFine()));
        GPhourbegclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getOraInizio()));
        GPhourfinclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getOraFine()));

        tablePrenotazioni.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        filteredData = new FilteredList<>(masterData, p -> true);
        SortedList<Prenotazione> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tablePrenotazioni.comparatorProperty());
        tablePrenotazioni.setItems(sortedData);

        GPdatebegclm.setSortType(TableColumn.SortType.ASCENDING);
        GPhourbegclm.setSortType(TableColumn.SortType.ASCENDING);
        tablePrenotazioni.getSortOrder().addAll(GPdatebegclm, GPhourbegclm);
    }
    
    /**
     * Collega il controller principale, carica le prenotazioni e attiva ricerca e pulsanti.
     * @param mainController controller principale dell'applicazione
     */
            
            

    public void setMainController(MainControllerViewController mainController) {
        this.mainController = mainController;
        this.archivio = mainController.getArchivio();

        masterData.setAll(archivio.getPrenotazioniArchivio().getLista());
        tablePrenotazioni.sort();

        configuraBarraRicerca();
        configuraBottoni();
    }
    
    /**
     * Configura barra di ricerca, menu dei criteri (Aula/Docente) e filtro dinamico.
     */

    private void configuraBarraRicerca() {
        TextField searchBar = mainController.getHMsearchbar();
        MenuButton tendina = mainController.getHMsearchtendina();

        filtroAttivo = "AULA";
        tendina.setText("Aula");

        MenuItem itemAula = new MenuItem("Aula");
        MenuItem itemDocente = new MenuItem("Docente");

        itemAula.setOnAction(e -> {
            filtroAttivo = "AULA";
            tendina.setText("Aula");
            filtraPrenotazioni(searchBar.getText());
        });

        itemDocente.setOnAction(e -> {
            filtroAttivo = "DOCENTE";
            tendina.setText("Docente");
            filtraPrenotazioni(searchBar.getText());
        });

        tendina.getItems().setAll(itemAula, itemDocente);
        tendina.setDisable(false);

        searchBar.setDisable(false);
        searchBar.clear();
        searchBar.setOnKeyReleased(e -> filtraPrenotazioni(searchBar.getText()));
    }
    
    /**
     * Abilita e collega i pulsanti di creazione, modifica ed eliminazione prenotazione.
     */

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

        btnCrea.setOnAction(e -> handleCreaPrenotazione());
        btnModifica.setOnAction(e -> handleModificaPrenotazione());
        btnElimina.setOnAction(e -> handleEliminaPrenotazione());
    }
    
    /**
     * Filtra le prenotazioni in base al testo e al criterio di ricerca attivo.
     * @param testo testo da cercare
     */

    private void filtraPrenotazioni(String testo) {
        String cerca = (testo == null) ? "" : testo.trim().toLowerCase();

        filteredData.setPredicate(p -> {
            if (p == null) {
                return false;
            }
            if (cerca.isEmpty()) {
                return true;
            }
            if ("DOCENTE".equals(filtroAttivo)) {
                return p.getEmailDocente() != null && p.getEmailDocente().toLowerCase().contains(cerca);
            } else {
                return p.getCodiceAula() != null && p.getCodiceAula().toLowerCase().contains(cerca);
            }
        });
    }
    /**
     * Mostra i controlli di gestione e inizializza ricerca e pulsanti per le prenotazioni.
     */
    public void attivaGestione() {
        if (mainController == null) {
            return;
        }
        mainController.mostraControlliGestione();
        configuraBarraRicerca();
        configuraBottoni();
    }

    private void handleCreaPrenotazione() {
        apriDialogPrenotazione(null);
    }
    
    /**
     * Apre la finestra di dialogo per modificare la prenotazione selezionata.
     */

    private void handleModificaPrenotazione() {
        Prenotazione selezionata = tablePrenotazioni.getSelectionModel().getSelectedItem();
        if (selezionata == null) {
            mostraAvviso("Nessuna selezione", "Seleziona una prenotazione da modificare.");
            return;
        }
        apriDialogPrenotazione(selezionata);
    }
    
    /**
     * Carica e mostra la dialog di creazione/modifica prenotazione, salvando se confermato.
     * @param prenotazione prenotazione da modificare, oppure {@code null} per crearne una nuova
     */

    private void apriDialogPrenotazione(Prenotazione prenotazione) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/schedaprenotazione.fxml"));
        DialogPane pane = loader.load();

        SchedaPrenotazioneController controller = loader.getController();
        controller.setArchivio(archivio);
        controller.setPrenotazione(prenotazione);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setDialogPane(pane);
        dialog.setTitle(prenotazione == null ? "Nuova Prenotazione" : "Modifica Prenotazione");
        Window owner = getOwnerWindow();
        if (owner != null) {
            dialog.initOwner(owner);
        }

        dialog.showAndWait();

        if (controller.isSalvato()) {
            if (prenotazione == null) {
                Prenotazione nuova = controller.getPrenotazione();
                archivio.getPrenotazioniArchivio().aggiungiPrenotazione(nuova);
                masterData.add(nuova);
            } else {
                Prenotazione aggiornata = controller.getPrenotazione();
                int idx = masterData.indexOf(prenotazione);
                if (idx >= 0) {
                    if (aggiornata != null) {
                        masterData.set(idx, aggiornata);
                    } else {
                        masterData.set(idx, prenotazione);
                    }
                }
            }
            tablePrenotazioni.sort();
            tablePrenotazioni.refresh();
            mainController.salvaArchivioSistema();
        }
    } catch (IOException e) {
        e.printStackTrace();
        mostraAvviso("Errore", "Impossibile aprire la scheda prenotazione.");
    }
}
    
    /**
     * Applica un filtro di ricerca per codice aula o email docente.
     * @param criterio criterio di filtro ({@code Codice aula} o {@code Email docente})
     * @param query testo da cercare
     */

    public void applicaFiltroRicerca(String criterio, String query) {
        if ("Codice aula".equals(criterio)) {
            filtroAttivo = "AULA";
        } else if ("Email docente".equals(criterio)) {
            filtroAttivo = "DOCENTE";
        }

        String q = (query == null) ? "" : query.trim().toLowerCase();

        if (filteredData == null) {
            return;
        }

        filteredData.setPredicate(p -> {
            if (p == null) {
                return false;
            }
            if (q.isEmpty()) {
                return true;
            }
            if ("AULA".equals(filtroAttivo)) {
                return p.getCodiceAula() != null
                        && p.getCodiceAula().toLowerCase().contains(q);
            } else if ("DOCENTE".equals(filtroAttivo)) {
                return p.getEmailDocente() != null
                        && p.getEmailDocente().toLowerCase().contains(q);
            }
            return true;
        });
    }
    
    /**
     * Elimina la prenotazione selezionata dopo conferma e salva l'archivio.
     */

    private void handleEliminaPrenotazione() {
        Prenotazione selezionata = tablePrenotazioni.getSelectionModel().getSelectedItem();
        if (selezionata == null) {
            mostraAvviso("Nessuna selezione", "Seleziona una prenotazione da eliminare.");
            return;
        }

        Alert conferma = new Alert(AlertType.CONFIRMATION);
        conferma.setTitle("Conferma eliminazione");
        conferma.setHeaderText("Eliminare la prenotazione selezionata?");
        conferma.setContentText("Aula: " + selezionata.getCodiceAula()
                + "\nDocente: " + selezionata.getEmailDocente()
                + "\nDal " + selezionata.getDataInizio() + " al " + selezionata.getDataFine()
                + "\nFascia oraria: " + selezionata.getOraInizio() + " - " + selezionata.getOraFine());
        Window owner = getOwnerWindow();
        if (owner != null) {
            conferma.initOwner(owner);
        }

        Optional<ButtonType> res = conferma.showAndWait();
        if (res.isEmpty() || res.get() != ButtonType.OK) {
            return;
        }

        if (archivio.getPrenotazioniArchivio().eliminaPrenotazione(selezionata)) {
            masterData.remove(selezionata);
            mainController.salvaArchivioSistema();

            Alert info = new Alert(AlertType.INFORMATION);
            info.setTitle("Eliminazione completata");
            info.setHeaderText("Prenotazione eliminata");
            info.setContentText("La prenotazione legata all'aula " + selezionata.getCodiceAula()
                    + " e al docente " + selezionata.getEmailDocente() + " è stata rimossa.");
            if (owner != null) {
                info.initOwner(owner);
            }
            info.showAndWait();
        }
    }

    private Window getOwnerWindow() {
        if (tablePrenotazioni != null && tablePrenotazioni.getScene() != null) {
            return tablePrenotazioni.getScene().getWindow();
        }
        return null;
    }
    /**
     * Mostra una finestra di avviso all'utente.
     * @param titolo titolo dell'avviso
     * @param msg messaggio da visualizzare
     */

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