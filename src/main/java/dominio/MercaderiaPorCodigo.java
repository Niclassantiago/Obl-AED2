package dominio;

/**
 * Envuelve una Mercaderia para poder insertarla en un ABB ordenado por CÓDIGO.
 * Implementa Comparable comparando por el codigo.
 *
 * NOTA DE EQUIPO: lo usa Persona 2 (ops 06, 07).
 */
public class MercaderiaPorCodigo implements Comparable<MercaderiaPorCodigo> {

    private final Mercaderia mercaderia;
    private final String codigo;

    public MercaderiaPorCodigo(Mercaderia mercaderia) {
        this.mercaderia = mercaderia;
        this.codigo = mercaderia.getCodigo();
    }

    private MercaderiaPorCodigo(String codigo) {
        this.mercaderia = null;
        this.codigo = codigo;
    }

    /**
     * Clave de búsqueda por código: lleva solo el código (lo único que participa
     * en compareTo), sin fabricar una Mercaderia ficticia. Se mantiene junto a
     * compareTo para que ambos cambien siempre en conjunto.
     */
    public static MercaderiaPorCodigo clave(String codigo) {
        return new MercaderiaPorCodigo(codigo);
    }

    public Mercaderia getMercaderia() {
        return mercaderia;
    }

    @Override
    public int compareTo(MercaderiaPorCodigo otra) {
        return this.codigo.compareTo(otra.codigo);
    }

    @Override
    public String toString() {
        return mercaderia.toString();
    }
}
