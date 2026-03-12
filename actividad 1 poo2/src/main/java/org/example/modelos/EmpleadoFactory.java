package org.example.modelos;

public class EmpleadoFactory {

    public static Empleado crearEmpleado(String tipo, int id, double sueldo,
                                         Cargo cargo, int edad, String nombre,
                                         String documento, Empresa empresa,
                                         double sueldoHora, int horas, String area) {
        switch (tipo) {
            case "Desarrollador" -> {
                return new Desarrollador(id, sueldo, cargo, edad, nombre,
                        documento, sueldoHora, horas, empresa);
            }
            case "Administrador" -> {
                return new Administrador(id, sueldo, cargo, edad, nombre,
                        documento, horas, sueldoHora, empresa);
            }
            case "GestorProyectos" -> {
                return new GestorProyectos(id, sueldo, cargo, edad, nombre,
                        documento, area, sueldoHora, horas, empresa);
            }
            default -> {
                System.out.println("Tipo de empleado no reconocido.");
                return null;
            }
        }
    }
}