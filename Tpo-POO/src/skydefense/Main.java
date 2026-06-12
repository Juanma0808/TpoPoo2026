package skydefense;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ControladorJuego controlador = new ControladorJuego();
        controlador.iniciarJuego();

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("         SKY DEFENSE");
        System.out.println("==================================");
        mostrarControles();

        while (!controlador.juegoTerminado()) {
            mostrarEstado(controlador);
            System.out.print("Accion: ");

            if (!scanner.hasNextLine()) {
                System.out.println("\nEntrada finalizada.");
                break;
            }

            String accion = scanner.nextLine().trim().toLowerCase();

            if (accion.equals("q")) {
                System.out.println("Saliste del juego.");
                break;
            }

            boolean simulo = accion.equals("n");
            procesarAccion(controlador, accion);

            // Solo avanzar un tick si no se simuló (evita doble actualización).
            if (!simulo) {
                controlador.actualizarJuego();
            }
        }

        mostrarResultadoFinal(controlador);
        scanner.close();
    }

    private static void procesarAccion(ControladorJuego controlador, String accion) {
        switch (accion) {
            case "a": controlador.moverAvion(Direccion.IZQUIERDA);  break;
            case "d": controlador.moverAvion(Direccion.DERECHA);    break;
            case "w": controlador.cambiarAltitud(true);             break;
            case "s": controlador.cambiarAltitud(false);            break;
            case "n": simularHastaNivel(controlador);               break;
            case "":  /* Enter: avanza sin mover */                 break;
            default:
                System.out.println("Accion no reconocida: '" + accion + "' (usa a/d/w/s/n/Enter/q)");
        }
    }

    private static void mostrarControles() {
        System.out.println("Controles:");
        System.out.println("  a = mover izquierda   d = mover derecha");
        System.out.println("  w = subir             s = bajar");
        System.out.println("  Enter = avanzar turno q = salir");
        System.out.println("  n = simular hasta el proximo nivel (modo prueba)");
        System.out.println("----------------------------------");
    }

    // Corre ticks automáticamente hasta que se pasa de nivel o el juego termina.
    private static void simularHastaNivel(ControladorJuego controlador) {
        int nivelAntes = controlador.getNivelActual().getNumero();
        int ticks = 0;
        System.out.println("[Simulando hasta el siguiente nivel...]");
        while (!controlador.juegoTerminado()
                && controlador.getNivelActual().getNumero() == nivelAntes) {
            controlador.actualizarJuego();
            ticks++;
        }
        System.out.println("[Simulacion completa en " + ticks + " ticks]");
    }

    private static void mostrarEstado(ControladorJuego controlador) {
        System.out.println();
        System.out.println(controlador.getNivelActual() + " | " + controlador.getJugador());
        System.out.println(controlador.getAvion());
        System.out.println("Drones activos: " + controlador.getEscuadronActual().getActivos().size()
                + " | Misiles en el aire: " + controlador.cantidadMisilesActivos());
    }

    private static void mostrarResultadoFinal(ControladorJuego controlador) {
        System.out.println();
        System.out.println("========== FIN DEL JUEGO ==========");
        if (controlador.juegoTerminado()) {
            System.out.println("El avion fue derribado.");
        }
        System.out.println("Puntaje final: " + controlador.getJugador().getPuntaje());
        System.out.println("Nivel alcanzado: " + controlador.getNivelActual().getNumero());
        System.out.println("===================================");
    }
}
