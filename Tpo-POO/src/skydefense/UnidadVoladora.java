package skydefense;

/**
 * Clase abstracta que representa cualquier unidad que vuela en el juego.
 * Contiene los atributos comunes a Avion, Dron y Misil.
 */
public abstract class UnidadVoladora {

    protected double  altitud;
    protected double  posicionX;
    protected double  velocidad;
    protected boolean activo;

    /** Mueve la unidad según su lógica propia. */
    public abstract void mover();

    public double  getAltitud()   { return altitud; }
    public double  getPosicionX() { return posicionX; }
    public double  getVelocidad() { return velocidad; }
    public boolean isActivo()     { return activo; }
}
