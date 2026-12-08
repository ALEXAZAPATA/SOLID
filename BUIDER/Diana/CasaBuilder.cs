public class CasaBuilder : IcasaBuilder
{
    private Casa_casa = new Casa();

    public ICasaBuilder ConPisos(int Pisos)
    {
        _casa.Pisos = Pisos;
        return this;
    }

    public ICasaBuilder ConColor(string Color)
    {
        _casa.Color = Color;
        return this;
    }

    public ICasaBuilder ConMaterial()
    {
        _casa.Material = ConMaterial;
        return this;
    }

    public ICasaBuilder ConTecho();

    public ICasaBuilder ConGarage();

    public ICasaBuilder ConJardin();

    public ICasaBuilder ConAlberca();
}