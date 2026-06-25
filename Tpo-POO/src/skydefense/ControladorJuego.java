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
    public  static final int NIVELES_PARA_GANAR    = 5;
    private Nivel            nivelActual;
    private Jugador          jugador;
    private List<Escuadron>  escuadron;
    private Avion            avion;
    private Escuadron        escuadronActual;
    private List<Misil>      misiles;
    private List<Explosion>  explosiones;
    private int              tickActual;
    private int totalExplosiones = 0;
    private final List<double[]> posicionesExplosiones = new ArrayList<>();

    public ControladorJuego() {
        nivelActual  = new Nivel();
        jugador      = new Jugador();
        escuadron    = new ArrayList<>();
        avion        = new Avion();
        misiles      = new ArrayList<>();
        explosiones  = new ArrayList<>();
        tickActual   = 0;
    }

    public void iniciarJuego(int nivelInicial) {
        for (int i = 1; i < nivelInicial; i++) {
            nivelActual.incrementarDificultad();
        }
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
            int puntos = exp.calcularPuntaje();
            int coef   = exp.calcularDano();

            if (puntos > 0) jugador.sumarPuntos(puntos);
            if (coef < 0) {
                jugador.perderVida();
            } else if (coef > 0) {
                int dano = avion.getEnergia() * coef / 100;
                if (coef == 20) dano = Math.max(dano, 5);
                if (coef == 40) dano = Math.max(dano, 10);
                avion.recibirDano(dano);
            }
            posicionesExplosiones.add(new double[]{exp.getPosX(), exp.getAltitud()});
        }
        explosiones.clear();
    }
    
    public void limpiarExplosiones() {
        posicionesExplosiones.clear();
    }
    
    public void moverAvion(boolean derecha) {
        avion.setPasoHorizontal(derecha ? avion.getVelocidad() : -avion.getVelocidad());
        avion.mover();
    }

    public void cambiarAltitud(boolean subir) {
        // El rango vertical (4000) es 4× el horizontal (1000), se escala para igual sensación
        double paso = avion.getVelocidad() * (Avion.ALTITUD_MAX - Avion.ALTITUD_MIN)
                                           / (Avion.POS_MAX    - Avion.POS_MIN);
        avion.moverVertical(subir ? paso : -paso);
    }


    public boolean victoriaAlcanzada() {
        return nivelActual.getNumero() > NIVELES_PARA_GANAR && verificarNivelSuperado();
    }

    public boolean juegoTerminado() {
        return avion.estaDestruido() || !jugador.estaVivo() || victoriaAlcanzada();
    }

    public int cantidadMisilesActivos() { return misiles.size(); }


    public Nivel           getNivelActual()          { return nivelActual; }
    public Jugador         getJugador()              { return jugador; }
    public Avion           getAvion()                { return avion; }
    public List<Escuadron> getEscuadron()            { return escuadron; }
    public Escuadron       getEscuadronActual()      { return escuadronActual; }
    public List<Misil>     getMisiles()              { return misiles; }
    public List<Explosion> getExplosiones()          { return explosiones; }
    public int getTotalExplosiones()                 { return totalExplosiones; }
    public List<double[]> getPosicionesExplosiones() { return posicionesExplosiones; }
    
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
        // 140 ticks × 48ms/tick ≈ 6.7 segundos entre salvas al nivel 1
        int intervalo = (int) Math.round(140.0 / frecuenciaDisparo);
        return Math.max(1, intervalo);
    }
}
