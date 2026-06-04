package dominio;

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

    @Override
    public String toString() {
        return codigo + ";" + nombre + ";" + departamento + ";" + direccion;
    }
}
