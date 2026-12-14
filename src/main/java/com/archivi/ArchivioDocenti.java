/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.archivi;

import ProgettoIngSoftware2026.entita.Docente;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @class ArchivioDocenti
 * Gestisce la collezione dei docenti e le relative operazioni di accesso e ordinamento.
 */

public class ArchivioDocenti implements Serializable {

    private static final long serialVersionUID = 1L;
    private final List<Docente> listaDocenti;

    public ArchivioDocenti() {
        this.listaDocenti = new ArrayList<>();
    }
    
    /**
     * Aggiunge un docente se valido e con email non duplicata.
     * @param docente docente da inserire
     * @return {@code true} se aggiunto, {@code false} altrimenti
     */

    public boolean aggiungiDocente(Docente docente) {
        if (docente == null || !docente.isEmailValida()) {
            return false;
        }
        if (esisteEmail(docente.getEmail())) {
            return false;
        }
        listaDocenti.add(docente);
        return true;
    }
    
    /**
     * Rimuove un docente dall'archivio.
     * @param docente docente da eliminare
     * @return {@code true} se rimosso, {@code false} altrimenti
     */

    public boolean eliminaDocente(Docente docente) {
        if (docente == null) {
            return false;
        }
        return listaDocenti.remove(docente);
    }
    /**
     * Verifica se esiste già un docente con l'email indicata.
     * @param email email del docente
     * @return {@code true} se presente, {@code false} altrimenti
     */

    public boolean esisteEmail(String email) {
        return getDocenteByEmail(email) != null;
    }
    
    /**
     * Cerca un docente per email (case-insensitive).
     * @param email email del docente
     * @return docente trovato oppure {@code null}
     */
    public Docente getDocenteByEmail(String email) {
        if (email == null) {
            return null;
        }
        for (Docente d : listaDocenti) {
            if (d.getEmail() != null && d.getEmail().equalsIgnoreCase(email.trim())) {
                return d;
            }
        }
        return null;
    }
    
    /**
     * Restituisce una copia della lista ordinata per cognome e poi per nome.
     * @return lista ordinata di docenti
     */

    public List<Docente> getDocentiOrdinati() {
        List<Docente> ordinata = new ArrayList<>(listaDocenti);
        ordinata.sort(Comparator.comparing(Docente::getCognome, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Docente::getNome, String.CASE_INSENSITIVE_ORDER));
        return ordinata;
    }
    
    /**
     * Restituisce la lista dei docenti gestiti.
     * @return lista dei docenti
     */

    public List<Docente> getLista() {
        return listaDocenti;
    }
}