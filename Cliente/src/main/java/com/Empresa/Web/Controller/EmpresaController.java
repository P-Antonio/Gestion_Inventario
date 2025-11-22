package com.Empresa.Web.Controller;

import com.Empresa.Web.DTO.ProductoDTO;
import com.Empresa.Web.Entity.CrearEmpresa;
import com.Empresa.Web.Entity.DatosEmpresa;
import com.Empresa.Web.Entity.EmpresaEntity;
import com.Empresa.Web.Service.EmpresaService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Controller
@RequestMapping ("/empresa")
public class EmpresaController {
    @Autowired
    private EmpresaService empresaService;

    @GetMapping
    public ResponseEntity<?> obtenerTodasLasEmpresas(){
        return ResponseEntity.ok(empresaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerEmpresa (@PathVariable Long id){
        var empresa = empresaService.findByNIT(id);
        if (empresa == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(empresa);
    }

    @PostMapping
    public ResponseEntity<?> crearEmpresa (@RequestBody @Valid CrearEmpresa empresa, UriComponentsBuilder uri){
        var empresaCreada = new EmpresaEntity(empresa);
        empresaService.save(empresaCreada);

        var uriBuider = uri.path("/empresa/{id}").buildAndExpand(empresaCreada.getNIT()).toUri();
        return ResponseEntity.created(uriBuider).body(new DatosEmpresa(empresaCreada));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminarEmpresa (@PathVariable Long id){
        empresaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    //metodos con feing client

    @CircuitBreaker(name = "GranProyecto", fallbackMethod = "encontarProductoCB")
    @GetMapping("/produc/{idEmpresa}")
    public ResponseEntity<?> findProductosByEmpresa(@PathVariable Long idEmpresa){
        return ResponseEntity.ok(empresaService.productosByEmpresa(idEmpresa));
    }

    @CircuitBreaker(name = "GranProyecto", fallbackMethod = "ProductosCB")
    @GetMapping("/productos/{empresaId}")
    public ResponseEntity<List<ProductoDTO>> obtenerProductosDeEmpresa (@PathVariable ("empresaId") Long id){
         EmpresaEntity empresa = empresaService.findByNIT(id);
         if(empresa == null){
             return ResponseEntity.notFound().build();
         }
         List<ProductoDTO> productos = empresaService.obtenerProductos(id);
         return ResponseEntity.ok(productos);
    }

    @CircuitBreaker(name = "GranProyecto", fallbackMethod = "guardarProductoCB")
    @PostMapping("/productos/{empresaId}")
    public ResponseEntity<ProductoDTO> saveProducto (@PathVariable ("empresaId") Long id, ProductoDTO productoDTO){
        ProductoDTO producto = empresaService.saveProducto(id, productoDTO);
        return ResponseEntity.ok(producto);
    }

    private ResponseEntity<?> encontarProductoCB (@PathVariable Long idEmpresa, RuntimeException e){
        return new ResponseEntity("Ha ocurrido un problema al encontra el producto de la empresa: "
                + idEmpresa, HttpStatus.OK);
    }

    private ResponseEntity<List<ProductoDTO>> ProductosCB (@PathVariable ("empresaId") Long id, RuntimeException e){
        return new ResponseEntity("Ha ocurrido un problema al encontrar los producto de la empresa: "
                + id, HttpStatus.OK );
    }

    private ResponseEntity<ProductoDTO> guardarProductoCB (@PathVariable ("empresaId") Long id, ProductoDTO productoDTO, RuntimeException e){
        return new ResponseEntity("No se ha podido guardar el producto de la empresa: " + id, HttpStatus.OK);
    }
}
