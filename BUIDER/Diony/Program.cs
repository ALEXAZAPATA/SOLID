using System;

public class Casa
{
    public int pisos { get; set;}
    public string color { get; set;}
    public bool tieneTecho { get; set;}
    public bool tieneGarage { get; set;}
    public bool tieneAlberca { get; set;}
    public bool tieneJardin { get; set;}

    public Casa (int pisos)
    :this(pisos, "Blanco"){}

     public Casa (int pisos, string color)
    :this(pisos,color,true){}

     public Casa (int pisos, string color, bool techo)
    :this(pisos, color, techo, false){}

    public Casa (int pisos, string color, bool techo, bool garage )
    :this(pisos, color, techo, false){}

    public Casa (int pisos, string color, bool techo, bool garage, bool alberca )
    :this(pisos, color, techo, garage, alberca, false){}

    public decimal CalcularCosto()
    {
        decimal costo = 5000m * pisos;
        if(tieneTecho) costo += 10000m;
        if(tieneGarage) costo += 40000m;
        if(tieneAlberca) costo += 11000;
        if(tieneJardin) costo += 13000m;

        return costo;
    }

    public void Mostar()
    {
        System.Console.WriteLine($"casa con {Pisos} pisos | Color {Color}");
        System.Console.WriteLine($"Techo {TieneTecho} | Garage {tieneGarage} | Alberca: {tieneAlberca}");
        System.Console.WriteLine($"Costo {CalcularCosto():C} ");


    }

    public class CasaConAlberca: Casa



    
}