package com.Empresa.Web.Entity;

import com.Empresa.Web.DTO.ProductoDTO;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity (name = "FacturasEntity")
@Table (name = "Facturas")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class FacturasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    @Transient
    private List<ProductoDTO> producto;
    private Integer cantidad;
    private Double precio;
    @Column (name = "Fecha_Compra")
    private LocalDate fechaCompra;
    private Double total;

    public FacturasEntity(@Valid  CrearFactura crearFactura) {
        this.producto = crearFactura.producto();
        this.cantidad = crearFactura.cantidad();
        this.precio = crearFactura.precio();
        this.fechaCompra = crearFactura.fechaCompra();
    }

    public void facturaAcualizada (DatosFactura datosFactura){
        if (datosFactura.producto() != null){
            this.producto = datosFactura.producto();
        }
        if (datosFactura.cantidad() != null){
            this.cantidad = datosFactura.cantidad();
        }
    }

    public Double precioProducto() {
        Double precio = this.getPrecio();
        Integer cantidad = this.getCantidad();
        Double precioTotal = 0.0;

        if (precio != null && cantidad != null) {
            precioTotal = precio * cantidad;
        }

        this.total = precioTotal;
        return precioTotal;
    }
}
