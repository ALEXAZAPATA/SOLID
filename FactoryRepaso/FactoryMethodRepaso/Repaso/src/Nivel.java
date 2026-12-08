public abstract class Nivel{
    protected String nombre;

    public Nivel(String nombre){
        this.nombre = nombre;
    }

    public abstract Enemigo crearEnemigo();

    public void jugar(){
        Enemigo enemigo = crearEnemigo();
        int vidaJugador = 250;
        int danoJugador = 60;
        int turno = 1;

        System.out.println("==="+nombre+"===");
        System.out.println("aparece un " +enemigo.getNombre()+ " con " +enemigo.getVida() + " puntos de vida");

        while (enemigo.estaVivo() && vidaJugador > 0) {
            System.out.println("turno: "+turno);

            enemigo.recibirDano(danoJugador);
            System.out.println("le haz hecho daño al " +enemigo.getNombre() + " le quedan " +enemigo.getVida() +" puntos");

            if (enemigo.estaVivo()) {
                enemigo.atacar();
                vidaJugador -= enemigo.getAtaque();
                System.out.println("te atacaron!!! te quedan "+vidaJugador+ " puntos");
                
            }
            turno++;
            
        }if (vidaJugador > 0) {
            System.out.println("GANASTE!!!!");
            
        }else{
            System.out.println("perdiste pipipiip");
        }
    }
}