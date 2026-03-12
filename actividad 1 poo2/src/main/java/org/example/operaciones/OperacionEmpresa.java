package org.example.operaciones;

import org.example.modelos.AuditoriaSistema;
import org.example.modelos.Empresa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OperacionEmpresa implements IOperacionEmpresa{

    HashMap<String,Empresa> empresas = new HashMap<>();
    private AuditoriaSistema auditoria = AuditoriaSistema.getInstancia();


    @Override
    public void agregarEmpresa(Empresa empresa) {

        if (empresa != null) {
            empresas.put(empresa.getNit(), empresa);
            auditoria.registrar("se agrego empresa "+empresa.getNombre());
        }
    }

    @Override
    public void eliminarEmpresa(String nit) {

        empresas.remove(nit);
    }

    @Override
    public Empresa buscarEmpresa(String nit) {

        return empresas.get(nit);
    }

    @Override
    public List<Empresa> listarEmpresas() {

        return new ArrayList<>(empresas.values());
    }
}