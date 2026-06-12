package skydefense;

public class Nivel {

    // Cada nuevo nivel incrementa las velocidades un 15%.
    public static final double FACTOR_INCREMENTO = 1.15;

    private int numero;
    private double multiplicadorVelocidad;
    private double frecuenciaDisparo;

    public Nivel() {
        numero = 1;
        multiplicadorVelocidad = 1.0;
        frecuenciaDisparo = 1.0;
    }

    public void incrementarDificultad() {
        numero++;
        multiplicadorVelocidad *= FACTOR_INCREMENTO;
        frecuenciaDisparo *= FACTOR_INCREMENTO;
    }

    public int getNumero()                    { return numero; }
    public double getMultiplicadorVelocidad() { return multiplicadorVelocidad; }
    public double getFrecuenciaDisparo()      { return frecuenciaDisparo; }

    @Override
    public String toString() {
        return "Nivel: " + numero;
    }
}
