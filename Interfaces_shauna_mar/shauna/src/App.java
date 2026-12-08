public class App {
    public static void main(String[] args) throws Exception {
       DonRamon ramon = new DonRamon();
       DonaFlorinda florinda = new DonaFlorinda();
       Nono nono = new Nono();

       System.out.println("--LA VVENCINDAD--");
       ramon.darGolpe();

    try {
         ramon.cobrarRenta();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

   try {
         ramon.jugar();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }
   try {
         ramon.darGolpe();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

   try {
         ramon.llorar();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

        try {
         ramon.pagarRenta();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

   try {
         florinda.cobrarRenta();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

   try {
         florinda.jugar();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }
   try {
         florinda.darGolpe();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

   try {
         florinda.llorar();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

        try {
         florinda.pagarRenta();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

       nono.jugar();
       nono.llorar();

        try {
         nono.pagarRenta();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

     try {
         nono.cobrarRenta();
       } catch (UnsupportedOperationException e) {
        System.out.println(e.getLocalizedMessage());
       }

    }
}
