package skydefense;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Juego juego = new Juego();
        juego.iniciarJuego();

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("         SKY DEFENSE");
        System.out.println("==================================");
        mostrarControles();

        while (!juego.juegoTerminado()) {
            mostrarEstado(juego);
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

            procesarAccion(juego, accion);
            juego.actualizarJuego();
        }

        mostrarResultadoFinal(juego);
        scanner.close();
    }

    private static void procesarAccion(Juego juego, String accion) {
        ControladorJuego controlador = juego.getControlador();
        switch (accion) {
            case "a":
                controlador.moverAvion(Direccion.IZQUIERDA);
                break;
            case "d":
                controlador.moverAvion(Direccion.DERECHA);
                break;
            case "w":
                controlador.cambiarAltitud(true);
                break;
            case "s":
                controlador.cambiarAltitud(false);
                break;
            case "n":
                simularHastaNivel(juego);
                break;
            case "":
                // Enter vacio: avanza un turno sin mover el avion.
                break;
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

    // Corre ticks automaticamente hasta que se pasa de nivel o el juego termina.
    private static void simularHastaNivel(Juego juego) {
        int nivelAntes = juego.getNivelActual().getNumero();
        int ticks = 0;
        System.out.println("[Simulando turno hasta el siguiente nivel...]");
        while (!juego.juegoTerminado() && juego.getNivelActual().getNumero() == nivelAntes) {
            juego.actualizarJuego();
            ticks++;
        }
        System.out.println("[Simulacion completa en " + ticks + " ticks]");
    }

    private static void mostrarEstado(Juego juego) {
        System.out.println();
        System.out.println(juego.getNivelActual() + " | " + juego.getJugador());
        System.out.println(juego.getAvion());
        System.out.println("Drones activos: " + juego.getEscuadronActual().getActivos().size()
                + " | Misiles en el aire: " + juego.getControlador().cantidadMisilesActivos());
    }

    private static void mostrarResultadoFinal(Juego juego) {
        System.out.println();
        System.out.println("========== FIN DEL JUEGO ==========");
        if (juego.juegoTerminado()) {
            System.out.println("El avion fue derribado.");
        }
        System.out.println("Puntaje final: " + juego.getJugador().getPuntaje());
        System.out.println("Nivel alcanzado: " + juego.getNivelActual().getNumero());
        System.out.println("===================================");
    }
}
