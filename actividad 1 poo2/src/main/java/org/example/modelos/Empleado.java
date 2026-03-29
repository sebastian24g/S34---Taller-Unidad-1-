package org.example.modelos;

import org.example.operaciones.EstrategiaPago;

public abstract class Empleado {

    private int id;
    private String documento;
    private String nombre;
    private int edad;
    private double sueldo;
    private Cargo cargo;
    private Empresa empresa;
    private EstrategiaPago estrategiaPago;

    public Empleado( int id, double sueldo, Cargo cargo,
                    int edad, String nombre, String documento, Empresa empresa) {

        this.id = id;
        this.sueldo = sueldo;
        this.cargo = cargo;
        this.edad = edad;
        this.nombre = nombre;
        this.documento = documento;
        this.empresa = empresa;
    }

    public double calcularSueldo() {
        if (estrategiaPago != null) {
            return estrategiaPago.calcularPago();
        }
        return sueldo;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", documento='" + documento + '\'' +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", sueldo=" + sueldo +
                ", cargo=" + cargo +
                ", empresa=" + empresa +
                '}';
    }

    // getters y setters

    public EstrategiaPago getEstrategiaPago() {
        return estrategiaPago;
    }

    public void setEstrategiaPago(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
    // El Originator crea su propio memento
    public EmpleadoMemento guardarEstado() {
        String area = "";
        if (this instanceof GestorProyectos gp) {
            area = gp.getArea();
        }
        return new EmpleadoMemento(nombre, sueldo, area);
    }

    // El Originator se restaura a sí mismo
    public void restaurarEstado(EmpleadoMemento memento) {
        this.nombre = memento.getNombre();
        this.sueldo = memento.getSueldo();
        if (this instanceof GestorProyectos gp) {
            gp.setArea(memento.getArea());
        }
    }
}