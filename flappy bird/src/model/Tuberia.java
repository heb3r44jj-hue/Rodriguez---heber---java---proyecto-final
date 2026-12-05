package model;

public class Tuberia extends Entidad {
    private double velocidadX;
    private double yHueco;
    private double hueco;
    private boolean pasada;

    public Tuberia(double x, double yHueco, double hueco, double velocidad, double alturaTotal ) {
        super(x, 0, 60, alturaTotal);
        this.velocidadX = velocidad;
        this.yHueco = yHueco;
        this.hueco = hueco;
        this.pasada = false;
    }
    
    public double getYHueco() {
        return yHueco;
    }

    public double getHueco() {
        return hueco;
    }

    public boolean isPasada() {
        return pasada;
    }

    public void setPasada(boolean pasada) {
        this.pasada = pasada;
    }

    public void actualizar() {
        x = x - velocidadX;
    }

    public boolean colisionaCon(Entidad otra){
        boolean choqueENX = x < otra.getX() + otra.getAncho() && x + ancho > otra.getX();
        boolean tocaArriba = otra.getY() < yHueco;
        boolean tocaAbajo = otra.getY() + otra.getAlto() > yHueco + hueco;
        return choqueENX && (tocaArriba || tocaAbajo);
    }
}
