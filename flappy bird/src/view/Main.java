package view;

import model.Dificultad;
import model.Juego;
import model.Pajaro;
import model.Personaje;
import model.Puntaje;
import model.Suelo;
import model.Tuberia;
import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.ArrayList;

public class Main extends Application {
    private static final long PASO = 16666667L;
    private static final int[] SECUENCIA = {0, 1, 2, 1};
    private static final int ALTO_PAJARO = 30;
    private static final String COLOR_TEXTO = "#543847";

    private Stage ventana;
    private Juego juego;
    private Sonidos sonidos;
    private int ultimoPuntaje;
    private AnimationTimer bucle;
    private GraphicsContext gc;
    private int aleteo;

    private Image fondoDia;
    private Image fondoNoche;
    private Image tuboDeSuelo;
    private Image tuboDeTecho;
    private Image imagenSuelo;
    private Image[][] imagenesPersonajes;

    public void start(Stage ventana) {
        this.ventana = ventana;
        juego = new Juego();
        sonidos = new Sonidos();
        cargarImagenes();
        ventana.setTitle("Flappy Bird");
        ventana.setResizable(false);
        mostrarMenu();
        ventana.show();
    }

    private void cargarImagenes() {
        fondoDia = Recursos.cargar("background.png", Juego.ANCHO, 0, true);
        fondoNoche = Recursos.cargar("background_night.png", Juego.ANCHO, 0, true);
        tuboDeSuelo = Recursos.cargar("up_pipe.png", 60, 0, true);
        tuboDeTecho = Recursos.cargar("down_pipe.png", 60, 0, true);
        imagenSuelo = Recursos.cargar("floor.png", 0, 0, false);
        Personaje[] lista = Personaje.values();
        imagenesPersonajes = new Image[lista.length][3];
        for (int p = 0; p < lista.length; p++) {
            for (int i = 0; i < 3; i++) {
                imagenesPersonajes[p][i] = Recursos.cargar(lista[p].getPrefijo() + (i + 1) + ".png", 0, ALTO_PAJARO, true);
            }
            for (int i = 1; i < 3; i++) {
                if (imagenesPersonajes[p][i] == null) {
                    imagenesPersonajes[p][i] = imagenesPersonajes[p][0];
                }
            }
        }
    }

    private Image[] imagenesPajaro() {
        return imagenesPersonajes[juego.getPersonaje().ordinal()];
    }

    private boolean hayPajaro() {
        Image[] imagenes = imagenesPajaro();
        return imagenes[0] != null && imagenes[1] != null && imagenes[2] != null;
    }

    private Label crearEtiqueta(String texto, int tamano, Color color, boolean sombra) {
        Label etiqueta = new Label(texto);
        etiqueta.setFont(Font.font("Arial", FontWeight.BOLD, tamano));
        etiqueta.setTextFill(color);
        if (sombra) {
            etiqueta.setEffect(new DropShadow(2, 1, 1, Color.BLACK));
        }
        return etiqueta;
    }

    private Button crearBoton(String texto, int ancho) {
        Button boton = new Button(texto);
        boton.setPrefWidth(ancho);
        boton.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        boton.setStyle("-fx-background-color: #ded895; -fx-border-color: " + COLOR_TEXTO
            + "; -fx-border-width: 3; -fx-text-fill: " + COLOR_TEXTO + ";");
        return boton;
    }

    private StackPane crearPantalla(boolean noche, Node contenido) {
        StackPane raiz = new StackPane();
        Image fondo = noche ? fondoNoche : fondoDia;
        if (fondo != null) {
            ImageView vista = new ImageView(fondo);
            vista.setSmooth(false);
            StackPane.setAlignment(vista, Pos.TOP_CENTER);
            raiz.getChildren().add(vista);
        } else if (noche) {
            raiz.setStyle("-fx-background-color: #0b1d3a;");
        } else {
            raiz.setStyle("-fx-background-color: #70c5ce;");
        }
        contenido.setStyle("-fx-background-color: rgba(0, 0, 0, 0.4);");
        raiz.getChildren().add(contenido);
        return raiz;
    }

