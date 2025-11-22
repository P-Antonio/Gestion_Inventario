package com.Project.Web.DTO;

import com.Project.Web.Entity.Producto;

public record DatosProducto(Long id, String marca, String talla, String color) {

    public DatosProducto(Producto producto) {
        this(producto.getId(), producto.getMarca(), producto.getTalla(), producto.getColor());
    }
}
