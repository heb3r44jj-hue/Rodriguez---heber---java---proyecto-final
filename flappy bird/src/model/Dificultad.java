package model;

public enum Dificultad {
   FACIL("Facil", 200, 2.2),
   NORMAL("Normal", 155, 3.3),
   DIFICIL("Dificil", 130, 3.8);

    private String nombre;
    private int hueco;
    private double velocidad;

    Dificultad(String nombre, int hueco, double velocidad) {
        this.nombre = nombre;
        this.hueco = hueco;
        this.velocidad = velocidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHueco() {
        return hueco;
    }

    public double getVelocidad() {
        return velocidad;
    }
}