public enum Etiqueta {

    SIN_IVA("(libre de impuestos)"),
    CON_IVA("(IVA INCLUIDO)"),
    CON_IEPS("(IVA + IEPS incluidos)");

    private final String descripcion;

    Etiqueta(String descripcion){
        this.descripcion = descripcion;
    }
    
}
