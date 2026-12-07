/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

/**
 *
 * @brief entita docente con le descrizioni 
 */
public class Docente{
    private final String codiceDocente;
    private String nome;
    private String cognome;

    public Docente(String codiceDocente,String nome,String cognome){
        this.codiceDocente = codiceDocente;
        this.nome = nome;
        this.cognome = cognome;
    }

    public String getCodiceDocente(){ 
        return codiceDocente; 
    }
    public String getNome(){ 
        return nome; 
    }
    public void setNome(String nome){ 
        this.nome = nome; 
    }
    public String getCognome(){
        return cognome; 
    }
    public void setCognome(String cognome){ 
        this.cognome = cognome; 
    }
/**
 *
 * @brief validifacione codice 
 */
    public boolean isCodiceDocenteValido(){
    }
/**
 *
 * @override metodo confronto equals
 */
    @Override
    public boolean equals(Object o) {

    }
/**
 *
 * @override metodo hash 
 */
    @Override
    public int hashCode() {
    }
/**
 *
 * @override metodo toString 
 */
    @Override
    public String toString() {
        return "Docente{" + "codiceDocente='" + codiceDocente + '\'' + ", cognome='" + cognome + '\'' + '}';
    }
}