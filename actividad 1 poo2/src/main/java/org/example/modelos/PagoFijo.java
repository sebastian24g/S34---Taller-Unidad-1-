package org.example.modelos;

import org.example.operaciones.EstrategiaPago;

public class PagoFijo implements EstrategiaPago {
    private   double sueldoFijo;

    public PagoFijo(double sueldoFijo) {
        this.sueldoFijo = sueldoFijo;
    }


    public double calcularPago() {
        return sueldoFijo;
    }
}
