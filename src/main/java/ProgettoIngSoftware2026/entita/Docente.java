/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

import java.io.Serializable;
import java.util.Objects;
/**
 * @class Docente
 * Rappresenta un docente identificato univocamente dall'indirizzo email istituzionale.
 */
public class Docente implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String DOMINIO_DOCENTI = "@docente.uni.it";

    private String cognome;
    private String nome;
    private final String email;
    /**
     * Crea un nuovo docente.
     * @param cognome cognome del docente
     * @param nome nome del docente
     * @param email indirizzo email istituzionale
     */

    public Docente(String cognome, String nome, String email) {
        this.cognome = cognome;
        this.nome = nome;
        this.email = email;
    }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    
    /**
     * Verifica che l'email termini con il dominio docenti previsto.
     * @return {@code true} se l'email è valida, {@code false} altrimenti
     */

    public boolean isEmailValida() {
        return email != null && email.trim().toLowerCase().endsWith(DOMINIO_DOCENTI);
    }
    
    /**
     * Confronta due docenti in base all'email.
     * @param o oggetto da confrontare
     * @return {@code true} se hanno la stessa email
     */

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Docente docente = (Docente) o;
        return Objects.equals(email, docente.email);
    }
    /**
     * Restituisce l'hash calcolato sull'email del docente.
     * @return codice hash
     */

    @Override
    public int hashCode() {
        return email != null ? email.hashCode() : 0;
    }
}