public class Dragon  extends Enemigo{
   public Dragon(){
    super("Dragon", 200, 100);
   }    

   public void atacar(){
    System.out.println("El dragon te ataca y te quita " +ataque+ " puntos  de vida");
   }
}
