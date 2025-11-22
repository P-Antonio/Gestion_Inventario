package com.Project.Web.Event;

import com.Kafka.Eventos.Events.VentaRealizadaEvent;
import com.Kafka.Eventos.ventas.ProductoVendidoDTO;
import com.Project.Web.Repository.ProductoRepository;
import com.Project.Web.Service.IProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VentaEventListener {

    private final IProductoService productoService;
    @KafkaListener (topics = "Ventas-Realizadas",groupId = "inventario-group")
    public void procesarEventoVenta (VentaRealizadaEvent event){
            productoService.actualizarStockPorVenta(event);
    }
}
