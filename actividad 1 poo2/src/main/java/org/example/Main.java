package org.example;
import org.example.operaciones.*;
import org.example.modelos.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    static IOperacionEmpleado opEmpleado = new OperacionEmpleado();
    static IOperacionEmpresa opEmpresa = new OperacionEmpresa();
    static Scanner sc = new Scanner(System.in);
    static GestorRespaldo gestorRespaldos = new GestorRespaldo();

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\ngestión de empresas");
            System.out.println("1. Crear empresa");
            System.out.println("2. Crear empleado");
            System.out.println("3. Listar empresas");
            System.out.println("4. Listar empleados");
            System.out.println("5. Buscar por documento");
            System.out.println("6. Calcular sueldo");
            System.out.println("7. Contar empleados por empresa");
            System.out.println("8. Ver auditoria");
            System.out.println("9. Cambiar estrategia de pago");
            System.out.println("10. Modificar empleado");
            System.out.println("11. Deshacer última modificación");
            System.out.println("0. Salir");
            System.out.print("Elige la opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> agregarEmpresa();
                case 2 -> agregarEmpleado();
                case 3 -> listarEmpresas();
                case 4 -> listarEmpleados();
                case 5 -> buscarPorDocumento();
                case 6 -> calcularSueldo();
                case 7 -> contarEmpleadosPorEmpresa();
                case 8 -> AuditoriaSistema.getInstancia().mostrarRegistros();
                case 9 -> cambiarEstrategiaPago();
                case 10 -> modificarEmpleado();
                case 11 -> deshacerModificacion();
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    static void agregarEmpresa() {
        System.out.println("Agregar Empresa");
        System.out.print("NIT: ");
        String nit = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Dirección: ");
        String direccion = sc.nextLine();
        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();
        System.out.print("Teléfono: ");
        int telefono = Integer.parseInt(sc.nextLine());

        Empresa empresa = new EmpresaDesarollo(nit, telefono, ciudad, direccion, nombre);
        opEmpresa.agregarEmpresa(empresa);
        System.out.println(" Empresa '" + nombre + "' agregada.");
    }

    static void listarEmpresas() {
        System.out.println("Lista de Empresas");
        List<Empresa> empresas = opEmpresa.listarEmpresas();
        if (empresas.isEmpty()) {
            System.out.println("No hay empresas registradas.");
            return;
        }
        for (Empresa e : empresas) {
            System.out.println(e);
        }
    }

    static void agregarEmpleado() {
        System.out.println("Agregar Empleado");
        List<Empresa> empresas = opEmpresa.listarEmpresas();
        if (empresas.isEmpty()) {
            System.out.println("No hay empresas. Agrega una primero.");
            return;
        }
        System.out.println("Empresas disponibles:");
        for (int i = 0; i < empresas.size(); i++) {
            System.out.println((i + 1) + ". " + empresas.get(i).getNombre());
        }
        System.out.print("Selecciona el número de empresa: ");
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        Empresa empresaSeleccionada = empresas.get(idx);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Documento: ");
        String documento = sc.nextLine();
        System.out.print("Edad: ");
        int edad = Integer.parseInt(sc.nextLine());
        System.out.print("Sueldo base: ");
        double sueldo = Double.parseDouble(sc.nextLine());
        System.out.print("Sueldo por hora: ");
        double sueldoHora = Double.parseDouble(sc.nextLine());
        System.out.print("Horas trabajadas: ");
        int horas = Integer.parseInt(sc.nextLine());

        System.out.print("ID cargo: ");
        int idCargo = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre cargo: ");
        String nombreCargo = sc.nextLine();
        System.out.print("Descripción cargo: ");
        String descCargo = sc.nextLine();
        Cargo cargo = new Cargo(idCargo, descCargo, nombreCargo);

        System.out.println("Tipo: 1.Desarrollador  2.Administrador  3.GestorProyectos");
        System.out.print("Tipo: ");
        int tipo = Integer.parseInt(sc.nextLine());

        int id = (int)(Math.random() * 1000);
        Empleado empleado = null;

        String area = "";
        if (tipo == 3) {
            System.out.print("Área: ");
            area = sc.nextLine();
        }

        String tipoStr = switch (tipo) {
            case 1 -> "Desarrollador";
            case 2 -> "Administrador";
            case 3 -> "GestorProyectos";
            default -> "";
        };

        empleado = EmpleadoFactory.crearEmpleado(tipoStr, id, sueldo, cargo, edad,
                nombre, documento, empresaSeleccionada, sueldoHora, horas, area);

        if (empleado != null) {
            opEmpleado.agregarEmpleado(empleado);
            System.out.println(" Empleado '" + nombre + "' agregado con ID: " + id);
        }


    }
    static void listarEmpleados() {
        System.out.println("Lista de Empleados");
        List<Empleado> empleados = opEmpleado.listaEmpleado();
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }
        for (Empleado e : empleados) {
            System.out.println(e);
        }
    }
    static void buscarPorDocumento() {
        System.out.println("Buscar Empleado por Documento");
        System.out.print("Ingresa el documento: ");
        String doc = sc.nextLine();

        List<Empleado> empleados = opEmpleado.listaEmpleado();
        boolean encontrado = false;

        for (Empleado e : empleados) {
            if (e.getDocumento().equals(doc)) {
                System.out.println("Empleado encontrado:");
                System.out.println(e);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró empleado con documento: " + doc);
        }
    }
    static void calcularSueldo() {
        System.out.println("Calcular Sueldo");
        System.out.print("Ingresa el ID del empleado: ");
        int id = Integer.parseInt(sc.nextLine());

        double sueldo = opEmpleado.calcularSueldo(id);

        if (sueldo == 0) {
            System.out.println(" Empleado no encontrado.");
        } else {
            System.out.println("Sueldo calculado: $" + sueldo);
        }
    }
    static void contarEmpleadosPorEmpresa() {
        System.out.println("Contar Empleados por Empresa");
        System.out.print("Ingresa el NIT de la empresa: ");
        String nit = sc.nextLine();

        Empresa empresa = opEmpresa.buscarEmpresa(nit);

        if (empresa == null) {
            System.out.println("No se encontró empresa con NIT: " + nit);
            return;
        }

        int total = opEmpleado.contarEmpleadosPorEmpresa(empresa);
        System.out.println("Empresa: " + empresa.getNombre());
        System.out.println("Total empleados: " + total);


    }
    static void cambiarEstrategiaPago() {
        System.out.println("Cambiar Estrategia de Pago");
        System.out.print("ID del empleado: ");
        int id = Integer.parseInt(sc.nextLine());

        Empleado empleado = opEmpleado.obtenerEmpleado(id);
        if (empleado == null) {
            System.out.println(" Empleado no encontrado.");
            return;
        }

        System.out.println("Estrategias disponibles:");
        System.out.println("1. Pago por hora");
        System.out.println("2. Pago fijo");
        System.out.println("3. Pago por comisión");
        System.out.print("Elige: ");
        int tipo = Integer.parseInt(sc.nextLine());

        if (tipo == 1) {
            System.out.print("Sueldo por hora: ");
            double sh = Double.parseDouble(sc.nextLine());
            System.out.print("Horas: ");
            int h = Integer.parseInt(sc.nextLine());
            empleado.setEstrategiaPago(new PagoPorHoras(sh, h));

        } else if (tipo == 2) {
            System.out.print("Salario fijo: ");
            double sf = Double.parseDouble(sc.nextLine());
            empleado.setEstrategiaPago(new PagoFijo(sf));

        } else if (tipo == 3) {
            System.out.print("Sueldo base: ");
            double sb = Double.parseDouble(sc.nextLine());
            System.out.print("Comisión: ");
            double c = Double.parseDouble(sc.nextLine());
            empleado.setEstrategiaPago(new PagoComision(sb, c));

        } else {
            System.out.println("Opción no válida.");
        }

        System.out.println("Estrategia cambiada. Nuevo sueldo: $" + empleado.calcularSueldo());
        AuditoriaSistema.getInstancia().registrar("Cambió estrategia de pago: " + empleado.getNombre());
    }
    static void modificarEmpleado() {
        System.out.println("Modificar Empleado");
        System.out.print("ID del empleado: ");
        int id = Integer.parseInt(sc.nextLine());

        Empleado empleado = opEmpleado.obtenerEmpleado(id);
        if (empleado == null) {
            System.out.println("Empleado no encontrado.");
            return;
        }

        // Guardamos respaldo ANTES de modificar
        gestorRespaldos.guardar(empleado);

        System.out.print("Nuevo nombre (" + empleado.getNombre() + "): ");
        String nuevoNombre = sc.nextLine();
        if (!nuevoNombre.isEmpty()) empleado.setNombre(nuevoNombre);

        System.out.print("Nuevo sueldo (" + empleado.getSueldo() + "): ");
        String nuevoSueldo = sc.nextLine();
        if (!nuevoSueldo.isEmpty()) empleado.setSueldo(Double.parseDouble(nuevoSueldo));

        if (empleado instanceof GestorProyectos gp) {
            System.out.print("Nueva área (" + gp.getArea() + "): ");
            String nuevaArea = sc.nextLine();
            if (!nuevaArea.isEmpty()) gp.setArea(nuevaArea);
        }

        AuditoriaSistema.getInstancia().registrar("Se modificó el empleado: " + empleado.getNombre());
        System.out.println(" Empleado modificado.");
    }

    static void deshacerModificacion() {
        System.out.println("Deshacer última modificación");
        System.out.print("ID del empleado: ");
        int id = Integer.parseInt(sc.nextLine());

        Empleado empleado = opEmpleado.obtenerEmpleado(id);
        if (empleado == null) {
            System.out.println(" Empleado no encontrado.");
            return;
        }

        gestorRespaldos.restaurar(empleado);
        AuditoriaSistema.getInstancia().registrar("Se deshizo modificación de: " + empleado.getNombre());
    }

}