package com.Project.Web.DTO;

import jakarta.validation.constraints.NotBlank;

public record CrearProducto(
        @NotBlank
        Long id,
        @NotBlank
        String marca,
        @NotBlank
        String talla,
        @NotBlank
        String color) {
}
