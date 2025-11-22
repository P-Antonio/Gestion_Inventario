package com.Empresa.Web.Controller;

import com.Empresa.Web.Entity.ActualizarFactura;
import com.Empresa.Web.Entity.CrearFactura;
import com.Empresa.Web.Entity.DatosFactura;
import com.Empresa.Web.Entity.FacturasEntity;
import com.Empresa.Web.Service.FacturaService;
import jakarta.validation.Valid;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@Controller
@RestController ("/facturas")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @GetMapping
    public ResponseEntity<?> facturas (){
        return ResponseEntity.ok(facturaService.findAll());
    }

    @GetMapping ("/{id}")
    public ResponseEntity<?> facturasById (@PathVariable Long id){
        var facturas = facturaService.findById(id);
        if (facturas == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(facturas);
    }

    @PostMapping
    public ResponseEntity<?> crearFactura (@RequestBody @Valid CrearFactura crearFactura, UriComponentsBuilder componentsBuilder){
        var facturaCreada = new FacturasEntity(crearFactura);
        facturaService.save(facturaCreada);

        var uriComponents = componentsBuilder.path("/facturas/{id}").buildAndExpand(facturaCreada.getId()).toUri();
        return ResponseEntity.created(uriComponents).body(facturaCreada);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<?> actualizarFactura (@RequestBody ActualizarFactura factura){
        var facturaActualizada = facturaService.findById(factura.id());
        return ResponseEntity.ok(new DatosFactura(facturaActualizada));
    }
}
