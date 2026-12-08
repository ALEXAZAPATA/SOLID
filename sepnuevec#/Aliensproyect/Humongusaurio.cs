

namespace Aliensproyect;

public class Humongusaurio : IAlien
{
    public virtual string Name => "humongusaurio";

    public virtual string Descripcion => "vaxasaurio | posee super fuerza ";

    public virtual void UsarHabilidad()
    {
        System.Console.WriteLine($"{Name} golpea el suelo y crea un terreno");

    }
}