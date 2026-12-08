package main

import "fmt"

type ServicioPago struct{
	pasarela PasarelaPago
	emisor EmisorComprobante
}

func NuevoServicioPago (pasarela PasarelaPago, emisor EmisorComprobante)*ServicioPago{
	return    &ServicioPago{
		pasarela: pasarela,
		emisor: emisor,
	}
}

func (sp *ServicioPago) ProcesarPago(correo string, monto float64) error {
	if erro := sp.pasarela.Cobrar(monto); err != nil{
		fmt.Errorf("no se puede realizar  el cobro %w", err)
		return nill
	}

	if err := sp.emisor.Enviar(correo, monto); err != nill{
		fmt.Errorf("no se puede enviar el comprobante %w", err)
		return nil

	}
}