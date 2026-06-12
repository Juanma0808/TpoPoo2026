package skydefense;

public class Explosion {

    private double distanciaAlAvion;

    public Explosion(double distanciaAlAvion) {
        this.distanciaAlAvion = distanciaAlAvion;
    }

    // Daño (porcentaje de energia) segun la distancia al avion:
    //   > 150 m  -> sin daño
    //   80-150 m -> 20%
    //   20-80 m  -> 40%
    //   < 20 m   -> sin daño de energia (pierde una vida, ver hacePerderVida)
    public double calcularDano() {
        if (distanciaAlAvion < 20) {
            return 0;
        }
        if (distanciaAlAvion < 80) {
            return 40;
        }
        if (distanciaAlAvion <= 150) {
            return 20;
        }
        return 0;
    }

    // Puntaje segun la distancia al avion:
    //   > 150 m  -> 40 puntos
    //   80-150 m -> 20 puntos
    //   < 80 m   -> 0 puntos
    public int calcularPuntaje() {
        if (distanciaAlAvion > 150) {
            return 40;
        }
        if (distanciaAlAvion >= 80) {
            return 20;
        }
        return 0;
    }

    // A menos de 20 metros el jugador pierde una vida.
    public boolean hacePerderVida() {
        return distanciaAlAvion < 20;
    }

    public double getDistanciaAlAvion() { return distanciaAlAvion; }
}
