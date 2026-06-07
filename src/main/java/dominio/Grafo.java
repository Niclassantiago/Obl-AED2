package dominio;

public class Grafo {

    private final int maxCentros;
    private int cantidadCentros;

    // centros[i] = centro logístico ubicado en el índice i (orden de registro).
    private final CentroLogistico[] centros;

    // Matriz de adyacencia dirigida. null = sin conexión.
    private final Conexion[][] adyacencia;

    // Costo total del último caminoMinimo calculado (ver getUltimoCostoMinimo).
    private int ultimoCostoMinimo;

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
        this.adyacencia = new Conexion[maxCentros][maxCentros];
        this.ultimoCostoMinimo = 0;
    }

    private int indiceDe(String codigo) {
        for (int i = 0; i < cantidadCentros; i++) {
            if (centros[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public void agregarCentro(CentroLogistico centro) {
        centros[cantidadCentros] = centro;
        cantidadCentros++;
    }

    public boolean existeCentro(String codigo) {
        return indiceDe(codigo) != -1;
    }

    public CentroLogistico obtenerCentro(String codigo) {
        int i = indiceDe(codigo);
        return (i == -1) ? null : centros[i];
    }

    public boolean estaLleno() {
        return cantidadCentros >= maxCentros;
    }

    public void agregarConexion(String codigoOrigen, String codigoDestino, int distancia, int tiempo) {
        int i = indiceDe(codigoOrigen);
        int j = indiceDe(codigoDestino);
        adyacencia[i][j] = new Conexion(distancia, tiempo);
    }

    public boolean existeConexion(String codigoOrigen, String codigoDestino) {
        int i = indiceDe(codigoOrigen);
        int j = indiceDe(codigoDestino);
        if (i == -1 || j == -1) {
            return false;
        }
        return adyacencia[i][j] != null;
    }


    /**
     * BFS por niveles desde el centro 'codigoOrigen'. Devuelve los centros
     * alcanzables usando a lo sumo 'cantidad' conexiones (hops), INCLUYENDO al
     * propio origen (alcanzable con 0 conexiones), ordenados por código
     * creciente y sin repetidos.
     *
     * El recorrido usa la Cola genérica. Para devolverlos ordenados por código
     * (el BFS los descubre por nivel, no por código) se vuelcan en un ABB por
     * código y se listan en in-orden ascendente. El ABB y el 'visitado[]'
     * garantizan que no haya repetidos.
     */
    public Lista<CentroLogistico> centrosHastaNConexiones(String codigoOrigen, int cantidad) {
        Lista<CentroLogistico> resultado = new Lista<>();
        int origen = indiceDe(codigoOrigen);
        if (origen == -1) {
            return resultado; // defensivo: el llamador ya validó la existencia
        }

        boolean[] visitado = new boolean[cantidadCentros];
        int[] nivel = new int[cantidadCentros];
        ABB<CentroPorCodigo> ordenados = new ABB<>();

        Cola<Integer> cola = new Cola<>();
        visitado[origen] = true;
        nivel[origen] = 0;
        ordenados.insertar(new CentroPorCodigo(centros[origen]));
        cola.encolar(origen);

        while (!cola.estaVacia()) {
            int u = cola.desencolar();
            // No expandir más allá del límite de conexiones permitido.
            if (nivel[u] == cantidad) {
                continue;
            }
            for (int v = 0; v < cantidadCentros; v++) {
                if (adyacencia[u][v] != null && !visitado[v]) {
                    visitado[v] = true;
                    nivel[v] = nivel[u] + 1;
                    ordenados.insertar(new CentroPorCodigo(centros[v]));
                    cola.encolar(v);
                }
            }
        }

        // Volcar el ABB (ascendente por código) a la lista de resultado.
        Lista<CentroPorCodigo> asc = ordenados.listarAscendente();
        for (int i = 0; i < asc.getCantidad(); i++) {
            resultado.agregarAlFinal(asc.obtener(i).getCentro());
        }
        return resultado;
    }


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


    public int getUltimoCostoMinimo() {
        return ultimoCostoMinimo;
    }
}
