public class DonRamon implements AccionesPersonaje{

    private final String nombre = "Don Ramon";

    @Override 
    public void darGolpe(){
        System.out.println(nombre+"toma");
    }

    @Override
    public void cobrarRenta() {
      throw new UnsupportedOperationException(nombre+"no es dueño de la vecindad ");
        
    }

    @Override
    public void jugar() {
         throw new UnsupportedOperationException(nombre+"no juega nada ");
        
    }

    @Override
    public void llorar() {
        throw new UnsupportedOperationException(nombre+"no llora ");
        
    }

    @Override
    public void pagarRenta() {
          System.out.println(nombre+"nunca paga renta");
        
    }


    
}