    private Node crearSelectorPersonaje() {
        HBox fila = new HBox(10);
        fila.setAlignment(Pos.CENTER);
        Personaje[] lista = Personaje.values();
        for (int p = 0; p < lista.length; p++) {
            Personaje personaje = lista[p];
            VBox opcion = new VBox(3);
            opcion.setAlignment(Pos.CENTER);
            opcion.setPadding(new Insets(5));
            opcion.setPrefWidth(84);
            Image imagen = imagenesPersonajes[p][0];
            if (imagen != null) {
                ImageView vista = new ImageView(imagen);
                vista.setSmooth(false);
                opcion.getChildren().add(vista);
            }
            opcion.getChildren().add(crearEtiqueta(personaje.getNombre(), 12, Color.WHITE, true));
            if (personaje == juego.getPersonaje()) {
                opcion.setStyle("-fx-border-color: #ffd700; -fx-border-width: 3; -fx-background-color: rgba(0,0,0,0.25);");
            } else {
                opcion.setStyle("-fx-border-color: transparent; -fx-border-width: 3; -fx-cursor: hand;");
            }
            opcion.setOnMousePressed(e -> {
                juego.setPersonaje(personaje);
                mostrarMenu();
            });
            fila.getChildren().add(opcion);
        }
        return fila;
    }

    private void mostrarMenu() {
        VBox caja = new VBox(9);
        caja.setAlignment(Pos.CENTER);

        caja.getChildren().add(crearEtiqueta("FLAPPY BIRD", 44, Color.WHITE, true));

        caja.getChildren().add(crearEtiqueta("Elige tu ave", 18, Color.WHITE, true));
        caja.getChildren().add(crearSelectorPersonaje());

        caja.getChildren().add(crearEtiqueta("Elige la dificultad", 18, Color.WHITE, true));

        for (Dificultad d : Dificultad.values()) {
            Button boton = crearBoton(d.getNombre() + "   Mejor: " + juego.getMejor(d), 240);
            boton.setOnAction(e -> iniciarPartida(d));
            caja.getChildren().add(boton);
        }

        caja.getChildren().add(crearEtiqueta("Top 5 por dificultad", 16, Color.WHITE, true));
        for (Dificultad d : Dificultad.values()) {
            ArrayList<Puntaje> top = juego.getTop(d);
            String texto = d.getNombre() + ":";
            if (top.isEmpty()) {
                texto = texto + " sin puntajes";
            }
            for (int i = 0; i < top.size(); i++) {
                texto = texto + " " + top.get(i).getValor();
            }
            caja.getChildren().add(crearEtiqueta(texto, 13, Color.WHITE, true));
        }

        String mensaje = juego.getMensajeArchivo();
        if (!mensaje.isEmpty()) {
            Label aviso = crearEtiqueta(mensaje, 12, Color.DARKRED, false);
            aviso.setWrapText(true);
            aviso.setMaxWidth(360);
            aviso.setStyle("-fx-background-color: white;");
            caja.getChildren().add(aviso);
        }

        ventana.setScene(new Scene(crearPantalla(false, caja), Juego.ANCHO, Juego.ALTO));
    }

    private void saltar() {
        if (juego.Terminado()) {
            return;
        }
        boolean primera = !juego.Iniciado();
        juego.saltar();
        if (primera) {
            sonidos.reproducir("swoosh");
        } else {
            sonidos.reproducir("wing");
        }
    }

    private void iniciarPartida(Dificultad dificultad) {
        juego.nuevaPartida(dificultad);
        mostrarJuego();
    }

