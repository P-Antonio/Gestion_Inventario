package com.Project.Web.Service;

import com.Kafka.Eventos.Events.ProductoEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String TOPIC = "producto-events";

    public void enviarEventoProducto (ProductoEvent productoEvent){
        kafkaTemplate.send(TOPIC, productoEvent.getProductoId(), productoEvent);
    }
}
