using System.Reflection;
using System.Runtime.CompilerServices;

public class SistemaSeguridad
{
    private Camara camara;
    private SensorTemperatura sensor;

    private Alarma alarma;

    public SistemaSeguridad()
    {
        camara = new Camara();
        sensor = new SensorTemperatura();
        alarma = new Alarma();


    }

    public void ActivarSistema()
    {
        System.Console.WriteLine("activando el sistema de seguridad");
        camara.encender();
        sensor.iniciar();
        alarma.habilitar();
        
    }
}