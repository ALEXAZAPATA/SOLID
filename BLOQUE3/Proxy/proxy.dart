abstract class IReporte {
  void mostrar();

}

class ReporteVentas implements IReporte{
 
  @override
 void mostrar(){
  print('ventas del dia : ');
 }
  
}

class ProxyReporte implements IReporte{
  final ReporteVentas _reporte = ReporteVentas();
  final bool esAdministrador;

  ProxyReporte(this.esAdministrador);

  @override
  void mostrar(){
    if(esAdministrador){
      _reporte.mostrar();
    }else{
      print('acceso denegado por falta de permisos');
    }
  }
}

void main(){
  print('acceso al administrador');
  IReporte accesoAdmin = new ProxyReporte(true);

  final ReporteUsuario = new ProxyReporte(false);
  accesoCajero.mostrar();
}