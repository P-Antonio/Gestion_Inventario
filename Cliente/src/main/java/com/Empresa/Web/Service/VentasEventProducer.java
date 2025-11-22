package com.Empresa.Web.Service;

import com.Kafka.Eventos.Events.VentaRealizadaEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VentasEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final String TOPIC = "Ventas-Realizadas";

    public void enviarEvento (VentaRealizadaEvent event){
        kafkaTemplate.send(TOPIC, event.getVentaId(), event);
    }
}
