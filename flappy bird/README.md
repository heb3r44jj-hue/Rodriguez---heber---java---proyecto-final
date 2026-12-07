Flappy Bird en JavaFX

Proyecto de Flappy Bird hecho en Java usando JavaFX.

Requisitos

JDK 17 o superior

JavaFX SDK (probado con la versión 25.0.1)

Visual Studio Code con Extension Pack for Java

Cómo ejecutar el proyecto

Opción 1: Desde VS Code (con F5)

Abre la carpeta del proyecto en Visual Studio Code.

Verifica que la carpeta lib de tu JavaFX SDK esté en C:\javafx-sdk-25.0.1\lib (si la tienes en otra ruta, cámbiala en .vscode/settings.json y .vscode/launch.json).

Abre src/App.java o src/view/Main.java y presiona F5.

Opción 2: Desde la terminal

Abre una terminal en la raíz del proyecto y ejecuta los siguientes comandos:

Windows (PowerShell):

$FX = "C:\javafx-sdk-25.0.1\lib"
$archivos = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac --module-path $FX --add-modules javafx.controls,javafx.graphics,javafx.media -d out $archivos
java --module-path $FX --add-modules javafx.controls,javafx.graphics,javafx.media -cp out App



Controles

Espacio o Clic izquierdo: iniciar partida y saltar.

Ratón: elegir personaje, dificultad y navegar en los menús.

Qué incluye

Menú principal: selección de 3 aves (Raul, Pedro, Jose), 3 dificultades (Fácil, Normal, Difícil) y tabla con el Top 5 de puntajes por dificultad.

Juego: cambio de fondo día/noche cada 10 puntos, efectos de sonido (wing, swoosh, score, hit, die) y sprites personalizados.

Pantalla de Game Over: muestra el puntaje, mejor récord, medallas (Bronce desde 10 pts, Plata desde 20 pts, Oro desde 30 pts) y botones para reiniciar o volver al menú.

Guardado de puntajes: los récords se guardan automáticamente en puntajes.txt y los errores de lectura/escritura se manejan con ArchivoPuntajeException.

Estructura de carpetas

├── .vscode/          # Configuración para correr con F5 en VS Code
├── images/           # Fondos, suelo, tuberías y sprites de las aves
├── sounds/           # Audios en formato .mp3
├── src/
│   ├── App.java      # Clase principal de arranque
│   ├── model/        # Lógica del juego, entidades, dificultades y puntajes
│   └── view/         # Ventanas JavaFX, dibujado en canvas y carga de recursos
├── puntajes.txt      # Se genera automáticamente al guardar una partida
└── README.md

