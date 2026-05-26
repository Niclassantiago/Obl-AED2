package dominio;

/**
 * Envuelve una Mercaderia para poder insertarla en un ABB ordenado por CÓDIGO.
 * Implementa Comparable comparando por el codigo.
 *
 * NOTA DE EQUIPO: lo usa Persona 2 (ops 06, 07).
 */
public class MercaderiaPorCodigo implements Comparable<MercaderiaPorCodigo> {

    private final Mercaderia mercaderia;

    public MercaderiaPorCodigo(Mercaderia mercaderia) {
        this.mercaderia = mercaderia;
    }

    public Mercaderia getMercaderia() {
        return mercaderia;
    }

    @Override
    public int compareTo(MercaderiaPorCodigo otra) {
        return this.mercaderia.getCodigo().compareTo(otra.mercaderia.getCodigo());
    }

    @Override
    public String toString() {
        return mercaderia.toString();
    }
}
