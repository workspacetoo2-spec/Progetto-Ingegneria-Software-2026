/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.archivi;
import ProgettoIngSoftware2026.entita.Aula;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @classe ArchivioAule
 * Gestisce la collezione delle aule e le operazioni di ricerca, aggiunta e rimozione.
 */

public class ArchivioAule implements Serializable {

    private static final long serialVersionUID = 1L;
    private final List<Aula> listaAule;

    public ArchivioAule() {
        this.listaAule = new ArrayList<>();
    }
    
    /**
     * Aggiunge un'aula se valida e con codice univoco.
     * @param aula aula da inserire
     * @return {@code true} se aggiunta, {@code false} altrimenti
     */

    public boolean aggiungiAula(Aula aula) {
        if (aula == null || !aula.isCodiceValido()) {
            return false;
        }
        if (esisteCodice(aula.getCodice())) {
            return false;
        }
        listaAule.add(aula);
        return true;
    }
    
    /**
     * Rimuove un'aula dall'archivio.
     * @param aula aula da eliminare
     * @return {@code true} se rimossa, {@code false} altrimenti
     */

    public boolean eliminaAula(Aula aula) {
        if (aula == null) {
            return false;
        }
        return listaAule.remove(aula);
    }
    
    /**
     * Verifica se esiste già un'aula con il codice indicato.
     * @param codice codice identificativo dell'aula
     * @return {@code true} se presente, {@code false} altrimenti
     */

    public boolean esisteCodice(String codice) {
        return getAulaByCodice(codice) != null;
    }
    
    /**
     * Cerca un'aula per codice (senza distinzione tra maiuscole e minuscole).
     * @param codice codice identificativo dell'aula
     * @return aula trovata oppure {@code null}
     */

    public Aula getAulaByCodice(String codice) {
        if (codice == null) {
            return null;
        }
        for (Aula a : listaAule) {
            if (a.getCodice() != null && a.getCodice().equalsIgnoreCase(codice.trim())) {
                return a;
            }
        }
        return null;
    }
    
    /**
     * Restituisce una copia della lista delle aule ordinata per codice.
     * @return lista ordinata di aule
     */

    public List<Aula> getAuleOrdinatePerCodice() {
        List<Aula> ordinata = new ArrayList<>(listaAule);
        ordinata.sort(Comparator.comparing(Aula::getCodice, String.CASE_INSENSITIVE_ORDER));
        return ordinata;
    }
    /**
     * Restituisce la lista delle aule gestite.
     * @return lista delle aule
     */

    public List<Aula> getLista() {
        return listaAule;
    }
}