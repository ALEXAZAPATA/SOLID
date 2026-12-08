public class Refresco extends Bebida{
    public Refreco(String nombreBebiida, double precioBase){
        super(nombreBebiida, Etiqueta.CON_IVA, precioBasde);

    }
    @Override 
    public boolean requiereINE(){
        return false;
    }

    @Override 
    public double calcularTotal(){
        return getPrecioBase();
    }
     
    
}
