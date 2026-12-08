public class NivelBosque extends Nivel{

    public NivelBosque(){
        super("bosque embrujado");
    }

    @Override 
    public Enemigo crearEnemigo(){
        return new Lobo();
    }
}