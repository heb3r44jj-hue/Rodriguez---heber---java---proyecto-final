package model;

import java.io.File;
import java.net.URL;
import java.util.HashMap;
import javafx.scene.media.AudioClip;

public class Sonidos {
    private static final String[] CARPETAS = {"audio/", "FlappyBird/sounds/", "../audio/"};
    private static final String[] NOMBRES = {"wing", "swoosh", "score", "hit", "die"};

    private HashMap<String, AudioClip> clips;

    public Sonidos() {
        clips = new HashMap<String, AudioClip>();
        for (int i = 0; i < NOMBRES.length; i++) {
            cargar(NOMBRES[i]);
        }
    }

    private void cargar(String nombre) {
        try {
            for (int i = 0; i < CARPETAS.length; i++) {
                File archivo = new File(CARPETAS[i] + nombre + ".mp3");
                if (archivo.exists()) {
                    clips.put(nombre, new AudioClip(archivo.toURI().toString()));
                    return;
                }
            }
            URL url = Sonidos.class.getResource("/audio/" + nombre + ".mp3");
            if (url != null) {
                clips.put(nombre, new AudioClip(url.toExternalForm()));
            }
        } catch (Exception e) {
            clips.remove(nombre);
        }
    }

    public void reproducir(String nombre) {
        AudioClip clip = clips.get(nombre);
        if (clip != null) {
            clip.play();
        }
    }
}
