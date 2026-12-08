public class Nono implements AccionesPersonaje {
     private final String nombre = "Ñoño";

    @Override 
    public void darGolpe(){
         throw new UnsupportedOperationException(nombre+"no golpea por menso ");
    }

    @Override
    public void cobrarRenta() {
      throw new UnsupportedOperationException(nombre+"es niño, no cobra ");
        
    }

    @Override
    public void jugar() {
         System.out.println(nombre+" si llora");
    }

    @Override
    public void llorar() {
        throw new UnsupportedOperationException(nombre+"no llora ");
        
    }

    @Override
    public void pagarRenta() {
           throw new UnsupportedOperationException(nombre+"no paga renta , es un niño ");
        
    }

}
