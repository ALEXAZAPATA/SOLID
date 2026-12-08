public class DonRamon implements Inquilino, Habitantes, Educador{
    private String nombre = "don ramon";

    @Override
    public void pagarRenta() {
        System.out.println(nombre + " : va a pagar un dia ");
        
    }

    @Override
    public void intractuarConElChavo() {
         System.out.println(nombre + " :le pega al chavo");
    }

    @Override
    public void HacerCoraje() {
        System.out.println(nombre + " :hace coraje");
        
    }

    @Override
    public void imparttirClase() {
         System.out.println(nombre + " :dio clases ");
        
    }

    @Override
    public void pagarLista() {
         System.out.println(nombre + " :no pasa lista");
        
    }


    
}
