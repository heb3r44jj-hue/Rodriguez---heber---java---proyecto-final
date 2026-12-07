package view;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import javafx.scene.image.Image;

public class Recursos {
    private static final String[] SUBCARPETAS = {"", "flappy bird/", "src/"};

    public static File buscar(String carpeta, String nombre) {
        ArrayList<File> bases = new ArrayList<File>();
        bases.add(new File("."));
        try {
            File codigo = new File(Recursos.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            File actual = codigo;
            for (int i = 0; i < 3 && actual != null; i++) {
                bases.add(actual);
                actual = actual.getParentFile();
            }
        } catch (Exception e) {
            bases.add(new File(".."));
        }
        String[] nombresCarpeta = {carpeta};
        if (carpeta.equals("images")) {
            nombresCarpeta = new String[] {"images", "imagenes"};
        } else if (carpeta.equals("sounds")) {
            nombresCarpeta = new String[] {"sounds", "audio"};
        }
        for (int i = 0; i < bases.size(); i++) {
            for (int j = 0; j < SUBCARPETAS.length; j++) {
                for (int k = 0; k < nombresCarpeta.length; k++) {
                    File archivo = new File(bases.get(i), SUBCARPETAS[j] + nombresCarpeta[k] + "/" + nombre);
                    if (archivo.isFile()) {
                        return archivo;
                    }
                }
            }
        }
        return null;
    }

    public static Image cargar(String nombre, double ancho, double alto, boolean proporcion) {
        File archivo = buscar("images", nombre);
        if (archivo != null) {
            Image imagen = new Image(archivo.toURI().toString(), ancho, alto, proporcion, false);
            if (!imagen.isError()) {
                return imagen;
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
