package org.example.operaciones;

import org.example.modelos.Empresa;

import java.util.List;

public interface IOperacionEmpresa {
    void  agregarEmpresa(Empresa empresa);
    void  eliminarEmpresa(String nit);
    Empresa buscarEmpresa(String nit);
    List<Empresa> listarEmpresas();

}
