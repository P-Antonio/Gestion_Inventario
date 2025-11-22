package com.Empresa.Web.Service;

import com.Empresa.Web.DTO.ProductoDTO;
import com.Empresa.Web.Entity.DatosFactura;
import com.Empresa.Web.Entity.FacturasEntity;
import com.Empresa.Web.Repository.FacturaRepository;
import com.Kafka.Eventos.Events.VentaRealizadaEvent;
import com.Kafka.Eventos.ventas.ProductoVendidoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FacturasImp implements FacturaService {

    @Autowired
    private FacturaRepository facturaRepository;

    private final VentasEventProducer ventasEventProducer;

    @Override
    public List<FacturasEntity> findAll() {
        return facturaRepository.findAll();
    }

    @Override
    public FacturasEntity findById(Long id) {
        return facturaRepository.findById(id).orElseThrow(() -> new RuntimeException("producto no encontrado"));
    }

    @Override
    public void save(FacturasEntity facturas) {
        FacturasEntity ventas = facturaRepository.save(facturas);

        VentaRealizadaEvent event = new VentaRealizadaEvent(
                ventas.getId(),
                ventas.getProducto().stream()
                        .map(p -> new ProductoVendidoDTO(p.getId(), p.getCantidad()))
                        .collect(Collectors.toList()),
                ventas.getTotal(),
                LocalDateTime.now()
        );

        ventasEventProducer.enviarEvento(event);
    }

    @Override
    public void deleteById(Long id) {
        facturaRepository.deleteById(id);
    }
}
