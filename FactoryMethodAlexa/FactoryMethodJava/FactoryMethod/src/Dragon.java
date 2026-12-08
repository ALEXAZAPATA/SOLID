public class Dragon extends Enemigo {

    public Dragon() {
        super("Dragon", 120, 20);
    }

    @Override
    public void atacar() {
        System.out.println("El dragon escupe fuego y te quita " + ataque + " de vida");
    }
}
