package dominio;

/**
 * Envuelve un CentroLogistico para poder insertarlo en un ABB ordenado por
 * CÓDIGO. Lo usa la operación 11: tras el BFS, los centros alcanzables se
 * vuelcan en un ABB para obtenerlos ordenados por código (ascendente) y sin
 * repetidos, sin recurrir a java.util.
 */
public class CentroPorCodigo implements Comparable<CentroPorCodigo> {

    private final CentroLogistico centro;
    private final String codigo;

    public CentroPorCodigo(CentroLogistico centro) {
        this.centro = centro;
        this.codigo = centro.getCodigo();
    }

    public CentroLogistico getCentro() {
        return centro;
    }

    @Override
    public int compareTo(CentroPorCodigo otro) {
        return this.codigo.compareTo(otro.codigo);
    }

    @Override
    public String toString() {
        return centro.toString();
    }
}
