package org.example.modelos;

public class EmpleadoMemento {
    private String nombre;
    private double sueldo;
    private String area;

    public EmpleadoMemento(double sueldo, String nombre, String area) {
        this.sueldo = sueldo;
        this.nombre = nombre;
        this.area = area;
    }

    public EmpleadoMemento(String nombre, double sueldo, String area) {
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
