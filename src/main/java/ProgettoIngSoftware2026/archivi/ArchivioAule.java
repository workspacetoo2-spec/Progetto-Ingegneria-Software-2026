/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.archivi;

/**
 *
 * @brief classe archivioaule
 */
public class ArchivioAule {
    private List<Aula> listaAule;

    public ArchivioAule() {
        this.listaAule = new ArrayList<>();
    }
/**
 *
 * @brief metodo crea aula in archivio
 */
    public void aggiungiAula(Aula a){
    }
/**
 *
 * @brief metodo elimina aula da archivio
 */
    public boolean eliminaAula(String codiceAula){
    }

    public Aula getAulaByCodice(String codiceAula){
    }
/**
 *
 * @brief metodo check se aula esiste tramite codice
 */
    public boolean esisteAula(String codiceAula){
    }
/**
 *
 * @brief metodo per get lista aule disponibili
 */
    public List<Aula> getAuleDisponibili(LocalDate data, LocalTime oraInizio, LocalTime oraFine) {
    }
/**
 *
 * @brief metodo per get lista aule
 */
    public List<Aula> getListaAule() {
        return listaAule;
    }
}
