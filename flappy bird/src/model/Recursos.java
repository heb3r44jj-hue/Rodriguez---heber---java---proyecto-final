package model;

import java.io.File;
import java.net.URL;
import javafx.scene.image.Image;

public class Recursos {
    private static final String[] CARPETAS = {"images/", "FlappyBird/images/", "../images/"};

    public static Image cargar(String nombre, double ancho, double alto, boolean proporcion) {
        for (int i = 0; i < CARPETAS.length; i++) {
            File archivo = new File(CARPETAS[i] + nombre);
            if (archivo.exists()) {
                Image imagen = new Image(archivo.toURI().toString(), ancho, alto, proporcion, false);
                if (!imagen.isError()) {
                    return imagen;
                }
            }
        }
        URL url = Recursos.class.getResource("/images/" + nombre);
        if (url != null) {
            Image imagen = new Image(url.toExternalForm(), ancho, alto, proporcion, false);
            if (!imagen.isError()) {
                return imagen;
            }
        }
        return null;
    }
}