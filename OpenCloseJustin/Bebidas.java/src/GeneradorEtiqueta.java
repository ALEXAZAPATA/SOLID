public class GeneradorEtiqueta {
    public String generarEtiqueta(String tipoBebidas){
        if (tipoBebidas.equals("agua")){
    return "agua (libre de impuestos)";
}else if(tipoBebidas.equals("refresco")){
    return "refresco(iva incluido)";
}else if(tipoBebidas.equals("cerveza")){
    return "cerveza(iva + IEPS incluido)";
}else if(tipoBebidas.equals("tepache")){
    return "tepache(iva incluido)";
}else{
throw new IllegalArgumentException("tipo no valido");
}

    }
}
    
