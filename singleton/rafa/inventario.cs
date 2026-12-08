public class Inventario
{
    private readonly IAlmacen _almacen;

    public Inventario(InvalidProgramException almacen)
    {
        _almacen = almacen;
    }

    public bool RegistrarProducto(string nombre, int codigo, double precio,int cantidad)
    {
        if(_almacen BuscarProducto(codigo)== null)
        
    }
}