package com.Project.Web.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record ActualuzarProducto(
        @NotBlank
        Long id,
        @NotBlank
        String marca) {
}
