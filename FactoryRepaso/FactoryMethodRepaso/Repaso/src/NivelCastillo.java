public class NivelCastillo extends Nivel{
    public NivelCastillo(){
        super("Castillo maldito");
    }

    public Enemigo crearEnemigo(){
        return new Esqueleto();
    }
    
}
