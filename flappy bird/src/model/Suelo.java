package model;

public class Suelo extends Entidad {
    private static final double Separacion = 24;

    private double velocidad;
    private double desplazamiento;

    public Suelo( double y, double velocidad , double ancho, double alto) {
        super(0, y, ancho, alto);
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
        desplazamiento = desplazamiento + velocidad;
        if (desplazamiento >= Separacion) {
            desplazamiento = desplazamiento - Separacion;
        }
    }
    
}



