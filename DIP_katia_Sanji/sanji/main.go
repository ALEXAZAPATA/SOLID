package main

import "fmt"

func main() {
	fmt.Printf("==== Entorno Real =====")

	PasarelaPago := &AdaptadorMercadoPago{TokenAccess: "12345"}
	emisorReal := &AdaptadorTwilio{IdentificadorCuneta: "t566788"}

	servicioReal := NuevoServicioPago(pasarelaReal, emisorReal)
	_= servicioReal.ProcesarPago("changotremendo@gmail.com", 1500)

	fmt.Printf(" ===== entorno de pruebas ======")

	pasarelaMock := &simuladorPasarela(DebeFallar: false)
	emisorMock := &simuladorEmisor{}

	servicioMock := NuevoServicioPago(pasarelaMock, emisorMock)
	_= sservicioMock.ProcesadorPago("tilintravieso@gmail.com")

}
