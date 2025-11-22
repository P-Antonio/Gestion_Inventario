package com.Empresa.Web.Feing;

import com.Empresa.Web.DTO.ProductoDTO;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@FeignClient (name = "MyGranProyecto", url = "http://localhost:8090/producto")
public interface ProductoClient {


    @PostMapping
    public ProductoDTO crearProducto (@RequestBody ProductoDTO producto);
    @GetMapping ("/{id}")
    public ResponseEntity<?> obtenerProducto (@PathVariable Long id);

    @GetMapping("/empresa/{empresaId}")
    public List<ProductoDTO> obtenerProductosDeEmpresa (@PathVariable ("empresaId") Long id);
}
