public class Lobo extends Enemigo {
    
    public Lobo(){
        super("Lobo", 200, 50);
    }

    @Override 
    public void atacar(){
        System.out.println(" el lobo te ataca y te quita " +ataque+ " puntos de vida");

    }
    
}
