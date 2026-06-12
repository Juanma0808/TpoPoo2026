package skydefense;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase central que orquesta todo el juego Sky Defense.
 * Gestiona el estado completo: nivel, jugador, avión y escuadrones.
 * Es el punto de entrada de las interacciones del jugador y coordina
 * movimiento, colisiones y explosiones en cada ciclo de juego.
 */
public class ControladorJuego {

    private static final int DRONES_POR_ESCUADRON = 10;
    private static final int PUNTOS_POR_NIVEL      = 300;
    private Nivel            nivelActual;
    private Jugador          jugador;
    private List<Escuadron>  escuadron;
    private Avion            avion;
    private Escuadron        escuadronActual;
    private List<Misil>      misiles;
    private List<Explosion>  explosiones;
    private int              tickActual;

    public ControladorJuego() {
        nivelActual  = new Nivel();
        jugador      = new Jugador();
        escuadron    = new ArrayList<>();
        avion        = new Avion();
        misiles      = new ArrayList<>();
        explosiones  = new ArrayList<>();
        tickActual   = 0;
    }

    public void iniciarJuego() {
        crearEscuadron();
    }

    public void avanzarNivel() {
        System.out.println("||NIVEL " + nivelActual.getNumero() + " SUPERADO||");
        jugador.sumarPuntos(PUNTOS_POR_NIVEL);
        nivelActual.incrementarDificultad();
        misiles.clear();
        crearEscuadron();
    }

    public void actualizarJuego() {
        procesarMovimiento();
        procesarDisparos();
        procesarColisiones();
        procesarExplosiones();
        if (verificarNivelSuperado()) {
            avanzarNivel();
        }
    }

    public boolean verificarNivelSuperado() {
        return escuadronActual.escuadronCompletado() && misiles.isEmpty();
    }

    public void procesarMovimiento() {
        for (Dron dron : escuadronActual.getActivos()) {
            dron.mover();
        }
        escuadronActual.actualizar();
    }

    public void procesarColisiones() {
        List<Misil> siguenActivos = new ArrayList<>();
        for (Misil misil : misiles) {
            Explosion exp = misil.actualizar(avion);
            if (exp != null) {
                explosiones.add(exp);
            } else {
                siguenActivos.add(misil);
            }
        }
        misiles = siguenActivos;
    }

    public void procesarExplosiones() {
        for (Explosion exp : explosiones) {
            int    puntos = exp.calcularPuntaje();
            double coef   = exp.calcularDano();

            if (puntos > 0) {
                jugador.sumarPuntos(puntos);
            }
            if (coef < 0) {
                jugador.perderVida();
            } else if (coef > 0) {
                avion.recibirDano(avion.getEnergia() * coef);
            }
        }
        explosiones.clear();
    }
    
    public void moverAvion(Direccion dir) {
        if (dir == Direccion.IZQUIERDA) avion.moverIzquierda();
        else                            avion.moverDerecha();
    }

    public void cambiarAltitud(boolean subir) {
        if (subir) avion.subir();
        else       avion.bajar();
    }


    public boolean juegoTerminado() {
        return avion.estaDestruido() || !jugador.estaVivo();
    }

    public int cantidadMisilesActivos() { return misiles.size(); }


    public Nivel           getNivelActual()     { return nivelActual; }
    public Jugador         getJugador()         { return jugador; }
    public Avion           getAvion()           { return avion; }
    public List<Escuadron> getEscuadron()       { return escuadron; }
    public Escuadron       getEscuadronActual() { return escuadronActual; }

    private void crearEscuadron() {
        escuadronActual = new Escuadron(
            DRONES_POR_ESCUADRON,
            nivelActual.getMultiplicadorVelocidadDron(),
            nivelActual.getMultiplicadorVelocidadMisil()
        );
        escuadronActual.desplegarDrones();
        escuadron.add(escuadronActual);
    }

    private void procesarDisparos() {
        tickActual++;
        int intervalo = calcularIntervalo(nivelActual.getFrecuenciaDisparo());
        if (tickActual >= intervalo) {
            tickActual = 0;
            for (Dron dron : escuadronActual.getActivos()) {
                misiles.add(dron.lanzarMisil());
            }
        }
    }

    private int calcularIntervalo(double frecuenciaDisparo) {
        int intervalo = (int) Math.round(10.0 / frecuenciaDisparo);
        return Math.max(1, intervalo);
    }
}
