package com.Empresa.Web.Service;

import com.Empresa.Web.Entity.DatosFactura;
import com.Empresa.Web.Entity.FacturasEntity;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface FacturaService {
    @Transactional (readOnly = true)
    List<FacturasEntity> findAll();
    @Transactional (readOnly = true)
    FacturasEntity findById(Long id);

    @Transactional
    void save (FacturasEntity facturas);
    @Transactional
    void deleteById (Long id);
}
