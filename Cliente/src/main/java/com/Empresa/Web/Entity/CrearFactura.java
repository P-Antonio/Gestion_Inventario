package com.Empresa.Web.Entity;

import com.Empresa.Web.DTO.ProductoDTO;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.List;

public record CrearFactura(
        @NotBlank
        List<ProductoDTO> producto,
        @NotBlank
        Integer cantidad,
        @NotBlank
        Double precio,
        @NotBlank
        LocalDate fechaCompra
) {
}
