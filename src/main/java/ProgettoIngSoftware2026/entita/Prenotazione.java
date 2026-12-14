/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.List;
import java.util.ArrayList;

public class Prenotazione implements Serializable {

    private static final long serialVersionUID = 1L;

    private String emailDocente;
    private String codiceAula;
    private String attivita;
    private String descrizione;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private LocalTime oraInizio;
    private LocalTime oraFine;
    private boolean ricorrenzaSettimanale;

    public Prenotazione(String emailDocente, String codiceAula, String attivita, String descrizione,
                        LocalDate dataInizio, LocalDate dataFine, LocalTime oraInizio, LocalTime oraFine,
                        boolean ricorrenzaSettimanale) {
        this.emailDocente = emailDocente;
        this.codiceAula = codiceAula;
        this.attivita = attivita;
        this.descrizione = descrizione;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
        this.ricorrenzaSettimanale = ricorrenzaSettimanale;
    }

    public String getEmailDocente() { return emailDocente; }
    public void setEmailDocente(String emailDocente) { this.emailDocente = emailDocente; }
    public String getCodiceAula() { return codiceAula; }
    public void setCodiceAula(String codiceAula) { this.codiceAula = codiceAula; }
    public String getAttivita() { return attivita; }
    public void setAttivita(String attivita) { this.attivita = attivita; }
    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }
    public LocalDate getDataInizio() { return dataInizio; }
    public void setDataInizio(LocalDate dataInizio) { this.dataInizio = dataInizio; }
    public LocalDate getDataFine() { return dataFine; }
    public void setDataFine(LocalDate dataFine) { this.dataFine = dataFine; }
    public LocalTime getOraInizio() { return oraInizio; }
    public void setOraInizio(LocalTime oraInizio) { this.oraInizio = oraInizio; }
    public LocalTime getOraFine() { return oraFine; }
    public void setOraFine(LocalTime oraFine) { this.oraFine = oraFine; }
    public boolean isRicorrenzaSettimanale() { return ricorrenzaSettimanale; }
    public void setRicorrenzaSettimanale(boolean ricorrenzaSettimanale) { this.ricorrenzaSettimanale = ricorrenzaSettimanale; }

    public List<LocalDate> getDateCoinvolte() {
    List<LocalDate> date = new ArrayList<>();
    if (dataInizio == null) {
        return date;
    }
    LocalDate fineEffettiva = (dataFine != null && !dataFine.isBefore(dataInizio)) ? dataFine : dataInizio;

    if (!ricorrenzaSettimanale) {
        LocalDate corrente = dataInizio;
        while (!corrente.isAfter(fineEffettiva)) {
            date.add(corrente);
            corrente = corrente.plusDays(1);
        }
    } else {
        LocalDate corrente = dataInizio;
        while (!corrente.isAfter(fineEffettiva)) {
            date.add(corrente);
            corrente = corrente.plusWeeks(1);
        }
    }
    return date;
}
    
    public boolean occupaData(LocalDate dataTarget) {
    if (dataInizio == null || dataTarget == null) {
        return false;
    }

    LocalDate fineEffettiva = (dataFine != null && !dataFine.isBefore(dataInizio))
            ? dataFine
            : dataInizio;

    if (dataTarget.isBefore(dataInizio) || dataTarget.isAfter(fineEffettiva)) {
        return false;
    }

    if (!ricorrenzaSettimanale) {
        // Intervallo continuo [dataInizio, fineEffettiva]: include tutti i giorni intermedi
        return true;
    }

    // Ricorrenza settimanale: stesso giorno della settimana da dataInizio fino a fineEffettiva
    return dataTarget.getDayOfWeek() == dataInizio.getDayOfWeek();
}

    public boolean siSovrappone(String aulaTarget, LocalDate dataTarget, LocalTime inizioTarget, LocalTime fineTarget) {
        if (codiceAula == null || aulaTarget == null || oraInizio == null || oraFine == null) return false;
        if (!codiceAula.equalsIgnoreCase(aulaTarget.trim())) return false;
        if (!occupaData(dataTarget)) return false;
        return oraInizio.isBefore(fineTarget) && oraFine.isAfter(inizioTarget);
    }
    public boolean siSovrapponeInDataEOra(LocalDate data, LocalTime oraInizioRichiesta, LocalTime oraFineRichiesta) {
    if (data == null || oraInizioRichiesta == null || oraFineRichiesta == null) {
        return false;
    }

    // 1. Verifica che la data ricada nei giorni coperti dalla prenotazione
    boolean coinvolgeData = false;
    if (!isRicorrenzaSettimanale()) {
        LocalDate fineEffettiva = (getDataFine() != null) ? getDataFine() : getDataInizio();
        coinvolgeData = !data.isBefore(getDataInizio()) && !data.isAfter(fineEffettiva);
    } else {
        LocalDate fineRicorrenza = (getDataFine() != null) ? getDataFine() : getDataInizio();
        if (!data.isBefore(getDataInizio()) && !data.isAfter(fineRicorrenza)) {
            if (data.getDayOfWeek() == getDataInizio().getDayOfWeek()) {
                long giorniTrascorsi = java.time.temporal.ChronoUnit.DAYS.between(getDataInizio(), data);
                coinvolgeData = (giorniTrascorsi % 7 == 0);
            }
        }
    }

    if (!coinvolgeData) {
        return false;
    }

    // 2. Verifica sovrapposizione tra due intervalli orari: [inizio1, fine1) e [inizio2, fine2)
    return getOraInizio().isBefore(oraFineRichiesta) && oraInizioRichiesta.isBefore(getOraFine());
}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Prenotazione that = (Prenotazione) o;
        return Objects.equals(codiceAula, that.codiceAula) &&
               Objects.equals(emailDocente, that.emailDocente) &&
               Objects.equals(dataInizio, that.dataInizio) &&
               Objects.equals(oraInizio, that.oraInizio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceAula, emailDocente, dataInizio, oraInizio);
    }
}

