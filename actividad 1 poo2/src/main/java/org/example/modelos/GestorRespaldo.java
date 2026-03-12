package org.example.modelos;


public class GestorRespaldo {
    private EmpleadoMemento respaldo;

    // Guarda el estado actual del empleado
    public void guardar(Empleado empleado) {
        String area = "";
        if (empleado instanceof GestorProyectos gp) {
            area = gp.getArea();
        }
        respaldo = new EmpleadoMemento(
                empleado.getNombre(),
                empleado.getSueldo(),
                area
        );
        System.out.println("Respaldo guardado para: " + empleado.getNombre());
    }

    // Restaura el estado anterior al empleado
    public void restaurar(Empleado empleado) {
        if (respaldo == null) {
            System.out.println(" No hay respaldo disponible.");
            return;
        }
        empleado.setNombre(respaldo.getNombre());
        empleado.setSueldo(respaldo.getSueldo());
        if (empleado instanceof GestorProyectos gp) {
            gp.setArea(respaldo.getArea());
        }
        System.out.println("Estado restaurado para: " + empleado.getNombre());
    }
}
