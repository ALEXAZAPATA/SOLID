public class App {
    public static void main(String[] args) throws Exception {
        Caja caja = new Caja();
        VerificadorEdad edad = new VerificadorEdad();
        GeneradorEtiqueta etiqueta = new  GeneradorEtiqueta();
        CalculadoraDescuento descuento = new CalculadoraDescuento();

        String[] bebidas = {"agua", "refresco", "cerveza","tepache"};
        double subtotal = 0;

        for (String bebida : bebidas){
            double precioBebida = caja.calcularPrecio(bebida, 25);
            System.out.println(
                etiqueta.generarEtiqueta(bebida) + " -> $" + precioBebida + "| requiere INE: "+ edad.requiereIne() );
        }
    }
}
