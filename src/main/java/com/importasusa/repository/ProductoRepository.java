package com.importasusa.repository;

import com.importasusa.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/** Spring Data genera las operaciones SQL a partir de esta interfaz. */
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByNombreContainingIgnoreCaseOrMarcaContainingIgnoreCaseOrderByIdAsc(
        String nombre, String marca);
}
