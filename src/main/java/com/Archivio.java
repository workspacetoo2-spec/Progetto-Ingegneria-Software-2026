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

/**
 * @class Archivio
 * Contenitore centrale degli archivi di dominio con caricamento e salvataggio serializzato.
 */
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
    
    /**
     * Restituisce il percorso predefinito del file di persistenza.
     * @return percorso del file archivio
     */

    public static Path defaultPath() {
        return Paths.get(System.getProperty("user.dir"), DEFAULT_PATH);
    }
    
    /**
     * Carica l'archivio dal percorso predefinito.
     * @return archivio caricato o nuovo se il file non esiste
     * @throws IOException, ClassNotFoundException
     */

    public static Archivio caricaDefault() throws IOException, ClassNotFoundException {
        return carica(defaultPath());
    }
    
    /**
     * Carica l'archivio dal percorso specificato.
     * @param path percorso del file da leggere
     * @throws IOException, ClassNotFoundException
     * @return archivio caricato o nuovo se il file non esiste
     */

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
    
    /**
     * Salva l'archivio corrente nel percorso predefinito.
     * @throws IOException
     */

    public void salvaDefault() throws IOException {
        salva(this, defaultPath());
    }
    
    /**
     * Salva l'archivio su file in modo atomico tramite file temporaneo.
     * @param archivio archivio da serializzare
     * @param path percorso di destinazione
     */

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