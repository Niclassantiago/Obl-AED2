package dominio;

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
