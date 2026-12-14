/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

public class ArchivioTest {

    @TempDir
    Path tempDir;

    private Archivio archivio;

    @BeforeEach
    void setUp() {
        archivio = new Archivio();
    }

    @Test
    void testCostruttoreEGetterSottoArchivi() {
        assertNotNull(archivio.getDocentiArchivio());
        assertNotNull(archivio.getAuleArchivio());
        assertNotNull(archivio.getPrenotazioniArchivio());
    }

    @Test
    void testDefaultPath() {
        Path expected = java.nio.file.Paths.get(System.getProperty("user.dir"), Archivio.DEFAULT_PATH);
        assertEquals(expected, Archivio.defaultPath());
    }

    @Test
    void testCaricaFileInesistenteRestituisceNuovoArchivio() throws IOException, ClassNotFoundException {
        Path fileNonEsistente = tempDir.resolve("archivio_inesistente.dat");
        Archivio caricato = Archivio.carica(fileNonEsistente);

        assertNotNull(caricato);
        assertNotNull(caricato.getDocentiArchivio());
        assertNotNull(caricato.getAuleArchivio());
        assertNotNull(caricato.getPrenotazioniArchivio());
    }

    @Test
    void testSalvaECarica() throws IOException, ClassNotFoundException {
        Path fileArchivio = tempDir.resolve("sottocartella").resolve("test_archivio.dat");

        Archivio.salva(archivio, fileArchivio);
        assertTrue(Files.exists(fileArchivio), "Il file salvato deve esistere");

        Archivio caricato = Archivio.carica(fileArchivio);
        assertNotNull(caricato);
        assertNotNull(caricato.getDocentiArchivio());
        assertNotNull(caricato.getAuleArchivio());
        assertNotNull(caricato.getPrenotazioniArchivio());
    }

    @Test
    void testParametriNulliLancianoIllegalArgumentException() {
        Path fileArchivio = tempDir.resolve("test_archivio.dat");

        assertThrows(IllegalArgumentException.class, () -> Archivio.carica(null));
        assertThrows(IllegalArgumentException.class, () -> Archivio.salva(null, fileArchivio));
        assertThrows(IllegalArgumentException.class, () -> Archivio.salva(archivio, null));
    }
}