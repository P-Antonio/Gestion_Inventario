package com.Empresa.Web.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {

    private String id;
    private String marca;
    private String talla;
    private String color;
    private int cantidad;
    private Long empresaId;
}
