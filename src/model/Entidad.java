package model;

public abstract class Entidad {
    protected double x;
    protected double y;
    protected double ancho;
    protected double alto;

    public Entidad(double x, double y, double ancho, double alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }

    public abstract void actualizar();

    public boolean colisionaCon(Entidad otra) {
        return x < otra.getX() + otra.getAncho()
            && x + ancho > otra.getX()
            && y < otra.getY() + otra.getAlto()
            && y + alto > otra.getY();
    }
}
