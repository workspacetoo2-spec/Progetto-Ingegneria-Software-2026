/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

/**
 *
 * @brief entita aula con le descrizioni 
 */
public class Aula{
    private final String codiceAula;
    private String nomeAula;
    private int piano;
    private String edificio;
    private int capienza;

    public Aula(String codiceAula,String nomeAula,int piano,String edificio,int capienza){
        this.codiceAula = codiceAula;
        this.nomeAula = nomeAula;
        this.piano = piano;
        this.edificio = edificio;
        this.capienza = capienza;
    }

    public String getCodiceAula(){
        return codiceAula; 
    }
    public String getNomeAula(){
        return nomeAula; 
    }
    public void setNomeAula(String nomeAula){
        this.nomeAula = nomeAula; 
    }
    public int getPiano(){ 
        return piano; 
    }
    public void setPiano(int piano){ 
        this.piano = piano; 
    }
    public String getEdificio(){ 
        return edificio; 
    }
    public void setEdificio(String edificio){ 
        this.edificio = edificio; 
    }
    public int getCapienza(){ 
        return capienza; 
    }
    public void setCapienza(int capienza){ 
        this.capienza = capienza; 
    }
/**
 *
 * @brief validifacione codice 
 */
    public boolean isCodiceAulaValido(){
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
        return "Aula{"+"codiceAula='" + codiceAula + '\'' + ", nomeAula='" + nomeAula + '\'' + '}';
    }
}