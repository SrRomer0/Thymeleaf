package es.etg.daw.dawes.thym.productos.domain.model.producto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class Producto {
    private ProductoId id;
    private String nombre;
    private Double precio;

    public Producto() {

    };
}
