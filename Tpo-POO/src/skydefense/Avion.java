package skydefense;

public class Avion extends UnidadVoladora {

    public static final double ALTITUD_MIN = 1000;
    public static final double ALTITUD_MAX = 5000;
    public static final double POS_MIN     = 0;
    public static final double POS_MAX     = 1000;
    public static final double ENERGIA_MAX = 100;

    private double energia;
    private double pasoHorizontal;

    public Avion() {
        posicionX       = 500;
        altitud         = 3000;
        velocidad       = 50;
        activo          = true;
        energia         = ENERGIA_MAX;
        pasoHorizontal  = 0;
    }

    @Override
    public void mover() {
        posicionX += pasoHorizontal;
        if (posicionX > POS_MAX) posicionX = POS_MAX;
        if (posicionX < POS_MIN) posicionX = POS_MIN;
    }

    /** Mueve el avión verticalmente. Valor positivo = subir, negativo = bajar. */
    public void moverVertical(double valor) {
        altitud += valor;
        if (altitud > ALTITUD_MAX) altitud = ALTITUD_MAX;
        if (altitud < ALTITUD_MIN) altitud = ALTITUD_MIN;
    }

    public void recibirDano(double valor) {
        if (valor <= 0) return;
        energia -= valor;
        if (energia < 0) energia = 0;
    }

    public void setPasoHorizontal(double paso) { this.pasoHorizontal = paso; }

    public boolean estaDestruido() { return energia <= 0; }
    public double  getEnergia()    { return energia; }

    @Override
    public String toString() {
        return "Avion -> PosX: " + posicionX + " | Altitud: " + altitud + " | Energia: " + energia;
    }
}
