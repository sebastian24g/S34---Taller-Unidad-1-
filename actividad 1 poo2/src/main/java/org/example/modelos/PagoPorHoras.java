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

    @Override
    public double calcularPago() {
        return 0;
    }
}
