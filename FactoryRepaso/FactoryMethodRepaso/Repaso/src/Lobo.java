public class Lobo extends Enemigo{
    public Lobo(){
        super("Lobo", 100, 50);
    }
@Override 
  public void atacar(){
    System.out.println("El lobo te ataca y te quita " +ataque+ " puntos de vida " );

  }
}