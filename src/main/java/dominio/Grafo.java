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
 * REPRESENTACIÓN ELEGIDA:
 *   - Un arreglo 'centros' donde el índice de cada centro es el orden en
 *     que se registró. El mapeo codigo -> índice se resuelve por búsqueda
 *     lineal (indiceDe), porque la letra prohíbe HashMap y las operaciones
 *     de grafo no tienen restricción de eficiencia.
 *   - Una matriz de adyacencia 'adyacencia' de tamaño maxCentros x maxCentros.
 *     adyacencia[i][j] == null  -> NO hay conexión de i a j.
 *     adyacencia[i][j] != null  -> hay conexión, y el objeto Conexion guarda
 *                                  los DOS pesos (distancia en km y tiempo en min).
 *
 * Estructuras a NO usar: ArrayList, HashMap, etc. (prohibido por la letra).
 * Acá solo se usan arreglos nativos, permitidos.
 */
public class Grafo {

    private final int maxCentros;
    private int cantidadCentros;

    // centros[i] = centro logístico ubicado en el índice i (orden de registro).
    private final CentroLogistico[] centros;

    // Matriz de adyacencia dirigida. null = sin conexión.
    private final Conexion[][] adyacencia;

    // Costo total del último caminoMinimo calculado (ver getUltimoCostoMinimo).
    private int ultimoCostoMinimo;

    /**
     * Guarda los dos pesos de una conexión dirigida.
     * Tener un objeto (en vez de dos matrices de int separadas) mantiene
     * los dos pesos juntos y deja claro con null cuándo no hay arista.
     */
    private static class Conexion {
        final int distancia; // km
        final int tiempo;    // minutos

        Conexion(int distancia, int tiempo) {
            this.distancia = distancia;
            this.tiempo = tiempo;
        }
    }

    public Grafo(int maxCentros) {
        this.maxCentros = maxCentros;
        this.cantidadCentros = 0;
        this.centros = new CentroLogistico[maxCentros];
        this.adyacencia = new Conexion[maxCentros][maxCentros]; // todo null por defecto
        this.ultimoCostoMinimo = 0;
    }

