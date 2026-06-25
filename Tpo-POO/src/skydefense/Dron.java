package skydefense;

/**
 * Dron enemigo que atraviesa la pantalla a altitud fija y lanza misiles.
 * Hereda de UnidadVoladora. Depende de Direccion (enum) y crea Misil por dependencia.
 */
public class Dron extends UnidadVoladora {

    public static final double POS_MIN = 0;
    public static final double POS_MAX = 1000;
    private static final double VELOCIDAD_BASE       = 5.0;
    private static final double VELOCIDAD_MISIL_BASE = 60.0;
    private static final double ALTITUD_MIN_VUELO    = 1000;
    private static final double ALTITUD_MAX_VUELO    = 5000;
    private final int id;
    private Direccion direccion;
    private double    velocidadCaidaMisil;

    public Dron(int id, double multiplicadorDron, double multiplicadorMisil) {
        this.id                  = id;
        this.velocidad           = VELOCIDAD_BASE * multiplicadorDron;
        this.velocidadCaidaMisil = VELOCIDAD_MISIL_BASE * multiplicadorMisil;
        this.activo              = false;
    }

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

    @Override
    public void mover() {
        if (!activo) return;
        if (direccion == Direccion.DERECHA) {
            posicionX += velocidad;
        } else {
            posicionX -= velocidad;
        }
    }

    public boolean completoRecorrido() {
        if (direccion == Direccion.DERECHA) return posicionX >= POS_MAX;
        return posicionX <= POS_MIN;
    }

    public Misil lanzarMisil() {
        return new Misil(posicionX, altitud, velocidadCaidaMisil);
    }

    public void desactivar() { activo = false; }

    public int       getId()        { return id; }
    public Direccion getDireccion() { return direccion; }
}
