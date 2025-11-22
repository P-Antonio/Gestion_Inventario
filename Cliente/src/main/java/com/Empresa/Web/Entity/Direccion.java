package com.Empresa.Web.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Direccion {

    private String calle;
    private String localidad;
    
    @Column(name = "Codigo_Postal")
    private String codigoPostal;

    private String pais;
}
