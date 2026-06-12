package skydefense;

/**
 * Explosión generada cuando un Misil detona.
 * El daño y el puntaje dependen de la distancia al avión en el momento de la detonación.
 */
public class Explosion {

    private final double distanciaAlAvion;

    public Explosion(double distanciaAlAvion) {
        this.distanciaAlAvion = distanciaAlAvion;
    }

    public double calcularDano() {
        if (distanciaAlAvion < 20)   return -1.0;
        if (distanciaAlAvion < 80)   return 0.40;
        if (distanciaAlAvion <= 150) return 0.20;
        return 0.0;
    }

    public int calcularPuntaje() {
        if (distanciaAlAvion > 150) return 40;
        if (distanciaAlAvion >= 80) return 20;
        return 0;
    }

    public double getDistanciaAlAvion() { return distanciaAlAvion; }
}
