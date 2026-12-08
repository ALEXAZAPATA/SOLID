namespace Aliensproyect.Nucleo;

public class GestorDeAliens
{
    private List<(string nombre, Func<IAlien> Crear,bool Desbloqueado)> catalogo = new (){
        ("Fuego", () => new Fuego(), true),
        ("Humongusaurio", ()=> new HumongusaurioSupremo(), true),
        ("Cuatro brazos", () => new CuatroBrazos(), true)
    };

    private readonly List<string Name, Fun<IAlien> Crear)> _escanearADN = new (){
        _escanearADN = new();
    };

    private readonly Dictionary<Type, Func<IAlien> _supremos = new(AppDomain)
}