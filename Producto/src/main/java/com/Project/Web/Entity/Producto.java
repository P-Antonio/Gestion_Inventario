package com.Project.Web.Entity;

import com.Project.Web.DTO.CrearProducto;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

@Entity
@Table (name = "Productos")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Data
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String marca;
    private String talla;
    private String color;
    private Integer Stock;

    public Producto (@Valid CrearProducto productoCreado){
        this.id = productoCreado.id();
        this.marca = productoCreado.marca();
        this.color = productoCreado.color();
        this.talla = productoCreado.talla();
    }
}
