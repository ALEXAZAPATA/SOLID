export class ControlRemotoAvanzado extends ControlRemoto{
    mute() : void{
        if(this.dispositivo.estaEncendido){
            this.dispositivo.cambiarVolumen(0)
        }
    }
}