package dominio;

import interfaz.Categoria;

/**
 * Representa una mercadería del sistema.
 * El id y el codigo son identificadores únicos.
 *
 * NOTA DE EQUIPO: clase de dominio simple. Hacerla JUNTOS al inicio.
 */
public class Mercaderia {

    private final String id;
    private final String codigo;
    private final String descripcion;
    private final boolean fragil;
    private final Categoria categoria;

    public Mercaderia(String id, String codigo, String descripcion, boolean fragil, Categoria categoria) {
        this.id = id;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.fragil = fragil;
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isFragil() {
        return fragil;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    /**
     * Formato pedido por la letra para valorString:
     * id;codigo;descripcion;fragil;categoria
     */
    @Override
    public String toString() {
        return id + ";" + codigo + ";" + descripcion + ";" + fragil + ";" + categoria.getTexto();
    }
}
