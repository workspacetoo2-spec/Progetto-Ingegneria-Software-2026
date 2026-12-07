/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

/**
 *
 * @brief entita prenotazione con le descrizioni 
 */
public class Prenotazione {
    private final String codiceDocente;
    private final String codiceAula;
    private String attivita;
    private LocalDate dataInizio;
    private int settimaneRipetizione;
    private LocalTime oraInizio;
    private LocalTime oraFine;

    public Prenotazione(String codiceDocente, String codiceAula, String attivita,LocalDate dataInizio, int settimaneRipetizione,LocalTime oraInizio, LocalTime oraFine) {
        this.codiceDocente = codiceDocente;
        this.codiceAula = codiceAula;
        this.attivita = attivita;
        this.dataInizio = dataInizio;
        this.settimaneRipetizione = settimaneRipetizione;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
    }

    public String getCodiceDocente(){
        return codiceDocente; 
    }
    public String getCodiceAula(){ 
        return codiceAula; 
    }
    public String getAttivita(){ 
        return attivita; 
    }
    public void setAttivita(String attivita){ 
        this.attivita = attivita; 
    }
    public LocalDate getDataInizio(){ 
        return dataInizio; 
    }
    public void setDataInizio(LocalDate dataInizio){ 
        this.dataInizio = dataInizio; 
    }
    public int getSettimaneRipetizione(){ 
        return settimaneRipetizione; 
    }
    public void setSettimaneRipetizione(int settimaneRipetizione){ 
        this.settimaneRipetizione = settimaneRipetizione; 
    }
    public LocalTime getOraInizio(){ 
        return oraInizio; 
    }
    public void setOraInizio(LocalTime oraInizio) { 
        this.oraInizio = oraInizio; 
    }
    public LocalTime getOraFine(){
        return oraFine; 
    }
    public void setOraFine(LocalTime oraFine){ 
        this.oraFine = oraFine; 
    }

    public List<LocalDate> getDateRipetute(){
        return new ArrayList<>();
    }
/**
 *
 * @override metodo confronto equals
 */
    @Override
    public boolean equals(Object o) {
}
/**
 *
 * @override metodo hash 
 */
    @Override
    public int hashCode() {
}
/**
 *
 * @override metodo toString 
 */ 
@Override
    public String toString() {
        return "Prenotazione{" + "codiceDocente='" + codiceDocente + '\'' + ", codiceAula='" + codiceAula + '\'' + '}';
    }
}

