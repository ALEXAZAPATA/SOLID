using System.Collections;

public class Program
{
    public static void Main()
    {
        Casa personalizada = new CasaBuilder()
        .ConAlberca()
        .ConColor("Azul")
        .ConTecho()
        .ConMatgerial()
        .Build();

          Casa personalizada = new CasaBuilder()
        .ConPisos(2)
        .ConColor("Amarillo")
        .ConTecho()
        .ConMatgerial()
        .Build();
     Directory director

    }
}