/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.archivi;

/**
 *
 * @brief classe archivioprenotazioni
 */
public class ArchivioPrenotazioni {
    private List<Prenotazione> listaPrenotazioni;

    public ArchivioPrenotazioni() {
        this.listaPrenotazioni = new ArrayList<>();
    }
/**
 *
 * @brief metodo aggiungi prenotazione
 */
    public void aggiungiPrenotazione(Prenotazione p){
    }
/**
 *
 * @brief metodo elimina prenotazione
 */
    public boolean eliminaPrenotazione(Prenotazione p){
    }
/**
 *
 * @brief metodo verifica disponib
 */
    public boolean verificaDisponibilita(Prenotazione p){
    }
/**
 *
 * @brief metodo cerca prenotazione per filtro
 */
    public List<Prenotazione> cercaPrenotazioni(String filtro, String keyword){
    }

    public List<Prenotazione> getListaPrenotazioni(){
        return listaPrenotazioni;
    }
}
