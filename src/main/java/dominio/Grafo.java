package dominio;

/**
 * Grafo DIRIGIDO de centros logísticos.
 *
 * La letra aclara que el grafo NO necesita ser genérico.
 * Las conexiones NO son bidireccionales: una conexión A->B no implica B->A.
 *
 * ============================================================
 * RESPONSABLE: Persona 2 (dueña del Grafo + Cola).
 * ============================================================
 *
 * IMPORTANTE: las FIRMAS públicas las acuerda el equipo en la reunión,
 * porque Persona 1 las usa para la operación 11.
 *
 * Sugerencia de implementación: matriz de adyacencia de tamaño maxCentros.
 * Como cada conexión tiene DOS pesos (distancia y tiempo), conviene tener
 * dos matrices, o una matriz de objetos Conexion. El centro logístico se
 * mapea a un índice de fila/columna (p. ej. en el orden en que se registran).
 *
 * Estructuras a NO usar: ArrayList, HashMap, etc. (prohibido por la letra).
 */
public class Grafo {

    private final int maxCentros;
    private int cantidadCentros;

    // TODO Persona 2: estructura para mapear codigo de centro -> indice
    //                 y para guardar los CentroLogistico.
    // TODO Persona 2: matriz/es de adyacencia para distancia y tiempo.

    public Grafo(int maxCentros) {
        this.maxCentros = maxCentros;
        this.cantidadCentros = 0;
        // TODO Persona 2: inicializar matrices y estructuras.
    }

    /**
     * Agrega un centro logístico al grafo (le asigna un índice).
     * Precondición: hay lugar (cantidadCentros < maxCentros).
     * TODO Persona 2.
     */
    public void agregarCentro(CentroLogistico centro) {
        // TODO Persona 2
    }

    /**
     * Indica si existe un centro con ese codigo.
     * TODO Persona 2.
     */
    public boolean existeCentro(String codigo) {
        // TODO Persona 2
        return false;
    }

    /**
     * Devuelve el centro con ese codigo, o null.
     * TODO Persona 2.
     */
    public CentroLogistico obtenerCentro(String codigo) {
        // TODO Persona 2
        return null;
    }

    public boolean estaLleno() {
        return cantidadCentros >= maxCentros;
    }

    /**
     * Registra una conexión dirigida origen -> destino con distancia y tiempo.
     * Precondición: ambos centros existen.
     * TODO Persona 2.
     */
    public void agregarConexion(String codigoOrigen, String codigoDestino, int distancia, int tiempo) {
        // TODO Persona 2
    }

    /**
     * Indica si existe una conexión dirigida origen -> destino.
     * TODO Persona 2.
     */
    public boolean existeConexion(String codigoOrigen, String codigoDestino) {
        // TODO Persona 2
        return false;
    }

    /**
     * Operación 11: centros alcanzables desde 'codigoOrigen' usando
     * hasta 'cantidad' conexiones (BFS por niveles). Sin repetidos.
     * Devuelve los CentroLogistico alcanzables (sin incluir el origen,
     * o incluyéndolo según se acuerde con el docente/pruebas).
     *
     * Usa la Cola&lt;T&gt; genérica del equipo.
     *
     * TODO Persona 1 (consume el grafo de Persona 2).
     */
    public Lista<CentroLogistico> centrosHastaNConexiones(String codigoOrigen, int cantidad) {
        // TODO Persona 1
        return new Lista<>();
    }

    /**
     * Operaciones 12 y 13: camino de costo mínimo (Dijkstra).
     * El parámetro 'usarTiempo' decide el peso: true -> tiempo, false -> distancia.
     * Devuelve el camino como Lista de centros (origen y destino incluidos).
     * El costo total se puede exponer aparte (ver getUltimoCostoMinimo) o
     * devolver una clase auxiliar Camino. Acordarlo en la reunión.
     *
     * TODO Persona 2.
     */
    public Lista<CentroLogistico> caminoMinimo(String codigoOrigen, String codigoDestino, boolean usarTiempo) {
        // TODO Persona 2
        return new Lista<>();
    }

    /**
     * Costo total del último caminoMinimo calculado (km o minutos).
     * Alternativa: crear una clase Camino que agrupe lista + costo.
     * TODO Persona 2.
     */
    public int getUltimoCostoMinimo() {
        // TODO Persona 2
        return 0;
    }
}
