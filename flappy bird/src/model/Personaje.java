package model;

public enum Personaje {
    RAUL("Raul", "bird_a"),
    PEDRO("Pedro", "bird_b"),
    JOSE("Jose", "bird_c");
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
