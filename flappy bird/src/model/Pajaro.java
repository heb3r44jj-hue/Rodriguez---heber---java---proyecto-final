package model;

public class Pajaro extends Entidad {
    private static final double GRAVEDAD = 0.5;
    private static final double Salto = -8;
    private static final double VELOCIDAD_MAXIMA = 10;

    private double velocidadY;

    public Pajaro(double x, double y){
        super(x, y, 30, 26);
        this.velocidadY = 0;
    }

    public double getVelocidadY() {
        return velocidadY;
    }

    public void saltar() {
        velocidadY = Salto;
    }

    public void actualizar() {
        velocidadY += GRAVEDAD;
        if (velocidadY > VELOCIDAD_MAXIMA) {
            velocidadY = VELOCIDAD_MAXIMA;
        }
        y = y + velocidadY;
    }
    
}
