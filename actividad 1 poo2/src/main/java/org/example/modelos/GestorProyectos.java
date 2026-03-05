package org.example.modelos;

public class GestorProyectos extends Empleado {
    
    private String area;
    private int horasTrabajadas;
    private double sueldoHora;

    public GestorProyectos(int id, double sueldo, Cargo cargo, int edad,
                           String nombre, String documento, String area,
                           double sueldoHora, int horasTrabajadas, Empresa empresa ) {

        super(id, sueldo, cargo, edad, nombre, documento, empresa);
        this.area = area;
        this.sueldoHora = sueldoHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    @Override
    public double calcularSueldo() {
        return (sueldoHora * horasTrabajadas) ;
    }
}
