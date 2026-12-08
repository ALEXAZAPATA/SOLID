public class CuentaCorriente {
    private double limiteSobregiro;
    private double tasaInteres;

    public CuentaCorriente(String numeroCuenta, double saldoInicial){
        super(numeroCuenta, saldoInicial);
        if(limiteSobregiro <  0){
            throw new IllegalAccessException("el limite de sobregiro no debe ser menor a 0");

        }

        this.limiteSobregiro = limiteSobregiro;
        this.tasaInteres = 0.02;
    }

    @Override 
    public void retirar(double cantidad){
        validarCantidad(cantidad);
        if(cantidad > saldo + limiteSobregiro){
            throw new IllegalAccessException("la operacion excede aal limite");
        }
        salfo -= cantidad;
    }
    @Override 
    public double calcularIntereses(double cantidad){
        if(saldo < 0){
            limiteSobregiro = Math.abs(saldo);

            return limiteSobregiro * tasaInteres;
        }
        return  0;
    }
    @Override 
    public double ConsultarSobregiroUtilizado(){
        if(saldo < 0 ){
            return Math.abs(saldo);
        }
        return 0;
    }
    
}
