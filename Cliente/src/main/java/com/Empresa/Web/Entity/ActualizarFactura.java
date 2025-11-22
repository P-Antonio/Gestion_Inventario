package com.Empresa.Web.Entity;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record ActualizarFactura(

        @NotBlank
        Long id,
        @NotBlank
        String producto,
        @NotBlank
        Integer cantidad
) {
}
