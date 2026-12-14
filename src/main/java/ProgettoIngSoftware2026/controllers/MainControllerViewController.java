/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Aula;
import ProgettoIngSoftware2026.entita.Prenotazione;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.MenuButton;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Window;

/**
 * @class MainControllerViewController
 * Controller principale dell'applicazione: gestisce la ricerca delle aule libere,
 * la navigazione tra le sezioni e il coordinamento con l'archivio.
 */

public class MainControllerViewController implements Initializable {

    @FXML private BorderPane mainBorderPane;

    @FXML private Button HMgestioneDOCbutton;
    @FXML private Button HMgestioneAULAbutton;
    @FXML private Button HMgestionePRENbutton;

    @FXML private TextField HMsearchbar;
    @FXML private MenuButton HMsearchtendina;

    @FXML private VBox centerVBox;

    @FXML private TableView<Prenotazione> tableAuleLibere;
    @FXML private TableColumn<Prenotazione, LocalDate> HMdatebegclm;
    @FXML private TableColumn<Prenotazione, LocalDate> HMdatefinclm;
    @FXML private TableColumn<Prenotazione, LocalTime> HMhourbegclm;
    @FXML private TableColumn<Prenotazione, LocalTime> HMhourfinclm;
    @FXML private TableColumn<Prenotazione, String> HMaulaclm;

    @FXML private RadioButton HMradioricorr;
    @FXML private Button HMcercalibbutton;
    @FXML private DatePicker HMdatapickinizio;
    @FXML private DatePicker HMdatapickfine;
    @FXML private Spinner<Integer> HMhourpickinizio;
    @FXML private Spinner<Integer> HMhourpickfine;

    @FXML private Button HMbuttoncrea;
    @FXML private Button HMbuttonmodifica;
    @FXML private Button HMbuttonelimina;

    private Archivio archivio;
    private Path savePath;
    private Node vistaRicercaCenter;
    private String vistaCorrente = "RICERCA";

    private GestioneAuleController gestioneAuleController;
    private GestioneDocentiController gestioneDocentiController;
    private GestionePrenotazioniController gestionePrenotazioniController;

