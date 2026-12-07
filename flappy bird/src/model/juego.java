package model;

import java.util.ArrayList;
import java.util.Random;

public class Juego {

    public static final int ANCHO = 400;
    public static final int ALTO = 600;
    public static final int ALTO_SUELO = 80;
    public static final int ALTO_JUEGO = ALTO - ALTO_SUELO;

    private static final int SEPARACION_TUBERIAS = 220;
    private static final int MARGEN_HUECO = 60;

    private Pajaro pajaro;
    private Suelo suelo;
    private ArrayList<Tuberia> tuberias;
    private Dificultad dificultad;
    private GestorPuntajes gestor;
    private Random azar;
    private int puntaje;
    private Personaje personaje;
    private int mejorAnterior;
    private boolean iniciado;
    private boolean terminado;
    private boolean nuevoRecord;
    private String mensajeArchivo;
    
    public Juego() {
        gestor = new GestorPuntajes();
        azar = new Random();
        tuberias = new ArrayList<Tuberia>();
        dificultad = Dificultad.NORMAL;
        personaje = Personaje.values()[0];
        mensajeArchivo = "";
        cargarPuntajes();
        nuevaPartida(dificultad);
    }

    public void cargarPuntajes() {
        try {
            gestor.cargar();
        
        }catch (ArchivoPuntajeException e) {
            mensajeArchivo = e.getMessage();
        }
    }

    public void nuevaPartida(Dificultad dificultad) {
        this.dificultad = dificultad;
        pajaro = new Pajaro(80,250);
        suelo = new Suelo(ALTO_JUEGO, dificultad.getVelocidad(), ANCHO, ALTO_SUELO);
        tuberias = new ArrayList<Tuberia>();
        puntaje = 0;
        mejorAnterior = gestor.getMejorPuntaje(dificultad);
        iniciado = false;
        terminado = false;
        nuevoRecord = false;
    }

    public void saltar () {
        if (terminado) {
            return;
        }
        iniciado = true;
        pajaro.saltar();
    }

    public void actualizar() {
        if(terminado) {
            return;
        }

        if(!iniciado) {
            suelo.actualizar();
            return;
        }

        generarTuberias();

        ArrayList<Entidad> entidades = new ArrayList<Entidad>();
        entidades.add(pajaro);
        entidades.add(suelo);
      
        for (int i = 0; i < tuberias.size(); i++) {
            entidades.add(tuberias.get(i));
        }
        for (int i = 0; i <entidades.size(); i++) {
            entidades.get(i).actualizar();
        }
        for (int i = tuberias.size() - 1; i >= 0; i--) {
            Tuberia tuberia = tuberias.get(i);
            if (tuberia.getX() + tuberia.getAncho() < 0) {
                tuberias.remove(i);
            }
        }
        for (int i = 0; i < tuberias.size(); i++) {
            Tuberia tuberia = tuberias.get(i);
            if (!tuberia.isPasada() && tuberia.getX() + tuberia.getAncho() < pajaro.getX()) {
                tuberia.setPasada(true);
                puntaje++; 
            }
        }

        if (pajaro.colisionaCon(suelo)) {
            terminar();
            return;
        }
        for (int i = 0; i < tuberias.size(); i++) {
            Tuberia tuberia = tuberias.get(i);
            if (tuberia.colisionaCon(pajaro)) {
                terminar();
                return;
            }
        }

    }

    private void terminar() {
        terminado = true;
        nuevoRecord = puntaje > mejorAnterior;
        if (puntaje > 0 )  {
            gestor.agregar(new Puntaje(dificultad, puntaje));
            try {
                gestor.guardar();
            } catch (ArchivoPuntajeException e) {
                mensajeArchivo = e.getMessage();
            }
        }
    }

    private void generarTuberias() {
        boolean hacerNueva = false;
        if (tuberias.isEmpty()) {
            hacerNueva = true;
        } else {
            Tuberia ultima = tuberias.get(tuberias.size() - 1);
            if (ultima.getX() < ANCHO - SEPARACION_TUBERIAS) {
                hacerNueva = true;
            }
        }
        if (hacerNueva) {
            int hueco = dificultad.getHueco();
            int minimo = MARGEN_HUECO;
            int maximo = ALTO_JUEGO - hueco - MARGEN_HUECO;
            double yHueco = minimo + azar.nextInt(maximo - minimo + 1);
            tuberias.add(new Tuberia(ANCHO, yHueco, hueco, dificultad.getVelocidad(), ALTO_JUEGO));
        }
    }

    public String getMedalla() {
        if(puntaje >= 30) {
            return "Oro";
        } else if (puntaje >= 20) {
            return "Plata";
        } else if (puntaje >= 10) {
            return "Bronce";
        } else {
            return "ninguna";
        }
    }

    public boolean esDeNoche() {
        return ( puntaje / 10 ) % 2 == 1;
    }

    public int getMejor(Dificultad dificultad) {
        return gestor.getMejorPuntaje(dificultad);
    }

    public ArrayList<Puntaje> getTop(Dificultad d) {
    return gestor.getTop(d);
    }

    public String getMensajeArchivo() {
        String mensaje = mensajeArchivo;
        mensajeArchivo = "";
        return mensaje;
    }

    public Pajaro getPajaro() {
        return pajaro;
    }

    public Suelo getSuelo() {
        return suelo;
    }

    public ArrayList<Tuberia> getTuberias() {
        return tuberias;
    }
    
    public Personaje getPersonaje() {
        return personaje;
    }

    public void setPersonaje(Personaje personaje) {
        this.personaje = personaje;
    }

    public Dificultad getDificultad() {
        return dificultad;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public boolean Iniciado() {
        return iniciado;
    }

    public boolean Terminado() {
        return terminado;
    }

    public boolean NuevoRecord() {
        return nuevoRecord;
    }

    
    
}
