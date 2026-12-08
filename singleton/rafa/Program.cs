public class Program
{
    public static void Main()
    {
        InvalidProgramException almmacenGlobal = AlmacenCentral.Instanciaa;

        Inventario empleadoInventario = new Inventario(almmacenGlobal)
        venta empleadoVenta = new venta(almmacenGlobal);

        empleadoInventario.RegistrarProducto("coca",20.00,1.10);
        
        empleadoInventario.RegistrarProducto("coca",20.00,1.10);
        
        empleadoInventario.RegistrarProducto("coca",20.00,1.10);
        
        empleadoInventario.RegistrarProducto("coca",20.00,1.10);
    }
}