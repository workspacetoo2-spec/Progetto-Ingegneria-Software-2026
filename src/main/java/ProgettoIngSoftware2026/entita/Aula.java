/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

import java.io.Serializable;
import java.util.Objects;

public class Aula implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String codice;
    private String nome;
    private String edificio;
    private String piano;
    private int capienza;

    public Aula(String codice, String nome, String edificio, String piano, int capienza) {
        this.codice = codice;
        this.nome = nome;
        this.edificio = edificio;
        this.piano = piano;
        this.capienza = capienza;
    }

    public String getCodice() { return codice; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEdificio() { return edificio; }
    public void setEdificio(String edificio) { this.edificio = edificio; }
    public String getPiano() { return piano; }
    public void setPiano(String piano) { this.piano = piano; }
    public int getCapienza() { return capienza; }
    public void setCapienza(int capienza) { this.capienza = capienza; }

    public boolean isCodiceValido() {
        return codice != null && !codice.trim().isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aula aula = (Aula) o;
        return Objects.equals(codice, aula.codice);
    }

    @Override
    public int hashCode() {
        return codice != null ? codice.hashCode() : 0;
    }
}