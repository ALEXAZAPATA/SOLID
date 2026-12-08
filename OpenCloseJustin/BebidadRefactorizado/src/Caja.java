public class Caja {

    public void cobrar(Bebida[] bebidas, Descuento descuento, double efectivo){
        double subtotal = 0;
        for (Bebida bebida : bebidas) {
            System.out.println(bebida.getEtiqueta() + "$ "+ bebida.calcularTotal());
            if(Bebida.requiereINE())
                 System.out.println("requiere Ine");
                subtotal += bebida.calcularTotal();
        }
        double total = descuento.aplicar(subtotal);
        if(efectivo< total){
            System.out.println("efectivo insuficiente");
            return;
        }

        System.out.println("subtotal ");
    }
    
}
