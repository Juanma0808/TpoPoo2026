package skydefense;

// Tests del negocio para la Fase C.
// No usa frameworks externos: se ejecuta como un main con chequeos simples.
public class TestJuego {

    private static int pasados = 0;
    private static int fallidos = 0;

    public static void main(String[] args) {
        System.out.println("===== TESTS SKY DEFENSE =====");

        testAvionLimitesAltitud();
        testAvionLimitesPosicion();
        testAvionEnergiaNoNegativa();
        testExplosionDanioYPuntaje();
        testJugadorVidaExtra();
        testJugadorNoQuedaConVidasNegativas();
        testNivelIncremento15Porciento();
        testMisilDetonacionEnRango();
        testEscuadronMaximo4Activos();
        testAvanzarNivelSuma300();

        resumen();
    }

    // El avion no puede pasar de 5000 ni bajar de 1000 metros.
    private static void testAvionLimitesAltitud() {
        Avion avion = new Avion();
        for (int i = 0; i < 50; i++) {
            avion.subir();
        }
        chequear("Altitud maxima 5000", avion.getAltitud() == Avion.ALTITUD_MAX);

        for (int i = 0; i < 200; i++) {
            avion.bajar();
        }
        chequear("Altitud minima 1000 (no negativa)", avion.getAltitud() == Avion.ALTITUD_MIN);
    }

    // El avion no puede salirse de la pantalla.
    private static void testAvionLimitesPosicion() {
        Avion avion = new Avion();
        for (int i = 0; i < 100; i++) {
            avion.moverIzquierda();
        }
        chequear("Posicion no menor a 0", avion.getPosicionX() == Avion.POS_MIN);

        for (int i = 0; i < 100; i++) {
            avion.moverDerecha();
        }
        chequear("Posicion no mayor a 1000", avion.getPosicionX() == Avion.POS_MAX);
    }

    // La energia no puede quedar negativa.
    private static void testAvionEnergiaNoNegativa() {
        Avion avion = new Avion();
        avion.recibirDano(200);
        chequear("Energia no negativa", avion.getEnergia() == 0);
        chequear("Avion destruido con energia 0", avion.estaDestruido());
    }

    // Daño y puntaje segun cada rango de distancia.
    private static void testExplosionDanioYPuntaje() {
        Explosion lejos = new Explosion(200);
        chequear("Distancia 200 -> 40 puntos", lejos.calcularPuntaje() == 40);
        chequear("Distancia 200 -> sin daño", lejos.calcularDano() == 0);
        chequear("Distancia 200 -> no pierde vida", !lejos.hacePerderVida());

        Explosion media = new Explosion(100);
        chequear("Distancia 100 -> 20 puntos", media.calcularPuntaje() == 20);
        chequear("Distancia 100 -> 20% daño", media.calcularDano() == 20);

        Explosion cerca = new Explosion(50);
        chequear("Distancia 50 -> 0 puntos", cerca.calcularPuntaje() == 0);
        chequear("Distancia 50 -> 40% daño", cerca.calcularDano() == 40);

        Explosion muyCerca = new Explosion(10);
        chequear("Distancia 10 -> pierde vida", muyCerca.hacePerderVida());
    }

    // Al alcanzar 1000 puntos gana una vida extra.
    private static void testJugadorVidaExtra() {
        Jugador jugador = new Jugador();
        int vidasIniciales = jugador.getVidas();
        jugador.sumarPuntos(1000);
        chequear("Vida extra al llegar a 1000", jugador.getVidas() == vidasIniciales + 1);

        jugador.sumarPuntos(1000);
        chequear("Otra vida extra al llegar a 2000", jugador.getVidas() == vidasIniciales + 2);
    }

    // Las vidas nunca quedan negativas.
    private static void testJugadorNoQuedaConVidasNegativas() {
        Jugador jugador = new Jugador();
        for (int i = 0; i < 10; i++) {
            jugador.perderVida();
        }
        chequear("Vidas no negativas", jugador.getVidas() == 0);
        chequear("Jugador no esta vivo", !jugador.estaVivo());
    }

    // Cada nivel incrementa las velocidades un 15%.
    private static void testNivelIncremento15Porciento() {
        Nivel nivel = new Nivel();
        double antes = nivel.getMultiplicadorVelocidad();
        nivel.incrementarDificultad();
        double esperado = antes * 1.15;
        chequear("Multiplicador +15%", Math.abs(nivel.getMultiplicadorVelocidad() - esperado) < 0.0001);
        chequear("Numero de nivel sube a 2", nivel.getNumero() == 2);
    }

    // La altitud de detonacion siempre cae entre 1200 y 4500.
    private static void testMisilDetonacionEnRango() {
        boolean enRango = true;
        for (int i = 0; i < 1000; i++) {
            Misil misil = new Misil(500, 5000, 60);
            double det = misil.getAltitudDetonacion();
            if (det < Misil.DETONACION_MIN || det > Misil.DETONACION_MAX) {
                enRango = false;
            }
        }
        chequear("Detonacion siempre entre 1200 y 4500", enRango);
    }

    // Nunca puede haber mas de 4 drones activos.
    private static void testEscuadronMaximo4Activos() {
        Escuadron escuadron = new Escuadron(10, 1.0);
        escuadron.desplegarDrones();
        chequear("Maximo 4 drones activos", escuadron.getActivos().size() == Escuadron.MAX_ACTIVOS);
    }

    // Avanzar de nivel otorga 300 puntos y sube el numero de nivel.
    private static void testAvanzarNivelSuma300() {
        Juego juego = new Juego();
        juego.iniciarJuego();
        int puntajeAntes = juego.getJugador().getPuntaje();
        juego.avanzarNivel();
        chequear("Avanzar nivel suma 300 puntos",
                juego.getJugador().getPuntaje() == puntajeAntes + 300);
        chequear("Avanzar nivel sube a nivel 2", juego.getNivelActual().getNumero() == 2);
    }

    // ---- utilidades de test ----

    private static void chequear(String nombre, boolean condicion) {
        if (condicion) {
            pasados++;
            System.out.println("[OK]    " + nombre);
        } else {
            fallidos++;
            System.out.println("[FALLO] " + nombre);
        }
    }

    private static void resumen() {
        System.out.println("=============================");
        System.out.println("Pasados: " + pasados + " | Fallidos: " + fallidos);
        if (fallidos == 0) {
            System.out.println("TODOS LOS TESTS PASARON");
        }
    }
}
