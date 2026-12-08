public class Dragon extends Enemigo{

    public Dragon(){
        super("Dragon", 500, 100);
    }

    public void atacar(){
        System.out.println(" el dragon te ataca y te quita " +ataque+ " puntos de vida");
    }
    
}
