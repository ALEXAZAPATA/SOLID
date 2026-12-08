package main

import("fmt"
       "errors")

type SimuladorPasarela struct{
	DebeFallar bool
}

func (sp *SimuladorPasarela) Cobrar (monto float64) error{
	if sp.DebeFallar{
		return errors.New("Fondos insuficientes")
	}
	fmt.Printf("Cobro realizado por el monto de %.2f ", monto)
	return nil
}

type simuladorEmisor struct{}

func(se *simuladorEmisor) Enviar(correo string,monto float64) error {
	fmt.Printf("Cobro realizado por el monto de %.2f ", monto)
}
