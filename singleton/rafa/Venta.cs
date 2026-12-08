public class Venta
{
    private readonly (IAlmacen _almacen){
        _almacen = almacen;
    }

    private void CobrarProducto(int codigo, int cantidad)
    {
        CobrarProducto venta = _almacen BuscarProducto(codigo);
        if (venta == null) return false;
        double total = venta Precio
    }
}