    /**
     * Devuelve el índice del centro con ese codigo, o -1 si no existe.
     * Búsqueda lineal O(cantidadCentros).
     * Método auxiliar interno (lo usa todo el resto del grafo).
     */
    private int indiceDe(String codigo) {
        for (int i = 0; i < cantidadCentros; i++) {
            if (centros[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Agrega un centro logístico al grafo (le asigna el siguiente índice libre).
     * Precondición: hay lugar (cantidadCentros < maxCentros).
     */
    public void agregarCentro(CentroLogistico centro) {
        centros[cantidadCentros] = centro;
        cantidadCentros++;
    }

    /**
     * Indica si existe un centro con ese codigo.
     */
    public boolean existeCentro(String codigo) {
        return indiceDe(codigo) != -1;
    }

    /**
     * Devuelve el centro con ese codigo, o null.
     */
    public CentroLogistico obtenerCentro(String codigo) {
        int i = indiceDe(codigo);
        return (i == -1) ? null : centros[i];
    }

    public boolean estaLleno() {
        return cantidadCentros >= maxCentros;
    }

    /**
     * Registra una conexión dirigida origen -> destino con distancia y tiempo.
     * Precondición: ambos centros existen (lo valida ImplementacionSistema).
     */
    public void agregarConexion(String codigoOrigen, String codigoDestino, int distancia, int tiempo) {
        int i = indiceDe(codigoOrigen);
        int j = indiceDe(codigoDestino);
        adyacencia[i][j] = new Conexion(distancia, tiempo);
    }

    /**
     * Indica si existe una conexión dirigida origen -> destino.
     */
    public boolean existeConexion(String codigoOrigen, String codigoDestino) {
        int i = indiceDe(codigoOrigen);
        int j = indiceDe(codigoDestino);
        if (i == -1 || j == -1) {
            return false;
        }
        return adyacencia[i][j] != null;
    }

    /**
     * Operación 11: centros alcanzables desde 'codigoOrigen' usando
     * hasta 'cantidad' conexiones (BFS por niveles). Sin repetidos.
     *
     * Usa la Cola&lt;T&gt; genérica del equipo.
     *
     * TODO Persona 1 (consume el grafo de Persona 2).
     *
     * NOTA PARA PERSONA 1: todo lo que necesitás ya está disponible dentro
     * de esta clase: 'centros', 'cantidadCentros', la matriz 'adyacencia',
     * el auxiliar indiceDe(codigo) y la Cola genérica. Para el BFS por niveles
     * conviene un boolean[cantidadCentros] de visitados y encolar índices
     * (Cola&lt;Integer&gt;) junto con el nivel, o encolar por tandas.
     */
    public Lista<CentroLogistico> centrosHastaNConexiones(String codigoOrigen, int cantidad) {
        // TODO Persona 1
        return new Lista<>();
    }

    /**
     * Operaciones 12 y 13: camino de costo mínimo (Dijkstra).
     * El parámetro 'usarTiempo' decide el peso: true -> tiempo, false -> distancia.
     * Devuelve el camino como Lista de centros (origen y destino incluidos).
     * Si no hay camino, devuelve una Lista vacía (lo interpreta el llamador
     * como ERROR_4). El costo total queda en getUltimoCostoMinimo().
     *
     * Dijkstra O(V^2) con arreglos nativos: en cada paso se busca el no
     * visitado de menor distancia con un barrido lineal. Es suficiente porque
     * estas operaciones NO tienen restricción de eficiencia, y evita tener que
     * implementar una cola de prioridad (que además no podríamos tomar de
     * java.util).
     */
    public Lista<CentroLogistico> caminoMinimo(String codigoOrigen, String codigoDestino, boolean usarTiempo) {
        int origen = indiceDe(codigoOrigen);
        int destino = indiceDe(codigoDestino);

        Lista<CentroLogistico> camino = new Lista<>();
        if (origen == -1 || destino == -1) {
            ultimoCostoMinimo = 0;
            return camino; // defensivo: el llamador ya validó la existencia
        }

        int n = cantidadCentros;
        int[] dist = new int[n];
        boolean[] visitado = new boolean[n];
        int[] previo = new int[n];

        for (int i = 0; i < n; i++) {
            dist[i] = Integer.MAX_VALUE; // "infinito"
            previo[i] = -1;
        }
        dist[origen] = 0;

        for (int paso = 0; paso < n; paso++) {
            // 1) Elegir el nodo no visitado con menor distancia conocida.
            int u = -1;
            int mejor = Integer.MAX_VALUE;
            for (int v = 0; v < n; v++) {
                if (!visitado[v] && dist[v] < mejor) {
                    mejor = dist[v];
                    u = v;
                }
            }

            // Si no hay alcanzable, no tiene sentido seguir.
            if (u == -1) {
                break;
            }
            visitado[u] = true;

            // Optimización: si ya fijé el destino, su distancia es definitiva.
            if (u == destino) {
                break;
            }

            // 2) Relajar las aristas salientes de u.
            for (int v = 0; v < n; v++) {
                Conexion c = adyacencia[u][v];
                if (c != null && !visitado[v]) {
                    int peso = usarTiempo ? c.tiempo : c.distancia;
                    // dist[u] != MAX_VALUE garantizado: u salió de la cola con valor finito.
                    if (dist[u] + peso < dist[v]) {
                        dist[v] = dist[u] + peso;
                        previo[v] = u;
                    }
                }
            }
        }

        // ¿Es alcanzable el destino?
        if (dist[destino] == Integer.MAX_VALUE) {
            ultimoCostoMinimo = 0;
            return camino; // vacío -> el llamador devuelve ERROR_4
        }

        ultimoCostoMinimo = dist[destino];

        // 3) Reconstruir el camino destino..origen siguiendo 'previo',
        //    guardándolo en un arreglo para luego volcarlo en orden origen->destino.
        int[] reverso = new int[n];
        int tope = 0;
        int actual = destino;
        while (actual != -1) {
            reverso[tope] = actual;
            tope++;
            actual = previo[actual];
        }
        for (int i = tope - 1; i >= 0; i--) {
            camino.agregarAlFinal(centros[reverso[i]]);
        }

        return camino;
    }

    /**
     * Costo total del último caminoMinimo calculado (km o minutos según
     * el 'usarTiempo' de esa llamada). Vale 0 si no hubo camino.
     */
    public int getUltimoCostoMinimo() {
        return ultimoCostoMinimo;
    }
}
