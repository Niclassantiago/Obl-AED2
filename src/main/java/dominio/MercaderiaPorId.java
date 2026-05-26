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

    public MercaderiaPorId(Mercaderia mercaderia) {
        this.mercaderia = mercaderia;
    }

    public Mercaderia getMercaderia() {
        return mercaderia;
    }

    @Override
    public int compareTo(MercaderiaPorId otra) {
        return this.mercaderia.getId().compareTo(otra.mercaderia.getId());
    }

    @Override
    public String toString() {
        return mercaderia.toString();
    }
}
