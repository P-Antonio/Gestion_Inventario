package com.Project.Web.Service;

import com.Kafka.Eventos.Events.VentaRealizadaEvent;
import com.Project.Web.Entity.Producto;
import com.Project.Web.Repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IProductoService {

    List<Producto> findAll();
    Producto findById(Long id);
    void save (Producto producto);
    void deleteById(Long id);

    void actualizarStockPorVenta(VentaRealizadaEvent ventaRealizada);

    Page<Producto> findByMarcaLikeProductos(String marca, Pageable page);
}
