package org.example.modelos;

import org.example.operaciones.EstrategiaPago;

public class PagoPorHoras implements EstrategiaPago {
    private  double suelHora;
    private  int horas;
    private  double comision;

    public PagoPorHoras(double suelHora, int horas) {
        this.suelHora = suelHora;
        this.horas = horas;
    }

    public double calcularPago() {
        return suelHora * horas;
    }

}
