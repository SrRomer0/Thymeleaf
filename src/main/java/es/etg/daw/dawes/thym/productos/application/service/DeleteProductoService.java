package es.etg.daw.dawes.thym.productos.application.service;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.thym.productos.application.usecase.DeleteProductoUseCase;
import es.etg.daw.dawes.thym.productos.domain.model.producto.ProductoId;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class DeleteProductoService {

    private final DeleteProductoUseCase deleteProductoUseCase;

    public void deleteById(ProductoId id) {
        deleteProductoUseCase.deleteById(id);
    }
}
