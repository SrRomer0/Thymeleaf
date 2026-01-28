package es.etg.daw.dawes.thym.productos.infraestructure.web.enums;

/**
 * Contiene el listado de plantillas JSPs
 */
public enum ThymView {

    PRODUCT_LIST("productos-lista"),
    PRODUCT_LIST_PDF("pdf/productos-lista"),
    PRODUCT_FORM("productos-formulario"),
    PRODUCT_FORM_DELETE("productos-eliminar"),
    PRODUCT_DETAIL("productos-detalle"),
    PRODUCT_CREATED("productos-creado"),
    PRODUCT_DELETED("productos-eliminado"),
    ERROR_GENERIC("error/error-general");

    private final String path;

    ThymView(String path) {
        this.path = path;
    }

    public String getPath() {
        return this.path;
    } 
}
