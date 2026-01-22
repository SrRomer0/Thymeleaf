package es.etg.daw.dawes.thym.productos.domain.repository;

import es.etg.daw.dawes.thym.common.domain.repository.CRUDRepository;
import es.etg.daw.dawes.thym.productos.domain.model.producto.Producto;
import es.etg.daw.dawes.thym.productos.domain.model.producto.ProductoId;

public interface  ProductoRepository extends CRUDRepository<Producto, ProductoId>{
    
}
