public class DonaFlorinda implements AccionesPersonaje{

    private final String nombre = "Doña florinda";

    @Override 
    public void darGolpe(){
        System.out.println(nombre+": le da un cachetaddon a don ramon");
    }

    @Override
    public void cobrarRenta() {
      throw new UnsupportedOperationException(nombre+": no es dueño de la vecindad ");
        
    }

    @Override
    public void jugar() {
         throw new UnsupportedOperationException(nombre+": no juega nada ");
        
    }

    @Override
    public void llorar() {
        throw new UnsupportedOperationException(nombre+": no llora uwu ");
        
    }

    @Override
    public void pagarRenta() {
          System.out.println(nombre+": paga la renta");
        
    }


    
}
