/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

import java.io.Serializable;
import java.util.Objects;

public class Docente implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String DOMINIO_DOCENTI = "@docente.uni.it";

    private String cognome;
    private String nome;
    private final String email;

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

    public boolean isEmailValida() {
        return email != null && email.trim().toLowerCase().endsWith(DOMINIO_DOCENTI);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Docente docente = (Docente) o;
        return Objects.equals(email, docente.email);
    }

    @Override
    public int hashCode() {
        return email != null ? email.hashCode() : 0;
    }
}