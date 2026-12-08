public class Caja {
    public double calcularPrecio(String tipoBebidas, double precioBebida){
if (tipoBebidas.equals("agua")){
    return precioBebida;
}else if(tipoBebidas.equals("refresco")){
    return precioBebida * 1.16;
}else if(tipoBebidas.equals("cerveza")){
    return precioBebida * 1.16 * 1.25;
}else if(tipoBebidas.equals("tepache")){
    return precioBebida * 1.16;
}
return precioBebida;
    }
}