package com.Kafka.Eventos.Events;

import com.Kafka.Eventos.ventas.ProductoVendidoDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VentaRealizadaEvent {

    private String ventaId;
    private List <ProductoVendidoDTO> productos;
    private Double total;
    private LocalDateTime fecha;
}
