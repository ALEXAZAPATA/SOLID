public class NivelCastillo extends Nivel{
    public NivelCastillo(){
        super("castillo fantasma");

    }

    public Enemigo crearEnemigo(){
        return new Esqueleto();
    }
    
}
