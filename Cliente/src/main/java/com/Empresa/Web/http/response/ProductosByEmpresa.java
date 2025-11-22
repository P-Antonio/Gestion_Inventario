package com.Empresa.Web.http.response;

import com.Empresa.Web.DTO.ProductoDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductosByEmpresa {

    private String nombreEmpresa;
    private List<ProductoDTO> productos;
}
