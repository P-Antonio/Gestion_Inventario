package com.Empresa.Web.Service;

import com.Empresa.Web.DTO.ProductoDTO;
import com.Empresa.Web.Entity.EmpresaEntity;
import com.Empresa.Web.Feing.ProductoClient;
import com.Empresa.Web.Repository.EmpresaRepository;
import com.Empresa.Web.http.response.ProductosByEmpresa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpresaServieImp implements EmpresaService{

    @Autowired
    private EmpresaRepository empresaRepository;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private ProductoClient productoClient;

    private final String urlMicroservicioProducto = "http://localhost:8090/producto";

    @Override
    public List<EmpresaEntity> findAll() {
        return empresaRepository.findAll();
    }

    @Override
    public EmpresaEntity findByNIT(Long id) {
        return empresaRepository.findById(id).orElseThrow();
    }

    @Override
    public void save(EmpresaEntity empresa) {
        empresaRepository.save(empresa);
    }

    @Override
    public void deleteById(Long id) {
        empresaRepository.deleteById(id);
    }

    public List<ProductoDTO> obtenerProductos (Long empresaId){
        List<ProductoDTO> listaProductos  = restTemplate.getForObject(urlMicroservicioProducto + empresaId, List.class);
        return listaProductos;
    }


    public ProductoDTO saveProducto (Long empresaId, ProductoDTO producto){
        producto.setEmpresaId(empresaId);
        ProductoDTO productoDTO = productoClient.crearProducto(producto);
        return productoDTO;
    }


    public Map<String, Object> empresaAndProductos (Long empresaId){
        Map<String, Object> respusta = new HashMap<>();
        EmpresaEntity empresa = empresaRepository.findById(empresaId).orElseThrow();

        if(empresa == null){
            respusta.put("Mensaje", "La empresa no existe");
            return respusta;
        }
        respusta.put("Empresa: ", empresa);
        List<ProductoDTO> listaProductos = productoClient.obtenerProductosDeEmpresa(empresaId);
        if(listaProductos.isEmpty()){
            respusta.put("Productos", "La empresa no tiene productos");
            return respusta;
        } else {
            respusta.put("Productos", listaProductos);
        }
        return respusta;
    }

    @Override
    public ProductosByEmpresa productosByEmpresa(Long idEmpresa) {
        //consultar la empresa
        EmpresaEntity empresa = empresaRepository.findById(idEmpresa).orElseThrow();

        // Consultar producto
        List<ProductoDTO> productos = productoClient.obtenerProductosDeEmpresa(idEmpresa);

        ProductosByEmpresa.builder()
                .nombreEmpresa(empresa.getNombreEmpresa())
                .productos(productos)
                .build();
        return null;
    }
}
