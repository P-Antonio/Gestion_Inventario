package com.Empresa.Web.Service;

import com.Empresa.Web.DTO.ProductoDTO;
import com.Empresa.Web.Entity.EmpresaEntity;
import com.Empresa.Web.http.response.ProductosByEmpresa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface EmpresaService {

    @Transactional(readOnly = true)
    List<EmpresaEntity> findAll();
    @Transactional(readOnly = true)
    EmpresaEntity findByNIT (Long id);
    @Transactional
    void save (EmpresaEntity empresa);
    @Transactional
    void deleteById(Long id);
    List<ProductoDTO> obtenerProductos (Long empresaId);
    ProductoDTO saveProducto (Long empresaId, ProductoDTO producto);

    ProductosByEmpresa productosByEmpresa (Long idEmpresa);

}
