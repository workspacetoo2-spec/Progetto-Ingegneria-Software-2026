/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Docente;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;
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
 * Controller JavaFX per la visualizzazione, ricerca e gestione CRUD dei docenti.
 */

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
    /**
     * Inizializza le colonne della tabella, i filtri e l'ordinamento per cognome e nome.
     * @param url posizione dell'FXML
     * @param rb risorse per la localizzazione
     */

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        GDcognomeclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getCognome(), "")));
        GDnomeclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getNome(), "")));
        GDmailclm.setCellValueFactory(cd ->
                new SimpleStringProperty(Objects.toString(cd.getValue().getEmail(), "")));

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
    
    /**
     * Collega il controller principale, carica i docenti dall'archivio e attiva ricerca e pulsanti.
     * @param mainController controller principale dell'applicazione
     */

    public void setMainController(MainControllerViewController mainController) {
        this.mainController = mainController;
        this.archivio = mainController.getArchivio();

        masterData.setAll(archivio.getDocentiArchivio().getLista());
        tableDocenti.sort();

        configuraBarraRicerca();
        configuraBottoni();
    }
    
    /**
     * Filtra la lista dei docenti in base al criterio e al testo di ricerca specificati.
     * @param criterio criterio di filtro ({@code Cognome} o {@code E-mail})
     * @param query testo da cercare
     */

    public void applicaFiltroRicerca(String criterio, String query) {
        if ("Cognome".equalsIgnoreCase(criterio)) {
            filtroAttivo = "COGNOME";
        } else if ("Email".equalsIgnoreCase(criterio) || "E-mail".equalsIgnoreCase(criterio)) {
            filtroAttivo = "EMAIL";
        }

        String q = (query == null) ? "" : query.trim().toLowerCase();

        if (filteredData == null) {
            return;
        }

        filteredData.setPredicate(d -> {
            if (d == null) {
                return false;
            }
            if (q.isEmpty()) {
                return true;
            }
            if ("COGNOME".equals(filtroAttivo)) {
                return d.getCognome() != null && d.getCognome().toLowerCase().contains(q);
            } else if ("EMAIL".equals(filtroAttivo)) {
                return d.getEmail() != null && d.getEmail().toLowerCase().contains(q);
            } else {
                return true;
            }
        });
    }
    
    /**
     * Configura la barra di ricerca e il menu a tendina dei criteri per i docenti.
     */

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
    
    /**
     * Abilita e collega i pulsanti di creazione, modifica ed eliminazione docente.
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

        btnCrea.setOnAction(e -> handleCreaDocente());
        btnModifica.setOnAction(e -> handleModificaDocente());
        btnElimina.setOnAction(e -> handleEliminaDocente());
    }
    
    /**
     * Aggiorna il predicato di filtro sulla tabella in base al testo digitato.
     * @param testo stringa di ricerca
     */

    private void filtraDocenti(String testo) {
        String cerca = (testo == null) ? "" : testo.trim().toLowerCase();

        filteredData.setPredicate(docente -> {
            if (docente == null) {
                return false;
            }
            if (cerca.isEmpty()) {
                return true;
            }
            if ("EMAIL".equals(filtroAttivo)) {
                return docente.getEmail() != null && docente.getEmail().toLowerCase().contains(cerca);
            } else {
                return docente.getCognome() != null && docente.getCognome().toLowerCase().contains(cerca);
            }
        });
    }
    
    /**
     * Mostra i controlli di gestione nella vista principale e inizializza ricerca e pulsanti.
     */

    public void attivaGestione() {
        if (mainController == null) {
            return;
        }
        mainController.mostraControlliGestione();
        configuraBarraRicerca();
        configuraBottoni();
    }
/**
     * Apre la finestra di dialogo per l'inserimento di un nuovo docente.
     */
    private void handleCreaDocente() {
        apriDialogDocente(null);
    }
    /**
     * Apre la finestra di dialogo per modificare il docente selezionato in tabella.
     */

    private void handleModificaDocente() {
        Docente selezionato = tableDocenti.getSelectionModel().getSelectedItem();
        if (selezionato == null) {
            mostraAvviso("Nessuna selezione", "Seleziona un docente da modificare.");
            return;
        }
        apriDialogDocente(selezionato);
    }
    
    /**
     * Carica e mostra la dialog di creazione/modifica docente, salvando su archivio se confermato.
     * @param docente docente da modificare, oppure {@code null} per crearne uno nuovo
     */

    private void apriDialogDocente(Docente docente) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/DocenteEditDialog.fxml"));
            DialogPane pane = loader.load();

            DocenteEditDialogController controller = loader.getController();
            controller.setDocentiEsistenti(archivio.getDocentiArchivio().getLista());
            controller.setDocente(docente);

            // Abilita la X della finestra senza mostrare un pulsante Annulla extra
            if (!pane.getButtonTypes().contains(ButtonType.CANCEL)) {
                pane.getButtonTypes().add(ButtonType.CANCEL);
            }
            javafx.scene.Node cancelBtn = pane.lookupButton(ButtonType.CANCEL);
            if (cancelBtn != null) {
                cancelBtn.setVisible(false);
                cancelBtn.setManaged(false);
            }

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(pane);
            dialog.setTitle(docente == null ? "Nuovo Docente" : "Modifica Docente");
            Window owner = getOwnerWindow();
            if (owner != null) {
                dialog.initOwner(owner);
            }

            dialog.showAndWait();

            if (controller.isSalvato()) {
                if (docente == null) {
                    Docente nuovo = controller.getDocente();
                    archivio.getDocentiArchivio().aggiungiDocente(nuovo);
                    masterData.add(nuovo);
                } else {
                    Docente aggiornato = controller.getDocente();
                    int idx = masterData.indexOf(docente);
                    if (idx >= 0) {
                        if (aggiornato != null) {
                            masterData.set(idx, aggiornato);
                        } else {
                            masterData.set(idx, docente);
                        }
                    }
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
    
    /**
     * Elimina il docente selezionato previa verifica di prenotazioni attive e conferma utente.
     */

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
        Window owner = getOwnerWindow();
        if (owner != null) {
            conferma.initOwner(owner);
        }

        Optional<ButtonType> res = conferma.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            archivio.getDocentiArchivio().eliminaDocente(selezionato);
            masterData.remove(selezionato);
            mainController.salvaArchivioSistema();
        }
    }

    private Window getOwnerWindow() {
        if (tableDocenti != null && tableDocenti.getScene() != null) {
            return tableDocenti.getScene().getWindow();
        }
        return null;
    }
    /**
     * Mostra un avviso grafico all'utente.
     * @param titolo titolo della finestra di avviso
     * @param msg testo del messaggio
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