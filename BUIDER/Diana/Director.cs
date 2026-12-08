using System.Collections;
using System.Runtime.CompilerServices;

public class Director
{
    private readonly ICasaBuilder_builder;

    public Director(ICasabuilder _builder)
    {
        this_builder = _builder;
    }

    public Casa ConstruirCasaDeLujo()
    {
        return builder
        .ConPisos(4)
        .ConColor("Blanco Ostion")
        .ConTecho()
        .ConGarage()
        .ConGarage()
        .ConJardin()
        .ConAlberca()
        .Build()
    }
}