package com.Kafka.Eventos.ventas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoVendidoDTO {


    private String id;
    private int cantidad;
    private String marca;
    private String talla;
    private String color;
    private Integer Stock;
    private Long empresaId;

    public ProductoVendidoDTO(String id, int cantidad) {
        this.id = id;
        this.cantidad = cantidad;
    }

}
