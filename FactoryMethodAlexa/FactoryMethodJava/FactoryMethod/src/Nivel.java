public abstract class Nivel {
    protected String nombre;

    public Nivel(String nombre) {
        this.nombre = nombre;
    }

    // factory method
    public abstract Enemigo crearEnemigo();

    public void jugar() {
        Enemigo enemigo = crearEnemigo();
        int vidaJugador = 100;
        int danoJugador = 15;
        int turno = 1;

        System.out.println("\n=== " + nombre + " ===");
        System.out.println("Aparece un " + enemigo.getNombre() + " con " + enemigo.getVida() + " de vida");

        while (enemigo.estaVivo() && vidaJugador > 0) {
            System.out.println("\nTurno " + turno);

            enemigo.recibirDano(danoJugador);
            System.out.println("Atacas al " + enemigo.getNombre() + " (le quedan " + enemigo.getVida() + ")");

            if (enemigo.estaVivo()) {
                enemigo.atacar();
                vidaJugador -= enemigo.getAtaque();
                System.out.println("Tu vida: " + vidaJugador);
            }

            turno++;
        }

        if (vidaJugador > 0) {
            System.out.println("\nGanaste el nivel!");
        } else {
            System.out.println("\nPerdiste, el " + enemigo.getNombre() + " te derroto");
        }
    }
}
