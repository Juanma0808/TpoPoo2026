package skydefense;

import java.util.ArrayList;
import java.util.List;

public class Escuadron {

    // Nunca puede haber mas de 4 drones activos simultaneamente.
    public static final int MAX_ACTIVOS = 4;

    private List<Dron> pendientes;
    private List<Dron> activos;

    public Escuadron(int cantidadDrones, double multiplicadorVelocidad) {
        pendientes = new ArrayList<>();
        activos    = new ArrayList<>();
        for (int i = 0; i < cantidadDrones; i++) {
            pendientes.add(new Dron(i + 1, multiplicadorVelocidad));
        }
    }

    // Activa drones pendientes hasta tener 4 activos.
    public void desplegarDrones() {
        while (activos.size() < MAX_ACTIVOS && !pendientes.isEmpty()) {
            Dron dron = pendientes.remove(0);
            dron.activarDron();
            activos.add(dron);
        }
    }

    // Quita los drones que ya cruzaron la pantalla y despliega los siguientes.
    public void actualizar() {
        List<Dron> siguenActivos = new ArrayList<>();
        for (Dron dron : activos) {
            if (dron.completoRecorrido()) {
                dron.desactivar();
            } else {
                siguenActivos.add(dron);
            }
        }
        activos = siguenActivos;
        desplegarDrones();
    }

    // El escuadron termina cuando todos los drones cruzaron la pantalla.
    public boolean escuadronCompletado() {
        return pendientes.isEmpty() && activos.isEmpty();
    }

    public List<Dron> getActivos() { return activos; }
}
