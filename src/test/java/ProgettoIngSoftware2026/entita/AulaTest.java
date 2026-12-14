/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProgettoIngSoftware2026.entita;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AulaTest {

    private Aula aula;

    @BeforeEach
    void setUp() {
        aula = new Aula("A101", "Aula Magna", "Edificio Centrale", "1", 120);
    }

    @Test
    void testStatoIniziale() {
        assertEquals("A101", aula.getCodice());
        assertEquals("Aula Magna", aula.getNome());
        assertEquals("Edificio Centrale", aula.getEdificio());
        assertEquals("1", aula.getPiano());
        assertEquals(120, aula.getCapienza());
    }

    @Test
    void testSetters() {
        aula.setNome("Laboratorio Informatica 1");
        aula.setEdificio("Edificio Nord");
        aula.setPiano("2");
        aula.setCapienza(45);

        assertEquals("Laboratorio Informatica 1", aula.getNome());
        assertEquals("Edificio Nord", aula.getEdificio());
        assertEquals("2", aula.getPiano());
        assertEquals(45, aula.getCapienza());
    }

    @Test
    void testEqualsEHashCode() {
        Aula stessaAulaPerCodice = new Aula("A101", "Altro Nome", "Altro Edificio", "PT", 50);
        Aula altraAula = new Aula("A102", "Aula Magna", "Edificio Centrale", "1", 120);

        assertEquals(aula, stessaAulaPerCodice, "Aule con stesso codice devono essere considerate uguali");
        assertNotEquals(aula, altraAula, "Aule con codice diverso non devono risultare uguali");
        assertEquals(aula.hashCode(), stessaAulaPerCodice.hashCode());
    }
}