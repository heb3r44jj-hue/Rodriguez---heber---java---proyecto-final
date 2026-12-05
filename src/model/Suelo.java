package model;

public class Suelo extends Entidad {
    private static final double Separacion = 24;

    private double velocidad;
    private double desplazamiento;

    public Suelo(double x, double y, double velocidad) {
        super(x, y, 400, 24);
        this.velocidad = velocidad;
        this.desplazamiento = 0;
    }

    public double getDesplazamiento() {
        return desplazamiento;
    }

    public double getseparacion() {
        return Separacion;
    }

    public void actualizar() {
        desplazamiento += velocidad;
        if (desplazamiento >= Separacion) {
            desplazamiento = desplazamiento - Separacion;
        }
    }
    
}
