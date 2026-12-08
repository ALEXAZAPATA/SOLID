using System;
using System.Collections.Generic;
using System.Text;

namespace Aliensproyect;

    public class CuatroBrazos : IAlien {

    public virtual string Name => "cuatro brazos";

    public virtual string Descripcion => "Tetramand | Posee super fuerza , piel blindada y cuatro razos";

    public virtual void UsarHabilidad()
    {
        System.Console.WriteLine($"{Name} ataca con aplauso sonico");
    }



}