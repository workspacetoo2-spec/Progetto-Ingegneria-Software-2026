/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.archivi;

import ProgettoIngSoftware2026.entita.Prenotazione;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @class ArchivioPrenotazioni
 * Gestisce le prenotazioni e controlla sovrapposizioni orarie e prenotazioni attive.
 */

public class ArchivioPrenotazioni implements Serializable {

    private static final long serialVersionUID = 1L;
    private final List<Prenotazione> listaPrenotazioni;

    public ArchivioPrenotazioni() {
        this.listaPrenotazioni = new ArrayList<>();
    }
    
    /**
     * Inserisce una prenotazione se i dati sono validi e non ci sono sovrapposizioni.
     * @param p prenotazione da aggiungere
     * @return {@code true} se inserita, {@code false} altrimenti
     */

    public boolean aggiungiPrenotazione(Prenotazione p) {
        if (p == null || p.getCodiceAula() == null || p.getEmailDocente() == null
                || p.getDataInizio() == null || p.getOraInizio() == null || p.getOraFine() == null) {
            return false;
        }
        if (!p.getOraInizio().isBefore(p.getOraFine())) {
            return false;
        }
        for (Prenotazione esistente : listaPrenotazioni) {
            for (LocalDate d : p.getDateCoinvolte()) {
                if (esistente.siSovrappone(p.getCodiceAula(), d, p.getOraInizio(), p.getOraFine())) {
                    return false;
                }
            }
        }
        listaPrenotazioni.add(p);
        return true;
    }
    /**
     * Rimuove una prenotazione dall'archivio.
     * @param p prenotazione da eliminare
     * @return {@code true} se rimossa, {@code false} altrimenti
     */

    public boolean eliminaPrenotazione(Prenotazione p) {
        if (p == null) {
            return false;
        }
        return listaPrenotazioni.remove(p);
    }
    
    /**
     * Verifica se l'aula ha prenotazioni non ancora terminate rispetto a oggi.
     * @param codiceAula codice dell'aula
     * @return {@code true} se esistono prenotazioni in corso o future
     */

    public boolean haPrenotazioniInCorsoPerAula(String codiceAula) {
        if (codiceAula == null) {
            return false;
        }
        LocalDate oggi = LocalDate.now();
        for (Prenotazione p : listaPrenotazioni) {
            if (p.getCodiceAula() != null && p.getCodiceAula().equalsIgnoreCase(codiceAula.trim())) {
                LocalDate fine = (p.getDataFine() != null) ? p.getDataFine() : p.getDataInizio();
                if (fine != null && !fine.isBefore(oggi)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Verifica se il docente ha prenotazioni non ancora terminate rispetto a oggi.
     * @param emailDocente email del docente
     * @return {@code true} se esistono prenotazioni in corso o future
     */
    public boolean haPrenotazioniInCorsoPerDocente(String emailDocente) {
        if (emailDocente == null) {
            return false;
        }
        LocalDate oggi = LocalDate.now();
        for (Prenotazione p : listaPrenotazioni) {
            if (p.getEmailDocente() != null && p.getEmailDocente().equalsIgnoreCase(emailDocente.trim())) {
                LocalDate fine = (p.getDataFine() != null) ? p.getDataFine() : p.getDataInizio();
                if (fine != null && !fine.isBefore(oggi)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Restituisce una copia della lista ordinata per data e ora di inizio.
     * @return lista ordinata di prenotazioni
     */

    public List<Prenotazione> getPrenotazioniOrdinatePerDataPoiOra() {
        List<Prenotazione> ordinata = new ArrayList<>(listaPrenotazioni);
        ordinata.sort(Comparator.comparing(Prenotazione::getDataInizio, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(Prenotazione::getOraInizio, Comparator.nullsLast(Comparator.naturalOrder())));
        return ordinata;
    }
    
    /**
     * Restituisce la lista delle prenotazioni gestite.
     * @return lista delle prenotazioni
     */

    public List<Prenotazione> getLista() {
        return listaPrenotazioni;
    }
}