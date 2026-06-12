package skydefense;

import java.util.ArrayList;
import java.util.List;

public class Juego {

    // Los drones se organizan en escuadrones de 10 unidades.
    public static final int DRONES_POR_ESCUADRON = 10;
    // Cada vez que se supera un nivel se obtienen 300 puntos adicionales.
    public static final int PUNTOS_POR_NIVEL = 300;

    private Nivel nivelActual;
    private Jugador jugador;
    private List<Escuadron> escuadrones;
    private Avion avion;

    private Escuadron escuadronActual;
    private ControladorJuego controlador;

    public Juego() {
        nivelActual  = new Nivel();
        jugador      = new Jugador();
        escuadrones  = new ArrayList<>();
        avion        = new Avion();
    }

    public void iniciarJuego() {
        crearEscuadron();
    }

    private void crearEscuadron() {
        escuadronActual = new Escuadron(DRONES_POR_ESCUADRON, nivelActual.getMultiplicadorVelocidad());
        escuadronActual.desplegarDrones();
        escuadrones.add(escuadronActual);
        controlador = new ControladorJuego(avion, jugador, escuadronActual, nivelActual.getFrecuenciaDisparo());
    }

    public void actualizarJuego() {
        controlador.procesarMovimiento();
        controlador.procesarDisparos();
        controlador.procesarMisiles();
        if (verificarNivelSuperado()) {
            avanzarNivel();
        }
    }

    // El nivel se supera al sobrevivir a todos los ataques del escuadron.
    public boolean verificarNivelSuperado() {
        return escuadronActual.escuadronCompletado() && !controlador.hayMisilesActivos();
    }

    public void avanzarNivel() {
        System.out.println("||NIVEL " + nivelActual.getNumero() + " SUPERADO||");
        jugador.sumarPuntos(PUNTOS_POR_NIVEL);
        nivelActual.incrementarDificultad();
        crearEscuadron();
    }

    public boolean juegoTerminado() {
        return avion.estaDestruido() || !jugador.estaVivo();
    }

    public Avion getAvion()                  { return avion; }
    public Jugador getJugador()              { return jugador; }
    public Nivel getNivelActual()            { return nivelActual; }
    public Escuadron getEscuadronActual()    { return escuadronActual; }
    public ControladorJuego getControlador() { return controlador; }
}
