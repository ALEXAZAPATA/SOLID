public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        CuentaBancaria ahorro = new CuentaAhorro("CA-2773", 1000);
        CuentaBancaria corriente = new CuentaCorriente("CO-3Y47", 500,2000);
        CuentaBancaria credito = new CuentaCredito("co-4363", 263636, 77377, 4444, 033434);
    }
}
