package org.example.modelos;

public class GestorRespaldo {

    private EmpleadoMemento respaldo;

    // Solo pide al empleado su memento — no accede a sus datos
    public void guardar(Empleado empleado) {
        respaldo = empleado.guardarEstado();
        System.out.println("Respaldo guardado para: " + empleado.getNombre());
    }

    // Solo devuelve el memento al empleado — no lo modifica
    public void restaurar(Empleado empleado) {
        if (respaldo == null) {
            System.out.println("No hay respaldo disponible.");
            return;
        }
        empleado.restaurarEstado(respaldo);
        System.out.println("Estado restaurado para: " + empleado.getNombre());
    }
}