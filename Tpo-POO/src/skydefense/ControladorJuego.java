package skydefense;

import java.util.ArrayList;
import java.util.List;

public class ControladorJuego {

    private Avion avion;
    private Jugador jugador;
    private Escuadron escuadron;
    private List<Misil> misiles;

    private int tickActual;
    private int intervaloDisparo;

    public ControladorJuego(Avion avion, Jugador jugador, Escuadron escuadron, double frecuenciaDisparo) {
        this.avion     = avion;
        this.jugador   = jugador;
        this.escuadron = escuadron;
        this.misiles   = new ArrayList<>();
        this.tickActual = 0;
        this.intervaloDisparo = calcularIntervalo(frecuenciaDisparo);
    }

    // A mayor frecuencia, menor intervalo entre disparos.
    private int calcularIntervalo(double frecuenciaDisparo) {
        int intervalo = (int) Math.round(10 / frecuenciaDisparo);
        if (intervalo < 1) {
            intervalo = 1;
        }
        return intervalo;
    }

    public void procesarMovimiento() {
        for (Dron dron : escuadron.getActivos()) {
            dron.mover();
        }
        escuadron.actualizar();
    }

    public void procesarDisparos() {
        tickActual++;
        if (tickActual >= intervaloDisparo) {
            tickActual = 0;
            for (Dron dron : escuadron.getActivos()) {
                misiles.add(dron.lanzarMisil());
            }
        }
    }

    public void procesarMisiles() {
        List<Misil> siguenActivos = new ArrayList<>();
        for (Misil misil : misiles) {
            misil.caer();
            if (misil.debeDetonar()) {
                double distancia = misil.distanciaA(avion);
                Explosion explosion = misil.explotar(distancia);
                aplicarExplosion(explosion);
            } else {
                siguenActivos.add(misil);
            }
        }
        misiles = siguenActivos;
    }

    private void aplicarExplosion(Explosion explosion) {
        int puntos   = explosion.calcularPuntaje();
        double dano  = explosion.calcularDano();
        if (puntos > 0) {
            jugador.sumarPuntos(puntos);
        }
        if (dano > 0) {
            avion.recibirDano(dano);
        }
        if (explosion.hacePerderVida()) {
            jugador.perderVida();
        }
    }

    public void moverAvion(Direccion direccion) {
        if (direccion == Direccion.IZQUIERDA) {
            avion.moverIzquierda();
        } else {
            avion.moverDerecha();
        }
    }

    public void cambiarAltitud(boolean subir) {
        if (subir) {
            avion.subir();
        } else {
            avion.bajar();
        }
    }

    public boolean hayMisilesActivos() {
        return !misiles.isEmpty();
    }

    public int cantidadMisilesActivos() {
        return misiles.size();
    }

    public List<Misil> getMisiles() { return misiles; }
}
