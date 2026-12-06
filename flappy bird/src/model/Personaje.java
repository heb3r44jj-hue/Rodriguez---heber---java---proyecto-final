package model;

public enum Personaje {
    AMARILLO("Amarillo", "Raul"),
    MORADO("Morado", "Pedro"),
    AZUL("Azul", "Jose");

    private String nombre;
    private String prefijo;

    Personaje(String nombre, String prefijo) {
        this.nombre = nombre;
        this.prefijo = prefijo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrefijo() {
        return prefijo;
    }
}
