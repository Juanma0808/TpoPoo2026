package skydefense;

/**
 * Avion controlado por el jugador. Hereda de UnidadVoladora.
 * Altitud limitada entre 1000 y 5000 m. Posición horizontal entre 0 y 1000.
 * Energía entre 0 y 100.
 */
public class Avion extends UnidadVoladora {

    public static final double ALTITUD_MIN = 1000;
    public static final double ALTITUD_MAX = 5000;
    public static final double POS_MIN     = 0;
    public static final double POS_MAX     = 1000;
    public static final double ENERGIA_MAX = 100;

    private double energia;

    public Avion() {
        posicionX = 500;
        altitud   = 3000;
        velocidad = 50;
        activo    = true;
        energia   = ENERGIA_MAX;
    }

    /** El avión es controlado por el jugador; no tiene movimiento automático. */
    @Override
    public void mover() {}

    public void moverIzquierda() {
        posicionX -= velocidad;
        if (posicionX < POS_MIN) posicionX = POS_MIN;
    }

    public void moverDerecha() {
        posicionX += velocidad;
        if (posicionX > POS_MAX) posicionX = POS_MAX;
    }

    /**
     * Mueve el avión verticalmente respetando los límites de altitud.
     * Valor positivo = subir, negativo = bajar.
     */
    public void moverVertical(double valor) {
        altitud += valor;
        if (altitud > ALTITUD_MAX) altitud = ALTITUD_MAX;
        if (altitud < ALTITUD_MIN) altitud = ALTITUD_MIN;
    }

    public void subir() { moverVertical(velocidad); }
    public void bajar() { moverVertical(-velocidad); }

    /**
     * Reduce la energía del avión en el valor indicado. No puede quedar negativa.
     */
    public void recibirDano(double valor) {
        if (valor <= 0) return;
        energia -= valor;
        if (energia < 0) energia = 0;
    }

    public boolean estaDestruido() { return energia <= 0; }
    public double  getEnergia()    { return energia; }

    @Override
    public String toString() {
        return "Avion -> PosX: " + posicionX + " | Altitud: " + altitud + " | Energia: " + energia;
    }
}
