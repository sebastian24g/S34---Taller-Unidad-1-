package org.example.modelos;

import org.example.operaciones.EstrategiaPago;

public class PagoComision implements EstrategiaPago {
    public double sueldo;
    private double comision;
    public PagoComision(double sueldo, double comision) {
        this.sueldo = sueldo;
        this.comision = comision;

    }
    @Override
    public double calcularPago(){
        return sueldo + comision;
    }
}
