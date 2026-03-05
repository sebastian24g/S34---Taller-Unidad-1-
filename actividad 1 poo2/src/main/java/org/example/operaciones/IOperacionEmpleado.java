package org.example.operaciones;
import org.example.modelos.Empleado;
import org.example.modelos.Empresa;

import java.util.List;


public interface IOperacionEmpleado {

    void agregarEmpleado(Empleado empleado);
    void eliminarEmpleado(int id);
    Empleado actualizarEmpleado(Empleado empleado);
    Empleado obtenerEmpleado(int id);
    List<Empleado> listaEmpleado();
    double calcularSueldo (int id);
    int contarEmpleadosPorEmpresa(Empresa empresa);



}
