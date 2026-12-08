using System;
using System.Collections.Generic;
using System.Text;

public class Fuego: IAlien
{
    public virtual string Name => "Fuego";
    public virtual string Descripion => "pyronita | ser compuesto por plama y rocas";

    public virtual void UsarHabilidad()
    {
        System.Console.WriteLine($"{Name}lanzaa una fairvol");
    }
}
