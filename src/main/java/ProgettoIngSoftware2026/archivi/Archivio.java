/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.archivi;

/**
 *
 * @brief classe archivio che istanzia gli altri sottoarchivi
 */
public class Archivio {

    private ArchivioDocenti archivioDocenti;
    private ArchivioAule archivioAule;
    private ArchivioPrenotazioni archivioPrenotazioni;

    public Archivio() {
        this.archivioDocenti = new ArchivioDocenti();
        this.archivioAule = new ArchivioAule();
        this.archivioPrenotazioni = new ArchivioPrenotazioni();
    }

    public Archivio(ArchivioDocenti archivioDocenti, ArchivioAule archivioAule, ArchivioPrenotazioni archivioPrenotazioni) {
        this.archivioDocenti = archivioDocenti;
        this.archivioAule = archivioAule;
        this.archivioPrenotazioni = archivioPrenotazioni;
    }

    public ArchivioDocenti getArchivioDocenti(){
        return archivioDocenti;
    }

    public ArchivioAule getArchivioAule(){
        return archivioAule;
    }

    public ArchivioPrenotazioni getArchivioPrenotazioni(){
        return archivioPrenotazioni;
    }
/**
 *
 * @brief metodo  per caricare i dati
 */
    public void caricaDefault() {
    }
/**
 *
 * @brief metodo per salvare i dati
 */
    public void salvaDefault() {
    }
}