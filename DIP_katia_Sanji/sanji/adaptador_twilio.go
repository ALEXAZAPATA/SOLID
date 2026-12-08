package main

import "fmt"

type AdaptadorTwilio struct {
	IdentificadorCuneta string
}

func (at *AdaptadorTwilio) Enviar(correo string, monto float64) error {
	fmt.Printf("[Twilio] Comprobante enviado al correo %s, por el monto de %.2f (cuenta: %s), correo, onto, at.IdentificadorCuneta")
	return nil
}
