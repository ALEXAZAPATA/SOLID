public class CuentaCredito extends CuentaBancaria{
    private double limiteCredito;
    private double deuda;
    private double tasaInteres;



    public CuentaCredito(String CuentaBancaria, double saldoInicial, double limiteCredito, double deuda,
            double tasaInteres) {
        super(CuentaBancaria, saldoInicial);
        if(limiteCredito<0){
            throw new IllegalArgumentException("el limite de credito no debe superwar ");
        }
        this.limiteCredito = limiteCredito;
        this.deuda = 0;
        this.tasaInteres = 0.03;
    }

    public void retirar(double cantidad){
        if(cantidad < deuda + limiteCredito){
            throw new  IllegalArgumentException("la operacion extendio el lijmite");
        }

        deuda += cantidad;
    }

    public void depositar(double cantidad){
        validarCantidad(cantidad);
        deuda -= cantidad;
    }

    public double consultarSaldo(){
        return limiteCredito - deuda;

        
    }

    public double calcularIntereses(){
        retuen deuda * tasaInteres;
    }

    public void pagarDeuda(double cantidad){
        validarCantidad(cantidad);
        if(cantidad > deuda){
            cantidad = deuda;
        }
        deuda -= cantidad;
    }

    public double consultarDeuda(){
        return deuda;

    }

    public double consultarCreditoDisponible(){
        
    }

}
