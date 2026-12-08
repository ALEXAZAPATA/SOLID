public abstract class Nivel {
    protected String nombre;

    public Nivel(String nombre){
        this.nombre = nombre;
    }

    public abstract Enemigo crearEnemigo();

    public void jugar(){

        Enemigo enemigo = crearEnemigo();
        int vidaJugador = 200;
        int danoJugador = 30;
        int turno = 1;

        System.out.println("\n==="+nombre+"====");
        System.out.println("aparece un " +enemigo.getNombre()+ " y tiene " +enemigo.getVida() + " puntos de vida");

        while (enemigo.estaVivo() && vidaJugador > 0) {
            System.out.println("turno " + turno);

            enemigo.recibirDano(danoJugador);
            System.out.println("aparece un  "+ enemigo.getNombre()+ "y le quedan " +enemigo.getVida()+ "puntos de vida");

            if (enemigo.estaVivo()) {
                enemigo.atacar();
                vidaJugador -= enemigo.getAtaque();
                System.out.println("te quedan: "+vidaJugador+ " puntos de vida");
                
            }

            turno++;

        } 
        if (vidaJugador > 0) {
            System.out.println("ganaste!!!");
            
        }else{
            System.out.println("perdiste");
        }
    }
    
}
