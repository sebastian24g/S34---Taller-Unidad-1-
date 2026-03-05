package org.example;
import org.example.operaciones.*;
import org.example.modelos.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    static IOperacionEmpleado opEmpleado = new OperacionEmpleado();
    static IOperacionEmpresa opEmpresa = new OperacionEmpresa();
    static Scanner sc = new Scanner(System.in);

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

        switch (tipo) {
            case 1 -> empleado = new Desarrollador(id, sueldo, cargo, edad, nombre, documento, sueldoHora, horas, empresaSeleccionada);
            case 2 -> empleado = new Administrador(id, sueldo, cargo, edad, nombre, documento, horas, sueldoHora, empresaSeleccionada);
            case 3 -> {
                System.out.print("Área: ");
                String area = sc.nextLine();
                empleado = new GestorProyectos(id, sueldo, cargo, edad, nombre, documento, area, sueldoHora, horas, empresaSeleccionada);
            }
            default -> System.out.println(" Tipo no válido.");
        }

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

}