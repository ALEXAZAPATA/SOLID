public class Volcan extends Nivel {
    public Volcan(){
        super("volcan infernal");
    }

    public Enemigo crearEnemigo(){
        return new Dragon();
    }
    
}
