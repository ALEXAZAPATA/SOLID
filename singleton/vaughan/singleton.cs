using System;
using System.Collections.Generic;

public class producto
{
    public int codigo;

    public int cantidad;

    public producto(int codigo, int cantidad)
    {
        codigo =codigo;
        Cantidad = cantidad;
    }
}

public class AlmacenCentral
{
    public Lista<producto> Productos = new List<producto>();

    public AlmacenCentral(){}

    public static AlmacenCentral Instancia => new AlmacenCentral();

    public void RegistrarProducto(producto producto)
    {
        Productos.add(producto);
        Console.WriteLine($"Registrado: {producto.codigo}");
    }

    public vois VenderProducto(int codigo, int cantidad)
    {
        producto producto = producto.Find(producto.codigo )
    }
}