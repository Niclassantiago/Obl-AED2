package dominio;

/**
 * Envuelve una Mercaderia para poder insertarla en un ABB ordenado por ID.
 * Implementa Comparable comparando por el id.
 *
 * Por qué existe: el ABB es genérico (ABB&lt;T extends Comparable&lt;T&gt;&gt;) y
 * necesitamos meter la MISMA mercadería en dos árboles distintos, uno ordenado
 * por id y otro por codigo. Cada wrapper define un criterio de orden distinto.
 *
 * NOTA DE EQUIPO: lo usa Persona 1 (ABB + ops 02,03,04).
 */
public class MercaderiaPorId implements Comparable<MercaderiaPorId> {

    private final Mercaderia mercaderia;
    private final String id;

    public MercaderiaPorId(Mercaderia mercaderia) {
        this.mercaderia = mercaderia;
        this.id = mercaderia.getId();
    }

    private MercaderiaPorId(String id) {
        this.mercaderia = null;
        this.id = id;
    }

    /**
     * Clave de búsqueda por id: lleva solo el id (lo único que participa en
     * compareTo), sin fabricar una Mercaderia ficticia. Se mantiene junto a
     * compareTo para que ambos cambien siempre en conjunto.
     */
    public static MercaderiaPorId clave(String id) {
        return new MercaderiaPorId(id);
    }

    public Mercaderia getMercaderia() {
        return mercaderia;
    }

    @Override
    public int compareTo(MercaderiaPorId otra) {
        return this.id.compareTo(otra.id);
    }

    @Override
    public String toString() {
        return mercaderia.toString();
    }
}
