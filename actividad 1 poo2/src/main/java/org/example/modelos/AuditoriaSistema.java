package org.example.modelos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuditoriaSistema {
    private static AuditoriaSistema instancia;
    private List<String> registro = new ArrayList<>();


    private static final String URL = "jdbc:postgresql://localhost:5432/gestion_empleados";
    private static final String USUARIO = "postgres";
    private static final String CONTRASENA = "1234";

    private AuditoriaSistema() {}

    public static AuditoriaSistema getInstancia() {
        if (instancia == null) {
            instancia = new AuditoriaSistema();
        }
        return instancia;
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    // INSERT en la base de datos
    public void registrar(String accion) {
        registro.add(accion);
        System.out.println("Auditoría: " + accion);

        String sql = "INSERT INTO historial_auditoria (accion) VALUES (?)";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accion);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar en BD: " + e.getMessage());
        }
    }

    // SELECT desde la base de datos
    public void mostrarRegistros() {
        System.out.println("\n── Historial de Auditoría (Base de Datos) ──");

        String sql = "SELECT accion, fecha FROM historial_auditoria ORDER BY fecha ASC";
        try (Connection con = conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            boolean hayRegistros = false;
            while (rs.next()) {
                System.out.println("  • [" + rs.getTimestamp("fecha") + "] " + rs.getString("accion"));
                hayRegistros = true;
            }
            if (!hayRegistros) {
                System.out.println("No hay registros.");
            }

        } catch (SQLException e) {
            System.out.println(" Error al leer BD: " + e.getMessage());
        }
    }
}