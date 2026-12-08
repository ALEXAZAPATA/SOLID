public class NivelVolcan extends Nivel {
    public NivelVolcan(){
        super("volcan supremo 3000");
    }

    public Enemigo crearEnemigo(){
        return new Dragon();
    }
}
