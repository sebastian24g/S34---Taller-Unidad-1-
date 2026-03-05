package org.example.modelos;

public class Desarrollador extends  Empleado {


    private int horasTrabajadas;
    private double sueldoHora;

    public Desarrollador(int id, double sueldo, Cargo cargo, int edad,
                         String nombre, String documento,
                         double sueldoHora, int horasTrabajadas, Empresa empresa ) {

        super(id, sueldo, cargo, edad, nombre, documento, empresa);
        this.horasTrabajadas = horasTrabajadas;
        this.sueldoHora = sueldoHora;
    }

    @Override
    public double calcularSueldo() {
        return (sueldoHora * horasTrabajadas) + 500;
    }
}
