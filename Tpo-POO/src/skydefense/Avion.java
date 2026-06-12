package skydefense;

public class Avion {

    // El avion vuela entre 1000 y 5000 metros de altitud.
    public static final double ALTITUD_MIN = 1000;
    public static final double ALTITUD_MAX = 5000;
    // Limites horizontales de la pantalla.
    public static final double POS_MIN = 0;
    public static final double POS_MAX = 1000;
    public static final double ENERGIA_MAX = 100;

    private double posicionX;
    private double altitud;
    private double energia;
    private double velocidad;

    public Avion() {
        posicionX = 500;
        altitud   = 3000;
        energia   = ENERGIA_MAX;
        velocidad = 50;
    }

    public void moverIzquierda() {
        posicionX -= velocidad;
        if (posicionX < POS_MIN) {
            posicionX = POS_MIN;
        }
    }

    public void moverDerecha() {
        posicionX += velocidad;
        if (posicionX > POS_MAX) {
            posicionX = POS_MAX;
        }
    }

    public void subir() {
        altitud += velocidad;
        if (altitud > ALTITUD_MAX) {
            altitud = ALTITUD_MAX;
        }
    }

    public void bajar() {
        altitud -= velocidad;
        if (altitud < ALTITUD_MIN) {
            altitud = ALTITUD_MIN;
        }
    }

    // El valor recibido es el porcentaje de energia que se pierde.
    public void recibirDano(double valor) {
        if (valor <= 0) {
            return;
        }
        energia -= valor;
        if (energia < 0) {
            energia = 0;
        }
    }

    public boolean estaDestruido() {
        return energia <= 0;
    }

    public double getPosicionX() { return posicionX; }
    public double getAltitud()   { return altitud; }
    public double getEnergia()   { return energia; }

    @Override
    public String toString() {
        return "Avion -> PosX: " + posicionX + " | Altitud: " + altitud + " | Energia: " + energia;
    }
}
