public class Casa
{
    public Casa()
    {
        
    }

    public int Pisos{get; set;}

    public int Color {get; set;} ="sin definir";

    public int Material {get; set;} ="sin definir";

    public int TieneTecho {get; set;} 

    public int TipoTecho {get; set;} ="No tiene";

    public bool TieneGarage {get; set;} 
    
    public bool Jardin {get; set;} 

    public bool TieneAlberca {get; set;} 

    public void Mostrar()
    {
        Console.WriteLine("Mi casa tiene: ");
        Console.WriteLine("casa tiene {pisos} piso(s), es de color {color} ");
        Console.WriteLine("casa es de {Material}  ");
        Console.WriteLine("casa tiene {TieneTecho} y es de  {TipoTecho} ");
        Console.WriteLine("casa con garaje {TieneGaraje} ");
        Console.WriteLine("casa tiene jardin {Jardin} ");
        Console.WriteLine("casa tiene alberca {TieneAlberca} ");



    }
}