package model;


import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;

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

    public abstract void actualizar(double deltaTiempo);

    public abstract void dibujar(GraphicsContext gc);

    public Rectangle2D getBounds() {
        return new Rectangle2D(x, y, ancho, alto);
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

}


