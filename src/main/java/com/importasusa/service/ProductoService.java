package com.importasusa.service;

import com.importasusa.model.Producto;
import com.importasusa.repository.ProductoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;

/** Centraliza la lógica de inventario y las operaciones de persistencia. */
@Service
public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar(String buscar) {
        if (buscar == null || buscar.isBlank()) {
            return repository.findAll(Sort.by("id"));
        }
        return repository.findByNombreContainingIgnoreCaseOrMarcaContainingIgnoreCaseOrderByIdAsc(buscar, buscar);
    }

    public Producto consultar(Integer id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    @Transactional
    public void guardar(Integer id, Producto datos) {
        Producto producto = id == null ? new Producto() : consultar(id);
        producto.setNombre(datos.getNombre().strip());
        producto.setDescripcion(datos.getDescripcion());
        producto.setMarca(datos.getMarca().strip());
        producto.setPrecio(datos.getPrecio());
        producto.setCosto(datos.getCosto());
        producto.setCantidad(datos.getCantidad());
        repository.save(producto);
    }

    @Transactional
    public void eliminar(Integer id) {
        repository.delete(consultar(id));
    }
}
