package dominio;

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
