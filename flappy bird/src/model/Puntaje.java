package model;

public class Puntaje {
    private int valor; 
    private Dificultad dificultad;

    public Puntaje(Dificultad dificultad, int valor) {
        this.valor = valor;
        this.dificultad = dificultad;
    }


    public int getValor() {
        return valor;
    }

    public Dificultad getDificultad() {
        return dificultad;
    }
    
}
