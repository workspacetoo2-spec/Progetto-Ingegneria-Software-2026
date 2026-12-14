/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com;

import com.archivi.ArchivioAule;
import com.archivi.ArchivioDocenti;
import com.archivi.ArchivioPrenotazioni;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static java.nio.file.StandardCopyOption.ATOMIC_MOVE;
import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

public class Archivio implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String DEFAULT_PATH = "data/archivio_aule.dat";

    private final ArchivioDocenti docentiArchivio;
    private final ArchivioAule auleArchivio;
    private final ArchivioPrenotazioni prenotazioniArchivio;

    public Archivio() {
        this.docentiArchivio = new ArchivioDocenti();
        this.auleArchivio = new ArchivioAule();
        this.prenotazioniArchivio = new ArchivioPrenotazioni();
    }

    public ArchivioDocenti getDocentiArchivio() {
        return docentiArchivio;
    }

    public ArchivioAule getAuleArchivio() {
        return auleArchivio;
    }

    public ArchivioPrenotazioni getPrenotazioniArchivio() {
        return prenotazioniArchivio;
    }

    public static Path defaultPath() {
        return Paths.get(System.getProperty("user.dir"), DEFAULT_PATH);
    }

    public static Archivio caricaDefault() throws IOException, ClassNotFoundException {
        return carica(defaultPath());
    }

    public static Archivio carica(Path path) throws IOException, ClassNotFoundException {
        if (path == null) {
            throw new IllegalArgumentException("Path nullo");
        }
        if (Files.notExists(path)) {
            return new Archivio();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            return (Archivio) in.readObject();
        }
    }

    public void salvaDefault() throws IOException {
        salva(this, defaultPath());
    }

    public static void salva(Archivio archivio, Path path) throws IOException {
        if (archivio == null) {
            throw new IllegalArgumentException("Archivio nullo");
        }
        if (path == null) {
            throw new IllegalArgumentException("Path nullo");
        }
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        Path tmp = Paths.get(path.toString() + ".tmp");
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(tmp))) {
            out.writeObject(archivio);
        }

        try {
            Files.move(tmp, path, REPLACE_EXISTING, ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(tmp, path, REPLACE_EXISTING);
        }
    }
}