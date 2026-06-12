package skydefense;

/**
 * Misil lanzado por un Dron. Hereda de UnidadVoladora.
 * Cae en línea recta y explota al alcanzar su altitud de detonación.
 * La altitud de detonación es aleatoria entre 1200 y 4500 m,
 * y siempre se garantiza que sea inferior a la altitud de lanzamiento.
 */
public class Misil extends UnidadVoladora {

    public static final double DETONACION_MIN = 1200;
    public static final double DETONACION_MAX = 4500;

    private final double velocidadCaida;
    private final double altitudDetonacion;

    public Misil(double posicionX, double altitudInicial, double velocidadCaida) {
        this.posicionX     = posicionX;
        this.altitud       = altitudInicial;
        this.velocidad     = velocidadCaida;
        this.velocidadCaida = velocidadCaida;
        this.activo        = true;
        double maxDet = Math.min(DETONACION_MAX, altitudInicial - velocidadCaida);
        if (maxDet < DETONACION_MIN) maxDet = DETONACION_MIN;
        this.altitudDetonacion = DETONACION_MIN + Math.random() * (maxDet - DETONACION_MIN);
    }

    private void caer() {
        altitud -= velocidadCaida;
        if (altitud < 0) altitud = 0;
    }

    @Override
    public void mover() {
        caer();
    }

    public Explosion actualizar(Avion avion) {
        if (!activo) return null;
        caer();
        if (altitud <= altitudDetonacion) {
            activo = false;
            double dx       = posicionX - avion.getPosicionX();
            double dy       = altitud   - avion.getAltitud();
            double distancia = Math.sqrt(dx * dx + dy * dy);
            return new Explosion(distancia);
        }
        return null;
    }

    public double getVelocidadCaida()    { return velocidadCaida; }
    public double getAltitudDetonacion() { return altitudDetonacion; }
    public double getAltitudActual()     { return altitud; }
}
