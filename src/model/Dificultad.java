package model;

public enum Dificultad {
    FACIL("Facil", 165.0, 190.0 , 2.3),
    NORMAL("Normal", 135.0, 240.0, 1.9),
    DIFICIL("Dificil", 110.0, 300.0, 1.55);

    private final String etiqueta;
    private final double espacioOyo;
    private final double velocidadHorizontal;
    private final double intervaloGeneracion;

    Dificultad(String etiqueta, double espacioOyo, double velocidadHorizontal, double intervaloGeneracion) {
        this.etiqueta = etiqueta;
        this.espacioOyo = espacioOyo;
        this.velocidadHorizontal = velocidadHorizontal;
        this.intervaloGeneracion = intervaloGeneracion;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public double getEspacioOyo() {
        return espacioOyo;
    }

    public double getVelocidadHorizontal() {
        return velocidadHorizontal;
    }

    public double getIntervaloGeneracion() {
        return intervaloGeneracion;
    }
}