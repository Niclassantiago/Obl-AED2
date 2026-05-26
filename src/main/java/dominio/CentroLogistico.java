package dominio;

/**
 * Representa un centro logístico. El codigo es identificador único.
 *
 * NOTA DE EQUIPO: clase de dominio simple. Hacerla JUNTOS al inicio.
 */
public class CentroLogistico {

    private final String codigo;
    private final String nombre;
    private final String departamento;
    private final String direccion;

    public CentroLogistico(String codigo, String nombre, String departamento, String direccion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.departamento = departamento;
        this.direccion = direccion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getDireccion() {
        return direccion;
    }

    /**
     * Formato pedido por la letra para los listados de centros:
     * id;nombre;departamento;direccion
     * (la letra usa "id" pero el identificador del centro es el codigo).
     */
    @Override
    public String toString() {
        return codigo + ";" + nombre + ";" + departamento + ";" + direccion;
    }
}