    private ObservableList<Prenotazione> righeRisultati;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        HMhourpickinizio.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 9));
        HMhourpickfine.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 11));
        HMdatapickinizio.setValue(LocalDate.now());
        HMdatapickfine.setValue(LocalDate.now());
        HMdatapickfine.setDisable(true);

        HMdatebegclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getDataInizio()));
        HMdatefinclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getDataFine()));
        HMhourbegclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getOraInizio()));
        HMhourfinclm.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getOraFine()));
        HMaulaclm.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getCodiceAula()));

        righeRisultati = FXCollections.observableArrayList();
        tableAuleLibere.setItems(righeRisultati);
        tableAuleLibere.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        vistaRicercaCenter = mainBorderPane.getCenter();

        if (HMcercalibbutton != null) {
            HMcercalibbutton.setOnAction(this::handleCercaAuleLibere);
        }

        HMradioricorr.setOnAction(e -> {
            boolean ricorrente = HMradioricorr.isSelected();
            HMdatapickfine.setDisable(!ricorrente);
            if (!ricorrente && HMdatapickinizio.getValue() != null) {
                HMdatapickfine.setValue(HMdatapickinizio.getValue());
            } else if (ricorrente && HMdatapickinizio.getValue() != null) {
                LocalDate minFine = HMdatapickinizio.getValue().plusDays(7);
                if (HMdatapickfine.getValue() == null || HMdatapickfine.getValue().isBefore(minFine)) {
                    HMdatapickfine.setValue(minFine);
                }
            }
        });

        HMdatapickinizio.setOnAction(e -> {
            if (!HMradioricorr.isSelected() && HMdatapickinizio.getValue() != null) {
                HMdatapickfine.setValue(HMdatapickinizio.getValue());
            }
        });

        // All'avvio: Crea, Modifica, Elimina e ricerca sono disabilitati e nascosti
        nascondiEDisabilitaPulsantiGestione();
    }

    public void setArchivio(Archivio archivio) {
        this.archivio = archivio;
    }

    public Archivio getArchivio() {
        return archivio;
    }

    public void setSavePath(Path savePath) {
        this.savePath = savePath;
    }

    public Path getSavePath() {
        return savePath;
    }

    public TextField getHMsearchbar() {
        return HMsearchbar;
    }

    public MenuButton getHMsearchtendina() {
        return HMsearchtendina;
    }

    public Button getHMbuttoncrea() {
        return HMbuttoncrea;
    }

    public Button getHMbuttonmodifica() {
        return HMbuttonmodifica;
    }

    public Button getHMbuttonelimina() {
        return HMbuttonelimina;
    }
    
    /**
     * Salva l'archivio su disco tramite il percorso predefinito.
     */

    public void salvaArchivioSistema() {
        if (archivio == null) {
            return;
        }
        try {
            archivio.salvaDefault();
        } catch (IOException e) {
            mostraErrore("Errore salvataggio", "Salvataggio archivio fallito: " + e.getMessage());
        }
    }

    /**
     * Mostra e abilita pulsanti e barra di ricerca per le viste di gestione.
     */
    public void mostraControlliGestione() {
        HMbuttoncrea.setVisible(true);
        HMbuttoncrea.setManaged(true);
        HMbuttoncrea.setDisable(false);

        HMbuttonmodifica.setVisible(true);
        HMbuttonmodifica.setManaged(true);
        HMbuttonmodifica.setDisable(false);

        HMbuttonelimina.setVisible(true);
        HMbuttonelimina.setManaged(true);
        HMbuttonelimina.setDisable(false);

        HMsearchbar.setDisable(false);
        HMsearchtendina.setDisable(false);
    }
    /**
     * Disabilita pulsanti per CRUD.
     */

    private void nascondiEDisabilitaPulsantiGestione() {
        vistaCorrente = "RICERCA";

        HMbuttoncrea.setDisable(true);
        HMbuttoncrea.setVisible(false);
        HMbuttoncrea.setManaged(false);
        HMbuttoncrea.setOnAction(null);

        HMbuttonmodifica.setDisable(true);
        HMbuttonmodifica.setVisible(false);
        HMbuttonmodifica.setManaged(false);
        HMbuttonmodifica.setOnAction(null);

        HMbuttonelimina.setDisable(true);
        HMbuttonelimina.setVisible(false);
        HMbuttonelimina.setManaged(false);
        HMbuttonelimina.setOnAction(null);

        HMsearchbar.clear();
        HMsearchbar.setOnKeyReleased(null);
        HMsearchbar.setDisable(true);

        HMsearchtendina.getItems().clear();
        HMsearchtendina.setText("Cerca per");
        HMsearchtendina.setDisable(true);
    }

    @FXML
    private void handleCercaAuleLibere(ActionEvent event) {
        if (archivio == null) {
            mostraErrore("Archivio non caricato", "Archivio non disponibile.");
            return;
        }

        mainBorderPane.setCenter(vistaRicercaCenter);
        nascondiEDisabilitaPulsantiGestione();

        LocalDate beg = HMdatapickinizio.getValue();
        boolean ricorrente = HMradioricorr != null && HMradioricorr.isSelected();
        LocalDate fin = ricorrente ? HMdatapickfine.getValue() : beg;

        if (beg == null || fin == null) {
            mostraErrore("Date mancanti", "Seleziona data inizio e data fine.");
            return;
        }
        if (fin.isBefore(beg)) {
            mostraErrore("Intervallo non valido", "La data fine non può essere precedente alla data inizio.");
            return;
        }
        if (!ricorrente && !fin.equals(beg)) {
            mostraErrore("Date non coerenti", "Senza ricorrenza settimanale, la data fine deve coincidere con la data inizio.");
            return;
        }
        if (ricorrente && fin.isBefore(beg.plusDays(7))) {
            mostraErrore("Intervallo troppo breve", "Con ricorrenza settimanale, la data fine deve essere almeno 7 giorni dopo la data inizio.");
            return;
        }

        Integer hBegVal = HMhourpickinizio.getValue();
        Integer hFinVal = HMhourpickfine.getValue();
        if (hBegVal == null || hFinVal == null) {
            mostraErrore("Orario mancante", "Seleziona ora di inizio e ora di fine.");
            return;
        }

        int hBeg = hBegVal;
        int hFin = hFinVal;
        if (hBeg >= hFin) {
            mostraErrore("Orario non valido", "L'ora di inizio deve essere precedente all'ora di fine.");
            return;
        }

        LocalTime oraBeg = LocalTime.of(hBeg, 0);
        LocalTime oraFin = LocalTime.of(hFin, 0);

        List<LocalDate> dateDaControllare = new ArrayList<>();
        if (!ricorrente) {
            dateDaControllare.add(beg);
        } else {
            for (LocalDate d = beg; !d.isAfter(fin); d = d.plusWeeks(1)) {
                dateDaControllare.add(d);
            }
        }

        List<Prenotazione> libereTrovate = new ArrayList<>();
        for (LocalDate d : dateDaControllare) {
            for (Aula aula : archivio.getAuleArchivio().getLista()) {
                if (aula.getCodice() == null) {
                    continue;
                }
                boolean occupata = false;
                for (Prenotazione p : archivio.getPrenotazioniArchivio().getLista()) {
                    if (aula.getCodice().equalsIgnoreCase(p.getCodiceAula())
                            && p.siSovrapponeInDataEOra(d, oraBeg, oraFin)) {
                        occupata = true;
                        break;
                    }
                }
                if (!occupata) {
                    libereTrovate.add(new Prenotazione(
                            "", aula.getCodice(), "", "", d, d, oraBeg, oraFin, false
                    ));
                }
            }
        }

        libereTrovate.sort(
                Comparator.comparing(Prenotazione::getDataInizio)
                          .thenComparing(Prenotazione::getOraInizio)
                          .thenComparing(Prenotazione::getCodiceAula, String.CASE_INSENSITIVE_ORDER)
        );

        righeRisultati.setAll(libereTrovate);
    }

    @FXML
    private void handleApriGestioneAule(ActionEvent event) {
        caricaVista("/views/GestioneAule.fxml", "AULE");
        if (gestioneAuleController != null) {
            gestioneAuleController.attivaGestione();
        }
    }

    @FXML
    private void handleApriGestioneDocenti(ActionEvent event) {
        caricaVista("/views/GestioneDocenti.fxml", "DOCENTI");
        if (gestioneDocentiController != null) {
            gestioneDocentiController.attivaGestione();
        }
    }

    @FXML
    private void handleApriGestionePrenotazioni(ActionEvent event) {
        caricaVista("/views/GestionePrenotazioni.fxml", "PRENOTAZIONI");
        if (gestionePrenotazioniController != null) {
            gestionePrenotazioniController.attivaGestione();
        }
    }
    
    /**
     * carica fxml delle gestionifxml
     */

    private void caricaVista(String fxmlPath, String tipo) {
        try {
            URL url = getClass().getResource(fxmlPath);
            if (url == null) {
                mostraErrore("File non trovato", "Impossibile trovare " + fxmlPath);
                return;
            }
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();
            mainBorderPane.setCenter(root);
            vistaCorrente = tipo;

            Object ctrl = loader.getController();
            if (ctrl instanceof GestioneAuleController) {
                gestioneAuleController = (GestioneAuleController) ctrl;
                gestioneAuleController.setMainController(this);
            } else if (ctrl instanceof GestioneDocentiController) {
                gestioneDocentiController = (GestioneDocentiController) ctrl;
                gestioneDocentiController.setMainController(this);
            } else if (ctrl instanceof GestionePrenotazioniController) {
                gestionePrenotazioniController = (GestionePrenotazioniController) ctrl;
                gestionePrenotazioniController.setMainController(this);
            }
        } catch (IOException e) {
            e.printStackTrace();
            mostraErrore("Errore caricamento", "Impossibile aprire la vista.");
        }
    }

    private Window getOwnerWindow() {
        if (mainBorderPane != null && mainBorderPane.getScene() != null) {
            return mainBorderPane.getScene().getWindow();
        }
        return null;
    }
    /**
     *  gestisce errore display
     */

    private void mostraErrore(String titolo, String messaggio) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        Window owner = getOwnerWindow();
        if (owner != null) {
            alert.initOwner(owner);
        }
        alert.showAndWait();
    }
}