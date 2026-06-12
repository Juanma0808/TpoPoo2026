package skydefense;

public class Dron {

    public static final double POS_MIN = 0;
    public static final double POS_MAX = 1000;

    private static final double VELOCIDAD_BASE      = 40;
    private static final double VELOCIDAD_MISIL_BASE = 60;
    private static final double ALTITUD_MIN_VUELO   = 1000;
    private static final double ALTITUD_MAX_VUELO   = 5000;

    private int id;
    private Direccion direccion;
    private double posicionX;
    private double altitud;
    private double velocidad;
    private double velocidadCaidaMisil;
    private boolean activo;

    public Dron(int id, double multiplicadorVelocidad) {
        this.id = id;
        this.velocidad           = VELOCIDAD_BASE * multiplicadorVelocidad;
        this.velocidadCaidaMisil = VELOCIDAD_MISIL_BASE * multiplicadorVelocidad;
        this.activo = false;
    }

    // Cada dron comienza su recorrido desde un extremo aleatorio de la pantalla.
    public void activarDron() {
        activo = true;
        if (Math.random() < 0.5) {
            direccion = Direccion.DERECHA;
            posicionX = POS_MIN;
        } else {
            direccion = Direccion.IZQUIERDA;
            posicionX = POS_MAX;
        }
        altitud = ALTITUD_MIN_VUELO + Math.random() * (ALTITUD_MAX_VUELO - ALTITUD_MIN_VUELO);
    }

    public void mover() {
        if (direccion == Direccion.DERECHA) {
            posicionX += velocidad;
        } else {
            posicionX -= velocidad;
        }
    }

    public boolean completoRecorrido() {
        if (direccion == Direccion.DERECHA) {
            return posicionX >= POS_MAX;
        }
        return posicionX <= POS_MIN;
    }

    public Misil lanzarMisil() {
        return new Misil(posicionX, altitud, velocidadCaidaMisil);
    }

    public void desactivar() {
        activo = false;
    }

    public boolean isActivo()    { return activo; }
    public int getId()           { return id; }
    public double getPosicionX() { return posicionX; }
    public double getAltitud()   { return altitud; }
}
