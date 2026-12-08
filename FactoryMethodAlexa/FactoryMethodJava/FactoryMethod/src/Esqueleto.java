public class Esqueleto extends Enemigo {

    public Esqueleto() {
        super("Esqueleto", 45, 8);
    }

    @Override
    public void atacar() {
        System.out.println("El esqueleto te golpea con su espada y te quita " + ataque + " de vida");
    }
}
