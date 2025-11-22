package com.Empresa.Web.Entity;

import com.Empresa.Web.DTO.ProductoDTO;

import java.time.LocalDate;
import java.util.List;

public record DatosFactura(List<ProductoDTO> producto, Integer cantidad, Double precio, LocalDate fechaCompra) {

    public DatosFactura(FacturasEntity facturas){
        this(facturas.getProducto(), facturas.getCantidad(), facturas.getPrecio(), facturas.getFechaCompra());
    }

}
