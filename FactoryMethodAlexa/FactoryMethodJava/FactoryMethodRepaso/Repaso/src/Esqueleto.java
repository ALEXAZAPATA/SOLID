public class Esqueleto extends Enemigo {
    public Esqueleto(){
        super("Essqueleto", 180, 80);
    }

    @Override 

    public void atacar(){
        System.out.println("el esqueleto te ataca y te quita " +ataque+ " puntos de vida");
    }
    
}
