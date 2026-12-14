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

public class ArchivioAule implements Serializable {

    private static final long serialVersionUID = 1L;
    private final List<Aula> listaAule;

    public ArchivioAule() {
        this.listaAule = new ArrayList<>();
    }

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

    public boolean eliminaAula(Aula aula) {
        if (aula == null) {
            return false;
        }
        return listaAule.remove(aula);
    }

    public boolean esisteCodice(String codice) {
        if (codice == null) {
            return false;
        }
        for (Aula a : listaAule) {
            if (a.getCodice() != null && a.getCodice().equalsIgnoreCase(codice.trim())) {
                return true;
            }
        }
        return false;
    }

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

    public List<Aula> getAuleOrdinatePerCodice() {
        List<Aula> ordinata = new ArrayList<>(listaAule);
        ordinata.sort(Comparator.comparing(Aula::getCodice, String.CASE_INSENSITIVE_ORDER));
        return ordinata;
    }

    public List<Aula> getLista() {
        return listaAule;
    }
}