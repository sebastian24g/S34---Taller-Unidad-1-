package org.example.modelos;

public class EmpleadoMemento {
    private String nombre;
    private double sueldo;
    private String area;

    public EmpleadoMemento(String nombre,double sueldo, String area) {
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.area = area;
    }



    public String getNombre() {
        return nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public String getArea() {
        return area;
    }
}
