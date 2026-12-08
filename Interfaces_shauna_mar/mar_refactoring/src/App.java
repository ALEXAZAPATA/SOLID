import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Nono nono = new Nono();
        DonRamon ramon = new DonRamon();
        ProfeJirafales jirafales = new ProfeJirafales();

        List<Educador> educadores = List.of(jirafales, ramon);
        for(Educador e: educadores){
            e.imparttirClase();
            e.pagarLista();
            e.HacerCoraje();
        }
      List<Inquilino> inquilinos = List.of(ramon);
      for(Inquilino e: inquilinos){
        e.pagarRenta();
      }

       List<Habitantes> habitantes = List.of(ramon, jirafales);
       for(Habitantes e: habitantes){
        e.intractuarConElChavo();
       }

         List<Nino> ninos = List.of(nono);
         for(Nino e: ninos){
            e.cantar();
            e.llorar();
         }

    }
}
