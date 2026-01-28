package es.etg.daw.dawes.thym.productos.application.usecase;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.thym.productos.domain.model.producto.ProductoId;
import es.etg.daw.dawes.thym.productos.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeleteProductoUseCase {

    private final ProductoRepository productoRepository;

    public void deleteById(ProductoId id) {
        productoRepository.deleteById(id);
    }
}
