public class CuentaBancaria {
    private String numeroCuenta;
    protected double saldo;

    public CuentaBancaria(String CuentaBancaria, double saldoInicial){
        this.saldo = saldoInicial;

    }

    public void depositar(double cantidad){
        validarCantidad(cantidad);
        saldo += cantidad;
    }

    public abstract void retirar(double cantidad){
        validarCantidad(cantidad);
        saldo -= cantidad;
    }

    public double consultarSaldo(){
        return numeroCuenta;
    }

    public abstract double calcularIntereses();
        public void pagarDeuda(double cantidad){
    } 

    public void validarCantidad(double cantidad){
        if(cantidad < 0){
            throw new IllegalAccessException("la cantidad no puede ser menor a 0");
        }
    }
}
