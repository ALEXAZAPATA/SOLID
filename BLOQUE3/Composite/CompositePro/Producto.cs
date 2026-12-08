public class Producto : IComponente
{
    private readonly decimal _price;
    public string  Name {get;}
    
    public Producto(String name, decimal price)
    {
        Name = name;
        _price = price;

    }

    public decimal CalcularPrice() => _price;
    public void Display(int indent)
    {
        System.Console.WriteLine(new string('-', indent)+ $"{Name} (${_price})");
    }
}