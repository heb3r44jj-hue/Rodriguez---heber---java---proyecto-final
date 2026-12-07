package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


public class GestorPuntajes {
    private static final String ARCHIVO_PUNTAJES = "puntajes.txt";
    private static final int MAX_PUNTAJES = 5;

    private HashMap<Dificultad, ArrayList<Puntaje>> tabla;

    public GestorPuntajes(){
        tabla = new HashMap<Dificultad, ArrayList<Puntaje>>();
        limpiar();
    }

    public void limpiar(){
        tabla.clear();
        for (Dificultad dificultad : Dificultad.values()) {
            tabla.put(dificultad, new ArrayList<Puntaje>());
        }
    }

    public void agregar(Puntaje puntaje) {
    ArrayList<Puntaje> lista = tabla.get(puntaje.getDificultad());
    int posicion = 0;
    while (posicion < lista.size() && lista.get(posicion).getValor() >= puntaje.getValor()) {
        posicion++;
    }
    lista.add(posicion, puntaje);
    while (lista.size() > MAX_PUNTAJES) {
        lista.remove(lista.size() - 1);
    }

}
   
    public ArrayList<Puntaje> getPuntajes(Dificultad dificultad) {
        return tabla.get(dificultad);
    }

    public int getMejorPuntaje(Dificultad dificultad) {
        ArrayList<Puntaje> lista = tabla.get(dificultad);
        if (lista.isEmpty()) {
            return 0;
        } 
            return lista.get(0).getValor();
        
    }

    public void cargar() throws ArchivoPuntajeException {
        limpiar();
        File archivo = new File(ARCHIVO_PUNTAJES);
        if (!archivo.exists()) {
            throw new ArchivoPuntajeException("No se encontro puntajes.txt. Se creara uno nuevo");
        }
        Scanner lector = null;
        try {
            lector = new Scanner(archivo);
            int numeroLinea = 0;
            while (lector.hasNextLine()) {
                numeroLinea++;
                String texto = lector.nextLine().trim();
                if (texto.isEmpty()) {
                    continue;
                }
                String[] partes = texto.split(";");
                if (partes.length != 2) {
                    throw new ArchivoPuntajeException("Archivo dañado en la linea " + numeroLinea + " Se reiniciaron los puntajes");
                }
                try {
                    Dificultad dificultad = Dificultad.valueOf(partes[0]);
                    int valor = Integer.parseInt(partes[1]);
                    if (valor < 0) {
                        throw new ArchivoPuntajeException("Archivo dañado en la linea " + numeroLinea + " Se reiniciaron los puntajes");
                    }
                    agregar(new Puntaje(dificultad, valor));
                } catch (IllegalArgumentException e) {
                    throw new ArchivoPuntajeException("Archivo dañado en la linea " + numeroLinea + " Se reiniciaron los puntajes");
                }
            }
        } catch (FileNotFoundException e) {
            throw new ArchivoPuntajeException("No se pudo abrir puntajes.txt Se creara uno nuevo");
        } finally {
            if (lector != null) {
                lector.close();
            }
        }
    }

    public void guardar() throws ArchivoPuntajeException {
        PrintWriter escritor = null;
        try {
            escritor = new PrintWriter(new FileWriter(ARCHIVO_PUNTAJES));
            for (Dificultad d : Dificultad.values()) {
                ArrayList<Puntaje> lista = tabla.get(d);
                for (int i = 0; i < lista.size(); i++) {
                    escritor.println(d.name() + ";" + lista.get(i).getValor());
                }
            }
        } catch (IOException e) {
            throw new ArchivoPuntajeException("No se pudo guardar el archivo de puntajes");
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }

    public ArrayList<Puntaje> getTop(Dificultad dificultad) {
    return tabla.get(dificultad);
    }

}
