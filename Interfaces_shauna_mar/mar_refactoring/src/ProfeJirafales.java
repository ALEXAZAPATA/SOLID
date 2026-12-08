public class ProfeJirafales implements Educador, Habitantes {
      private String nombre = "profe jirafales";

      @Override
      public void imparttirClase() {
        System.out.println(nombre + " da ola clase");
        
      }

      @Override
      public void pagarLista() {
        System.out.println(nombre + ": pasa la lista");
      }

       @Override
      public void HacerCoraje() {
        System.out.println(nombre + ": tatata");
      }

      
       @Override
      public void intractuarConElChavo() {
        System.out.println(nombre + ": chavooo");
      }

    
}
