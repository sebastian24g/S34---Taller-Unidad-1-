package org.example.modelos;

import org.example.operaciones.EstrategiaPago;

public class PagoFijo implements EstrategiaPago {
    private   double sueldoFijo;

    public PagoFijo(double sueldoFijo) {
        this.sueldoFijo = sueldoFijo;
    }


    @Override
    public double calcularPago() {
        return 0;
    }
}
