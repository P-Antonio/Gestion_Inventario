package com.Project.Web.Controller;

import com.Kafka.Eventos.Events.ProductoEvent;
import com.Project.Web.DTO.ActualuzarProducto;
import com.Project.Web.DTO.CrearProducto;
import com.Project.Web.DTO.DatosProducto;
import com.Project.Web.Entity.Producto;
import com.Project.Web.Service.IProductoService;
import com.Project.Web.Service.ProductoEventProducer;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping ("/producto")
@RequiredArgsConstructor
public class ProductoController {

    @Autowired
    private IProductoService productoService;

    private final ProductoEventProducer productoEventProducer;

    @GetMapping ("/{id}")
    public ResponseEntity<?> obtenerProducto (@PathVariable Long id){
        var idProducto = productoService.findById(id);
        return ResponseEntity.ok(new DatosProducto(idProducto));
    }
    @GetMapping("/{marca}")
    public ResponseEntity<?> obtenerTodosLosProductos (@PageableDefault (size = 5, sort = {"marca"})Pageable page, @PathVariable String marca){
            var productos = productoService.findByMarcaLikeProductos(marca, page).map(DatosProducto :: new);
            return ResponseEntity.ok(productos);
    }

    @PostMapping
    public  ResponseEntity<?> crearProducto(@RequestBody @Valid CrearProducto productoCreado, UriComponentsBuilder uri){
        var producto = new Producto(productoCreado);
        productoService.save(producto);

        var uriBuilder = uri. path("/producto/{id}").buildAndExpand(producto.getId()).toUri();
        return ResponseEntity.created(uriBuilder).body(new DatosProducto(producto));
    }

    @PutMapping ("/{id}")
    public ResponseEntity<?> actualizarProducto (@RequestBody @Valid ActualuzarProducto actualuzarProducto){
        var productoActualizado = productoService.findById(actualuzarProducto.id());
        return ResponseEntity.ok(new DatosProducto(productoActualizado));
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<?> eliminarProductoById(@PathVariable Long id){
        productoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/emitir")
    public ResponseEntity<String> emitirEvento (@RequestBody ProductoEvent productoEvent){
        productoEventProducer.enviarEventoProducto(productoEvent);

        return ResponseEntity.ok("Evento enviado al topic Kafka");
    }
}
