public class NivelBosque extends Nivel{
    public NivelBosque(){
        super("Bosque embrujado");
    }

    public Enemigo crearEnemigo(){
        return new Lobo();
    }
    
}
