export class Tv{
    private estaEncendido = false
    private volumenActual = 10

    encender() : void{
        if(this.estaEncendido){
            console.log("la tv esta encendida");
            return
        }
        console.log("encendiendo la tv");
        this.estaEncendido = true
    }

     apagar() : void{
        if(!this.estaEncendido){
            console.log("la tv esta apagada");
            return
        }
        console.log("apagando la tv");
        this.estaEncendido = false
    }
    cambiarVolumen(volumen : number) : void {
        if(this.estaEncendido){
            this.volumenActual = volumen
        }
    }
}