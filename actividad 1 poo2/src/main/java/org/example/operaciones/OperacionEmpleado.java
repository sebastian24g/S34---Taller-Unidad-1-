package org.example.operaciones;

import org.example.modelos.AuditoriaSistema;
import org.example.modelos.Empleado;
import org.example.modelos.Empresa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OperacionEmpleado implements IOperacionEmpleado {

    private HashMap<Integer, Empleado> empleados = new HashMap<>();
    private AuditoriaSistema auditoria = AuditoriaSistema.getInstancia();





    @Override
    public void agregarEmpleado(Empleado empleado) {
        empleados.put(empleado.getId(), empleado);
        auditoria.registrar("se agrego empleado" + empleado.getNombre());

    }

    @Override
    public void eliminarEmpleado(int id) {
        Empleado e = empleados.get(id);
        empleados.remove(id);
        if (e != null) auditoria.registrar("Se eliminó el empleado: " + e.getNombre());
    }

    @Override
    public Empleado actualizarEmpleado(Empleado empleado) {
        if (empleados.containsKey(empleado.getId())) {
            empleados.put(empleado.getId(), empleado);
            auditoria.registrar("se actualiza empleado" + empleado.getNombre());
            return empleado;
        }
        return null;
    }

    @Override
    public Empleado obtenerEmpleado(int id) {
        return  empleados.get(id);
    }

    @Override
    public List<Empleado> listaEmpleado() {
        return new ArrayList<>(empleados.values());
    }

    @Override
    public double calcularSueldo(int id) {
        Empleado empleado = empleados.get(id);

        if (empleado != null) {
            return empleado.calcularSueldo();
        }

        return 0;
    }

    @Override
    public int contarEmpleadosPorEmpresa(Empresa empresa) {

        int contador = 0;

        for (Empleado empleado : empleados.values()) {

            if (empleado.getEmpresa() != null &&
                    empleado.getEmpresa().equals(empresa)) {

                contador++;
            }
        }

        return contador;

    }
}
