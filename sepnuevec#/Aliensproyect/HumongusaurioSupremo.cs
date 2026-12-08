using System;
using System.Collections.Generic;
using System.Text;

namespace Aliensproyect;
 public class HumongusaurioSupremo : Humongusaurio {

    public override string Name => "Humongusaurio supremo";

    public override void UsarHabilidad()
    {
        base.UsarHabilidad();
        System.Console.WriteLine($"{Name} lanza misiles de sus brazos ");
    }
}
