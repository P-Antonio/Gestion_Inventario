package com.Empresa.Web.Entity;

import java.util.List;

public record CrearEmpresa(Long NIT, String nombreEmpresa, List<Direccion> direccion) {

    public CrearEmpresa(EmpresaEntity empresa){
        this(empresa.getNIT(), empresa.getNombreEmpresa(), empresa.getDireccion());
    }
}
