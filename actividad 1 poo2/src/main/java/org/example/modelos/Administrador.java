package org.example.modelos;

public class Administrador  extends Empleado{
    private int horasTrabajadas;
    private double sueldoHora;

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public void setSueldoHora(double sueldoHora) {
        this.sueldoHora = sueldoHora;
    }

    public Administrador(int id, double sueldo, Cargo cargo, int edad, String nombre,
                         String documento, int horasTrabajadas, double sueldoHora,  Empresa empresa ) {


        super(id, sueldo, cargo, edad, nombre, documento,empresa);
        this.horasTrabajadas = horasTrabajadas;
        this.sueldoHora = sueldoHora;
    }
    @Override
    public double calcularSueldo() {
        return (sueldoHora * horasTrabajadas) + 500;
    }

}

