package com.Kafka.Eventos.Events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoEvent {
    
    private String productoId;
    private String nombre;
    private  Long cantidad;
    private TipoEvento tipoEvento;
    private LocalDateTime fechaEvento;
}
