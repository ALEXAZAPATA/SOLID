package main

import "fmt"

type ClienteStripe struct {
	ClaveApi string
}

func (s *ClienteStripe) CobrarTarjeta(monto float64) bool {
	fmt.Printf("[API STRIPE] Enviando $%. 2f con la clave %s \n", monto, s.ClaveApi)
	return true
}

type NotificadorSengrid struct {
	CorreoRemitente string
}

func (n *NotificadorSengrid) EnviarReciboCorreo(monto float64, correo string) {
	fmt.Printf("[API SENGRID] Enviando desde %s a %s la cantidad de %.2f \n", n.CorreoRemitente, correo, monto)
}

type ServicioPago struct {
	ClienteStripe *ClienteStripe
	notificador   *NotificadorSengrid
}

func NuevoServicioPago() *ServicioPago {
	return &ServicioPago{
		ClienteStripe: &ClienteStripe{ClaveApi: "1"},
		notificador:   &NotificadorSengrid{CorreoRemitente: "magdielito.com@gmail.com"},
	}
}

func (s *ServicioPago) ProcesadorPago(monto float64, correo string) {
	if s.ClienteStripe.CobrarTarjeta(monto) {
		s.notificador.EnviarReciboCorreo(monto, correo)
	}
}

func main() {
	servicio := NuevoServicioPago()
	servicio.ProcesadorPago(1500.01, "caballerodelsodiaco@gmail.com")
}
