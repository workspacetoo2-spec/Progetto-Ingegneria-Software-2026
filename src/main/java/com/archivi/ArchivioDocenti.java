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

public class ArchivioDocenti implements Serializable {

    private static final long serialVersionUID = 1L;
    private final List<Docente> listaDocenti;

    public ArchivioDocenti() {
        this.listaDocenti = new ArrayList<>();
    }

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

    public boolean eliminaDocente(Docente docente) {
        if (docente == null) {
            return false;
        }
        return listaDocenti.remove(docente);
    }

    public boolean esisteEmail(String email) {
        if (email == null) {
            return false;
        }
        for (Docente d : listaDocenti) {
            if (d.getEmail() != null && d.getEmail().equalsIgnoreCase(email.trim())) {
                return true;
            }
        }
        return false;
    }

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

    public List<Docente> getDocentiOrdinati() {
        List<Docente> ordinata = new ArrayList<>(listaDocenti);
        ordinata.sort(Comparator.comparing(Docente::getCognome, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Docente::getNome, String.CASE_INSENSITIVE_ORDER));
        return ordinata;
    }

    public List<Docente> getLista() {
        return listaDocenti;
    }
}