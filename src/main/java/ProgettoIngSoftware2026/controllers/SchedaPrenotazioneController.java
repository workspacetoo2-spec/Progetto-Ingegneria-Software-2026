/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.controllers;

import com.Archivio;
import ProgettoIngSoftware2026.entita.Aula;
import ProgettoIngSoftware2026.entita.Docente;
import ProgettoIngSoftware2026.entita.Prenotazione;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;

/**
 * @class SchedaPrenotazioneController
 * Controller JavaFX della scheda di creazione e modifica di una prenotazione.
 */

public class SchedaPrenotazioneController implements Initializable {

    @FXML private TextField SPmailfld;
    @FXML private TextField SPcodicefld;
    @FXML private TextField SPattivitafld;
    @FXML private TextField SPpianofld;
    @FXML private DatePicker SPdatapickbeg;
    @FXML private Spinner<Integer> SPhourpickbeg;
    @FXML private DatePicker SPdatapickfin;
    @FXML private Spinner<Integer> SPhourpickfin;
    @FXML private RadioButton SPradioricorr;

    private Archivio archivio;
    private Prenotazione prenotazione;
    private boolean salvato = false;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        SPhourpickbeg.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 9));
        SPhourpickfin.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 11));

        SPdatapickbeg.setValue(LocalDate.now());
        SPdatapickfin.setValue(LocalDate.now());
        SPdatapickfin.setDisable(true);

        SPradioricorr.setOnAction(e -> {
            boolean ricorrente = SPradioricorr.isSelected();
            SPdatapickfin.setDisable(!ricorrente);
            if (!ricorrente && SPdatapickbeg.getValue() != null) {
                SPdatapickfin.setValue(SPdatapickbeg.getValue());
            } else if (ricorrente && SPdatapickbeg.getValue() != null) {
                LocalDate minFine = SPdatapickbeg.getValue().plusDays(7);
                if (SPdatapickfin.getValue() == null || SPdatapickfin.getValue().isBefore(minFine)) {
                    SPdatapickfin.setValue(minFine);
                }
            }
        });

        SPdatapickbeg.setOnAction(e -> {
            if (!SPradioricorr.isSelected() && SPdatapickbeg.getValue() != null) {
                SPdatapickfin.setValue(SPdatapickbeg.getValue());
            }
        });
    }
    
    /**
     * Imposta l'archivio per verificare docenti, aule e sovrapposizioni orarie.
     * @param archivio archivio centrale dei dati
     */

    public void setArchivio(Archivio archivio) {
        this.archivio = archivio;
    }
    
    /**
     * Prepopola i campi per modificare una prenotazione esistente o li inizializza per una nuova.
     * @param p prenotazione da modificare, oppure {@code null} per crearne una nuova
     */

    public void setPrenotazione(Prenotazione p) {
        this.prenotazione = p;
        this.salvato = false;
        if (p == null) {
            SPmailfld.setText("");
            SPcodicefld.setText("");
            SPattivitafld.setText("");
            SPpianofld.setText("");
            SPdatapickbeg.setValue(LocalDate.now());
            SPdatapickfin.setValue(LocalDate.now());
            SPradioricorr.setSelected(false);
            SPdatapickfin.setDisable(true);
            SPhourpickbeg.getValueFactory().setValue(9);
            SPhourpickfin.getValueFactory().setValue(11);
        } else {
            SPmailfld.setText(p.getEmailDocente());
            SPcodicefld.setText(p.getCodiceAula());
            SPattivitafld.setText(p.getAttivita());
            SPpianofld.setText(p.getDescrizione());
            SPdatapickbeg.setValue(p.getDataInizio());
            SPdatapickfin.setValue(p.getDataFine() != null ? p.getDataFine() : p.getDataInizio());
            SPradioricorr.setSelected(p.isRicorrenzaSettimanale());
            SPdatapickfin.setDisable(!p.isRicorrenzaSettimanale());
            if (p.getOraInizio() != null) SPhourpickbeg.getValueFactory().setValue(p.getOraInizio().getHour());
            if (p.getOraFine() != null) SPhourpickfin.getValueFactory().setValue(p.getOraFine().getHour());
        }
    }
    
    /**
     * Gestisce la chiusura tramite X segnando l'operazione come non salvata.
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

    public Prenotazione getPrenotazione() {
        return prenotazione;
    }
    /**
     * Indica se la prenotazione è stata confermata e validata.
     * @return {@code true} se salvata, {@code false} altrimenti
     */

    public boolean isSalvato() {
        return salvato;
    }

    @FXML
    private void handleSalva(ActionEvent event) {
        if (salvaSeValido()) {
            salvato = true;
            SPmailfld.getScene().getWindow().hide();
        }
    }
    
    /**
     * Valida campi, disponibilità e ricorrenza, quindi crea o aggiorna la prenotazione.
     * @return {@code true} se la prenotazione è valida, {@code false} altrimenti
     */

    public boolean salvaSeValido() {
        String email = SPmailfld.getText() != null ? SPmailfld.getText().trim() : "";
        String codice = SPcodicefld.getText() != null ? SPcodicefld.getText().trim() : "";
        String attivita = SPattivitafld.getText() != null ? SPattivitafld.getText().trim() : "";
        String descrizione = SPpianofld.getText() != null ? SPpianofld.getText().trim() : "";
        LocalDate dataBeg = SPdatapickbeg.getValue();
        boolean ricorrente = SPradioricorr.isSelected();
        LocalDate dataFin = ricorrente ? SPdatapickfin.getValue() : dataBeg;

        if (archivio == null) {
            mostraErrore("Archivio non inizializzato.");
            return false;
        }
        if (email.isEmpty() || codice.isEmpty() || attivita.isEmpty() || dataBeg == null || dataFin == null) {
            mostraErrore("Compila E-mail, Codice aula, Attività e Data.");
            return false;
        }

        Docente docenteTrovato = null;
        for (Docente d : archivio.getDocentiArchivio().getLista()) {
            if (d.getEmail() != null && d.getEmail().equalsIgnoreCase(email)) {
                docenteTrovato = d;
                break;
            }
        }
        if (docenteTrovato == null || !docenteTrovato.isEmailValida()) {
            mostraErrore("Docente non trovato o e-mail non valida (" + Docente.DOMINIO_DOCENTI + ").");
            return false;
        }

        Aula aulaTrovata = null;
        for (Aula a : archivio.getAuleArchivio().getLista()) {
            if (a.getCodice() != null && a.getCodice().equalsIgnoreCase(codice)) {
                aulaTrovata = a;
                break;
            }
        }
        if (aulaTrovata == null || !aulaTrovata.isCodiceValido()) {
            mostraErrore("Codice aula non trovato in archivio.");
            return false;
        }

        if (dataFin.isBefore(dataBeg)) {
            mostraErrore("La data fine non può essere precedente alla data inizio.");
            return false;
        }
        if (ricorrente && dataFin.isBefore(dataBeg.plusDays(7))) {
            mostraErrore("Con ricorrenza settimanale, la data fine deve essere almeno 7 giorni dopo la data inizio.");
            return false;
        }
        if (!ricorrente && !dataFin.equals(dataBeg)) {
            mostraErrore("Senza ricorrenza settimanale, la data fine deve essere uguale alla data inizio.");
            return false;
        }

        int hBeg = SPhourpickbeg.getValue();
        int hFin = SPhourpickfin.getValue();
        if (hBeg >= hFin) {
            mostraErrore("L'ora di inizio deve essere precedente all'ora di fine.");
            return false;
        }
        LocalTime oraBeg = LocalTime.of(hBeg, 0);
        LocalTime oraFin = LocalTime.of(hFin, 0);

        List<LocalDate> dateDaControllare = new ArrayList<>();
        if (!ricorrente) {
            dateDaControllare.add(dataBeg);
        } else {
            for (LocalDate d = dataBeg; !d.isAfter(dataFin); d = d.plusWeeks(1)) {
                dateDaControllare.add(d);
            }
        }

        for (LocalDate d : dateDaControllare) {
            if (isAulaOccupata(aulaTrovata.getCodice(), d, oraBeg, oraFin)) {
                mostraErrore("L'aula è già occupata in data " + d + " nella fascia oraria indicata.");
                return false;
            }
            if (isDocenteOccupato(docenteTrovato.getEmail(), d, oraBeg, oraFin)) {
                mostraErrore("Il docente ha già una prenotazione in data " + d + " nella fascia oraria indicata.");
                return false;
            }
        }

        if (prenotazione == null) {
            prenotazione = new Prenotazione(
                    docenteTrovato.getEmail(), aulaTrovata.getCodice(), attivita, descrizione,
                    dataBeg, dataFin, oraBeg, oraFin, ricorrente
            );
        } else {
            prenotazione.setEmailDocente(docenteTrovato.getEmail());
            prenotazione.setCodiceAula(aulaTrovata.getCodice());
            prenotazione.setAttivita(attivita);
            prenotazione.setDescrizione(descrizione);
            prenotazione.setDataInizio(dataBeg);
            prenotazione.setDataFine(dataFin);
            prenotazione.setOraInizio(oraBeg);
            prenotazione.setOraFine(oraFin);
            prenotazione.setRicorrenzaSettimanale(ricorrente);
        }
        return true;
    }

    private boolean isAulaOccupata(String codiceAula, LocalDate data, LocalTime oraBeg, LocalTime oraFin) {
        for (Prenotazione p : archivio.getPrenotazioniArchivio().getLista()) {
            if (p == prenotazione) continue;
            if (codiceAula.equalsIgnoreCase(p.getCodiceAula())
                && p.siSovrappone(codiceAula, data, oraBeg, oraFin)) {
                return true;
            }
        }
        return false;
    }

    private boolean isDocenteOccupato(String emailDocente, LocalDate data, LocalTime oraBeg, LocalTime oraFin) {
        for (Prenotazione p : archivio.getPrenotazioniArchivio().getLista()) {
            if (p == prenotazione) continue;
            if (p.getEmailDocente() != null
                    && p.getEmailDocente().equalsIgnoreCase(emailDocente)
                    && p.siSovrappone(p.getCodiceAula(), data, oraBeg, oraFin)) {
                return true;
            }
        }
        return false;
    }

    private void mostraErrore(String msg) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Errore prenotazione");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}