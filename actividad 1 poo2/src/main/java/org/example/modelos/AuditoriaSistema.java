package org.example.modelos;

import java.util.ArrayList;
import java.util.List;

public class AuditoriaSistema {
    private static AuditoriaSistema instancia;

    private List<String> registro= new ArrayList<>();
    private AuditoriaSistema(){

            }
    public static AuditoriaSistema getInstancia() {
        if (instancia == null) {
            instancia = new AuditoriaSistema();

        }
        return instancia;

    }
    public void registrar(String accion){
        registro.add(accion);
        System.out.println("Registro registrado" + accion);

    }
    public void mostrarRegistros() {
        System.out.println("\n── Historial de Auditoría ──");
        if (registro.isEmpty()) {
            System.out.println("No hay registros.");
            return;
        }
        for (String r : registro) {
            System.out.println("  • " + r);
        }
    }
}