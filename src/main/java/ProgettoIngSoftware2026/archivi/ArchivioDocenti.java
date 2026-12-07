/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.archivi;

/**
 *
 * @brief classe archiviodocenti
 */
public class ArchivioDocenti {
    private List<Docente> listaDocenti;

    public ArchivioDocenti() {
        this.listaDocenti = new ArrayList<>();
    }
/**
 *
 * @brief metodo aggiungi docente in archivio
 */
    public void aggiungiDocente(Docente d) {
    }
/**
 *
 * @brief metodo elimina docente da archivio
 */
    public boolean eliminaDocente(String codiceDocente) {
    }

    public Docente getDocenteByCodice(String codiceDocente) {
    }

    public boolean esisteDocente(String codiceDocente) {
    }
/**
 *
 * @brief metodo ricerca docente per filtro
 */
    public List<Docente> cercaDocente(String filtro, String keyword){
    }
/**
 *
 * @brief metodo per get lista docenti
 */
    public List<Docente> getListaDocenti(){
        return listaDocenti;
    }
}