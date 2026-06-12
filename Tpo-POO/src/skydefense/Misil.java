package skydefense;

public class Misil {

    // La altitud de detonacion es aleatoria entre 1200 y 4500 metros.
    public static final double DETONACION_MIN = 1200;
    public static final double DETONACION_MAX = 4500;

    private double posicionX;
    private double altitudActual;
    private double altitudDetonacion;
    private double velocidadCaida;
    private boolean activo;

    public Misil(double posicionX, double altitudInicial, double velocidadCaida) {
        this.posicionX        = posicionX;
        this.altitudActual    = altitudInicial;
        this.velocidadCaida   = velocidadCaida;
        this.altitudDetonacion = DETONACION_MIN + Math.random() * (DETONACION_MAX - DETONACION_MIN);
        this.activo           = true;
    }

    // El misil desciende en linea recta (no tiene guia).
    public void caer() {
        altitudActual -= velocidadCaida;
        if (altitudActual < 0) {
            altitudActual = 0;
        }
    }

    public boolean debeDetonar() {
        return altitudActual <= altitudDetonacion;
    }

    public Explosion explotar(double distanciaAlAvion) {
        activo = false;
        return new Explosion(distanciaAlAvion);
    }

    // Distancia en linea recta entre el misil y el avion.
    public double distanciaA(Avion avion) {
        double dx = posicionX - avion.getPosicionX();
        double dy = altitudActual - avion.getAltitud();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public boolean isActivo()            { return activo; }
    public double getPosicionX()         { return posicionX; }
    public double getAltitudActual()     { return altitudActual; }
    public double getAltitudDetonacion() { return altitudDetonacion; }
    public double getVelocidadCaida()    { return velocidadCaida; }
}