    private void mostrarJuego() {
        Canvas lienzo = new Canvas(Juego.ANCHO, Juego.ALTO);
        gc = lienzo.getGraphicsContext2D();
        Scene escena = new Scene(new Group(lienzo));

        escena.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                saltar();
            }
        });
        lienzo.setOnMousePressed(e -> saltar());

        if (bucle != null) {
            bucle.stop();
        }
        aleteo = 0;
        ultimoPuntaje = 0;
        bucle = new AnimationTimer() {
            private long ultimo = 0;
            private long acumulado = 0;

            public void handle(long ahora) {
                if (ultimo == 0) {
                    ultimo = ahora;
                }
                acumulado = acumulado + (ahora - ultimo);
                ultimo = ahora;
                if (acumulado > 100000000L) {
                    acumulado = 100000000L;
                }
                while (acumulado >= PASO) {
                    juego.actualizar();
                    aleteo++;
                    if (juego.getPuntaje() > ultimoPuntaje) {
                        ultimoPuntaje = juego.getPuntaje();
                        sonidos.reproducir("score");
                    }
                    acumulado = acumulado - PASO;
                }
                dibujar();
                if (juego.Terminado()) {
                    stop();
                    sonidos.reproducir("hit");
                    PauseTransition pausaDie = new PauseTransition(Duration.millis(300));
                    pausaDie.setOnFinished(e -> sonidos.reproducir("die"));
                    pausaDie.play();
                    PauseTransition pausa = new PauseTransition(Duration.millis(700));
                    pausa.setOnFinished(e -> mostrarGameOver());
                    pausa.play();
                }
            }
        };
        ventana.setScene(escena);
        bucle.start();
    }

    private void dibujarFondo(boolean noche) {
        Image fondo = noche ? fondoNoche : fondoDia;
        if (fondo != null) {
            gc.drawImage(fondo, 0, 0);
        } else {
            if (noche) {
                gc.setFill(Color.web("#0b1d3a"));
            } else {
                gc.setFill(Color.web("#70c5ce"));
            }
            gc.fillRect(0, 0, Juego.ANCHO, Juego.ALTO);
        }
    }

    private void dibujarTuberias() {
        ArrayList<Tuberia> tuberias = juego.getTuberias();
        for (int i = 0; i < tuberias.size(); i++) {
            Tuberia t = tuberias.get(i);
            double alturaSuperior = t.getYHueco();
            double yInferior = t.getYHueco() + t.getHueco();
            double alturaInferior = Juego.ALTO_JUEGO - yInferior;

            if (tuboDeTecho != null) {
                double origen = tuboDeTecho.getHeight() - alturaSuperior;
                if (origen < 0) {
                    origen = 0;
                }
                gc.drawImage(tuboDeTecho, 0, origen, tuboDeTecho.getWidth(), alturaSuperior,
                    t.getX(), 0, t.getAncho(), alturaSuperior);
            } else {
                gc.setFill(Color.web("#4caf50"));
                gc.fillRect(t.getX(), 0, t.getAncho(), alturaSuperior);
            }

            if (tuboDeSuelo != null) {
                gc.drawImage(tuboDeSuelo, 0, 0, tuboDeSuelo.getWidth(), alturaInferior,
                    t.getX(), yInferior, t.getAncho(), alturaInferior);
            } else {
                gc.setFill(Color.web("#4caf50"));
                gc.fillRect(t.getX(), yInferior, t.getAncho(), alturaInferior);
            }
        }
    }

    private void dibujarSuelo() {
        Suelo suelo = juego.getSuelo();
        if (imagenSuelo != null) {
            double ancho = imagenSuelo.getWidth();
            for (int k = 0; k < 2; k++) {
                gc.drawImage(imagenSuelo, 0, 0, ancho, Juego.ALTO_SUELO,
                    k * ancho - suelo.getDesplazamiento(), suelo.getY(), ancho, Juego.ALTO_SUELO);
            }
        } else {
            gc.setFill(Color.web("#ded895"));
            gc.fillRect(0, suelo.getY(), Juego.ANCHO, Juego.ALTO_SUELO);
            gc.setFill(Color.web("#73bf2e"));
            gc.fillRect(0, suelo.getY(), Juego.ANCHO, 14);
        }
    }

    private void dibujarPajaro() {
        Pajaro p = juego.getPajaro();
        double centroX = p.getX() + p.getAncho() / 2;
        double centroY = p.getY() + p.getAlto() / 2;
        if (hayPajaro()) {
            double angulo = p.getVelocidadY() * 4;
            if (angulo < -25) {
                angulo = -25;
            }
            if (angulo > 70) {
                angulo = 70;
            }
            Image imagen = imagenesPajaro()[SECUENCIA[(aleteo / 5) % 4]];
            gc.save();
            gc.translate(centroX, centroY);
            gc.rotate(angulo);
            gc.drawImage(imagen, -imagen.getWidth() / 2, -imagen.getHeight() / 2);
            gc.restore();
        } else {
            gc.setFill(Color.GOLD);
            gc.fillOval(p.getX(), p.getY(), p.getAncho(), p.getAlto());
        }
    }

    private void dibujar() {
        dibujarFondo(juego.esDeNoche());
        dibujarTuberias();
        dibujarSuelo();
        dibujarPajaro();

        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 52));
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(4);
        gc.strokeText("" + juego.getPuntaje(), Juego.ANCHO / 2.0, 90);
        gc.setFill(Color.WHITE);
        gc.fillText("" + juego.getPuntaje(), Juego.ANCHO / 2.0, 90);

        if (!juego.Iniciado()) {
            gc.setFont(Font.font("Arial", FontWeight.BOLD, 36));
            gc.setLineWidth(4);
            gc.strokeText("Preparate", Juego.ANCHO / 2.0, 170);
            gc.fillText("Preparate", Juego.ANCHO / 2.0, 170);
            gc.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            gc.setLineWidth(3);
            gc.strokeText("Presiona espacio o haz clic", Juego.ANCHO / 2.0, 340);
            gc.fillText("Presiona espacio o haz clic", Juego.ANCHO / 2.0, 340);
        }
    }

    private void mostrarGameOver() {
        VBox caja = new VBox(14);
        caja.setAlignment(Pos.CENTER);
        caja.getChildren().add(crearEtiqueta("GAME OVER", 42, Color.WHITE, true));

        VBox panel = new VBox(7);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(14));
        panel.setMaxWidth(270);
        panel.setStyle("-fx-background-color: #ded895; -fx-border-color: " + COLOR_TEXTO
            + "; -fx-border-width: 4;");
        Color texto = Color.web(COLOR_TEXTO);
        panel.getChildren().add(crearEtiqueta("Dificultad: " + juego.getDificultad().getNombre(), 15, texto, false));
        panel.getChildren().add(crearEtiqueta("Puntaje: " + juego.getPuntaje(), 26, texto, false));
        panel.getChildren().add(crearEtiqueta("Mejor puntaje: " + juego.getMejor(juego.getDificultad()), 18, texto, false));

        if (juego.NuevoRecord()) {
            panel.getChildren().add(crearEtiqueta("Nuevo record", 20, Color.web("#e0701a"), false));
        }

        String medalla = juego.getMedalla();
        Color colorMedalla = Color.LIGHTGRAY;
        if (medalla.equals("Oro")) {
            colorMedalla = Color.GOLD;
        } else if (medalla.equals("Plata")) {
            colorMedalla = Color.SILVER;
        } else if (medalla.equals("Bronce")) {
            colorMedalla = Color.web("#cd7f32");
        }
        Circle circulo = new Circle(14, colorMedalla);
        circulo.setStroke(texto);
        circulo.setStrokeWidth(3);
        HBox filaMedalla = new HBox(8, circulo, crearEtiqueta("Medalla: " + medalla, 16, texto, false));
        filaMedalla.setAlignment(Pos.CENTER);
        panel.getChildren().add(filaMedalla);

        caja.getChildren().add(panel);

        Button reiniciar = crearBoton("Reiniciar", 220);
        reiniciar.setOnAction(e -> iniciarPartida(juego.getDificultad()));
        Button menu = crearBoton("Menu principal", 220);
        menu.setOnAction(e -> mostrarMenu());
        caja.getChildren().add(reiniciar);
        caja.getChildren().add(menu);

        String mensaje = juego.getMensajeArchivo();
        if (!mensaje.isEmpty()) {
            Label aviso = crearEtiqueta(mensaje, 12, Color.DARKRED, false);
            aviso.setStyle("-fx-background-color: white;");
            caja.getChildren().add(aviso);
        }

        ventana.setScene(new Scene(crearPantalla(juego.esDeNoche(), caja), Juego.ANCHO, Juego.ALTO));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
