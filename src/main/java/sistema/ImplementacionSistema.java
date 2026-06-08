package sistema;

import interfaz.*;
import dominio.*;

/**
 * OBLIGATORIO AED2 - MARZO 2026
 * Integrante 1: Niclas Avellaneda - 271942
 * Integrante 2: Joaquin De Sosa - 325133
 */
public class ImplementacionSistema implements Sistema {

    // Mercaderías indexadas por id (ops 02, 03, 04, 05).
    private ABB<MercaderiaPorId> mercaderiasPorId;

    // Mercaderías indexadas por código (ops 06, 07).
    private ABB<MercaderiaPorCodigo> mercaderiasPorCodigo;

    // Un ABB de mercaderías (por id) por cada categoría (op 08).
    // El índice del arreglo se corresponde con Categoria.getIndice().
    private ABB<MercaderiaPorId>[] mercaderiasPorCategoria;

    // Grafo de centros logísticos (ops 09 a 13).
    private Grafo grafoCentrosLogisticos;

    private int maxCentros;
    private boolean inicializado;


    @Override
    @SuppressWarnings("unchecked")
    public Retorno inicializarSistema(int maxCentros) {
        if (maxCentros <= 3) {
            return Retorno.error1("maxCentros debe ser mayor a 3");
        }

        this.maxCentros = maxCentros;
        this.mercaderiasPorId = new ABB<>();
        this.mercaderiasPorCodigo = new ABB<>();

        // Un ABB por cada categoría. El arreglo de un ABB por categoría es lo que
        // permite que la op 08 sea O(k). El new ABB[...] genera el warning
        // "unchecked", inevitable al crear arreglos de tipos genéricos.
        this.mercaderiasPorCategoria = new ABB[Categoria.values().length];
        for (int i = 0; i < mercaderiasPorCategoria.length; i++) {
            mercaderiasPorCategoria[i] = new ABB<>();
        }

        this.grafoCentrosLogisticos = new Grafo(maxCentros);
        this.inicializado = true;
        return Retorno.ok();
    }

    @Override
    public Retorno registrarMercaderia(String id, String codigo, String descripcion,
                                       boolean fragil, Categoria categoria) {
        if (esVacio(id) || esVacio(codigo) || esVacio(descripcion) || categoria == null) {
            return Retorno.error1("Todos los parámetros son obligatorios.");
        }
        // Formato AA-BBB-CCCCCC: AA letras, BBB 3 dígitos, CCCCCC 6 alfanuméricos.
        if (!codigo.matches("[A-Za-z]{2}-[0-9]{3}-[A-Za-z0-9]{6}")) {
            return Retorno.error2("El código no cumple el formato AA-BBB-CCCCCC.");
        }
        if (mercaderiasPorId.existe(MercaderiaPorId.clave(id))) {
            return Retorno.error3("Ya existe una mercadería con ese id.");
        }
        if (mercaderiasPorCodigo.existe(MercaderiaPorCodigo.clave(codigo))) {
            return Retorno.error4("Ya existe una mercadería con ese código.");
        }

        Mercaderia mercaderia = new Mercaderia(id, codigo, descripcion, fragil, categoria);
        MercaderiaPorId porId = new MercaderiaPorId(mercaderia);
        mercaderiasPorId.insertar(porId);
        mercaderiasPorCodigo.insertar(new MercaderiaPorCodigo(mercaderia));
        mercaderiasPorCategoria[categoria.getIndice()].insertar(porId);

        return Retorno.ok();
    }

    @Override
    public Retorno buscarMercaderiaPorId(String id) {
        if (esVacio(id)) {
            return Retorno.error1("El id es obligatorio.");
        }
        MercaderiaPorId clave = MercaderiaPorId.clave(id);
        // valorEntero: cantidad de nodos recorridos durante la búsqueda.
        int visitados = mercaderiasPorId.contarVisitadosEnBusqueda(clave);
        MercaderiaPorId encontrada = mercaderiasPorId.buscar(clave);
        if (encontrada == null) {
            return Retorno.error2("No existe una mercadería con ese id.");
        }
        return Retorno.ok(visitados, encontrada.getMercaderia().toString());
    }

    @Override
    public Retorno listarMercaderiasPorIdAscendente() {
        // Recorrido in-orden ascendente del ABB por id, O(n).
        Lista<MercaderiaPorId> listado = mercaderiasPorId.listarAscendente();
        return Retorno.ok(listado.comoString("|"));
    }

    @Override
    public Retorno listarMercaderiasPorIdDescendente() {
        // Recorrido in-orden descendente del ABB por id, O(n).
        Lista<MercaderiaPorId> listado = mercaderiasPorId.listarDescendente();
        return Retorno.ok(listado.comoString("|"));
    }

    @Override
    public Retorno buscarMercaderiaPorCodigo(String codigo) {
        if (esVacio(codigo)) {
            return Retorno.error1("El código es obligatorio.");
        }
        // Búsqueda en el ABB indexado por código, O(log n) promedio.
        MercaderiaPorCodigo clave = MercaderiaPorCodigo.clave(codigo);
        int visitados = mercaderiasPorCodigo.contarVisitadosEnBusqueda(clave);
        MercaderiaPorCodigo encontrada = mercaderiasPorCodigo.buscar(clave);
        if (encontrada == null) {
            return Retorno.error2("No existe una mercadería con ese código.");
        }
        return Retorno.ok(visitados, encontrada.getMercaderia().toString());
    }

    @Override
    public Retorno listarMercaderiasPorCodigoAscendente() {
        // Recorrido in-orden ascendente del ABB por código, O(n).
        Lista<MercaderiaPorCodigo> listado = mercaderiasPorCodigo.listarAscendente();
        return Retorno.ok(listado.comoString("|"));
    }

    @Override
    public Retorno listarMercaderiasPorCategoria(Categoria unaCategoria) {
        // Va directo al ABB de esa categoría y lo recorre ascendente por id.
        // Es O(k) porque solo recorre los k elementos de esa categoría.
        Lista<MercaderiaPorId> listado = mercaderiasPorCategoria[unaCategoria.getIndice()].listarAscendente();
        return Retorno.ok(listado.comoString("|"));
    }

    @Override
    public Retorno registrarCentroLogistico(String codigo, String nombre,
                                            String departamento, String direccion) {
        // Orden de validación: 1) lleno, 2) vacío/null, 3) duplicado.
        if (grafoCentrosLogisticos.estaLleno()) {
            return Retorno.error1("Ya se alcanzó el máximo de centros (maxCentros)");
        }
        if (esVacio(codigo) || esVacio(nombre) || esVacio(departamento) || esVacio(direccion)) {
            return Retorno.error2("codigo, nombre, departamento y direccion no pueden ser vacíos ni null");
        }
        if (grafoCentrosLogisticos.existeCentro(codigo)) {
            return Retorno.error3("Ya existe un centro logístico con ese codigo");
        }

        CentroLogistico centro = new CentroLogistico(codigo, nombre, departamento, direccion);
        grafoCentrosLogisticos.agregarCentro(centro);
        return Retorno.ok();
    }

    @Override
    public Retorno registrarConexion(String codigoOrigen, String codigoDestino,
                                     int distancia, int tiempo) {
        // Orden de validación: 1) vacío/null, 2) no existe origen, 3) no existe
        // destino, 4) distancia<=0, 5) tiempo<=0, 6) conexión ya existe.
        if (esVacio(codigoOrigen) || esVacio(codigoDestino)) {
            return Retorno.error1("Los códigos de origen y destino no pueden ser vacíos ni null");
        }
        if (!grafoCentrosLogisticos.existeCentro(codigoOrigen)) {
            return Retorno.error2("No existe el centro logístico de origen");
        }
        if (!grafoCentrosLogisticos.existeCentro(codigoDestino)) {
            return Retorno.error3("No existe el centro logístico de destino");
        }
        if (distancia <= 0) {
            return Retorno.error4("La distancia debe ser mayor a cero");
        }
        if (tiempo <= 0) {
            return Retorno.error5("El tiempo debe ser mayor a cero");
        }
        if (grafoCentrosLogisticos.existeConexion(codigoOrigen, codigoDestino)) {
            return Retorno.error6("Ya existe una conexión de ese origen a ese destino");
        }

        grafoCentrosLogisticos.agregarConexion(codigoOrigen, codigoDestino, distancia, tiempo);
        return Retorno.ok();
    }

    @Override
    public Retorno redCentrosPorCantidadDeConexiones(String codigoOrigen, int cantidad) {
        if (cantidad < 0) {
            return Retorno.error1("La cantidad de conexiones no puede ser negativa");
        }
        if (esVacio(codigoOrigen)) {
            return Retorno.error2("El código de origen no puede ser vacío ni null");
        }
        if (!grafoCentrosLogisticos.existeCentro(codigoOrigen)) {
            return Retorno.error3("No existe un centro logístico con ese código");
        }

        // BFS por niveles (≤ cantidad conexiones), ya ordenado por código y sin
        // repetidos. El toString de CentroLogistico da el formato pedido.
        Lista<CentroLogistico> centros = grafoCentrosLogisticos.centrosHastaNConexiones(codigoOrigen, cantidad);
        return Retorno.ok(centros.comoString("|"));
    }

    @Override
    public Retorno viajeCostoMinimoDistancia(String codigoOrigen, String codigoDestino) {
        // Dijkstra usando la distancia como peso.
        return viajeCostoMinimo(codigoOrigen, codigoDestino, false);
    }

    @Override
    public Retorno viajeCostoMinimoTiempo(String codigoOrigen, String codigoDestino) {
        // Dijkstra usando el tiempo como peso.
        return viajeCostoMinimo(codigoOrigen, codigoDestino, true);
    }

    /**
     * Lógica común a las ops 12 y 13. Lo único que cambia es el peso a minimizar,
     * decidido por 'usarTiempo' (true = minutos, false = km).
     *
     * Orden de validación: 1) vacío/null, 2) no existe origen, 3) no existe
     * destino, 4) no hay camino. En OK: valorEntero = costo total (km o min),
     * valorString = camino completo origen..destino separado por "|" (sin "|" final).
     */
    private Retorno viajeCostoMinimo(String codigoOrigen, String codigoDestino, boolean usarTiempo) {
        if (esVacio(codigoOrigen) || esVacio(codigoDestino)) {
            return Retorno.error1("Los códigos de origen y destino no pueden ser vacíos ni null");
        }
        if (!grafoCentrosLogisticos.existeCentro(codigoOrigen)) {
            return Retorno.error2("No existe el centro logístico de origen");
        }
        if (!grafoCentrosLogisticos.existeCentro(codigoDestino)) {
            return Retorno.error3("No existe el centro logístico de destino");
        }

        Lista<CentroLogistico> camino = grafoCentrosLogisticos.caminoMinimo(codigoOrigen, codigoDestino, usarTiempo);

        // Lista vacía = no hay camino. Si origen == destino devuelve un único
        // centro y costo 0, lo cual es OK (por eso se mira la lista, no el costo).
        if (camino.estaVacia()) {
            return Retorno.error4("No existe camino entre el origen y el destino");
        }

        int costo = grafoCentrosLogisticos.getUltimoCostoMinimo();
        // El toString de CentroLogistico ya da el formato pedido por la letra.
        String valorString = camino.comoString("|");
        return Retorno.ok(costo, valorString);
    }

    /**
     * Un String se considera vacío si es null o si, al quitarle los espacios, no
     * queda nada (la letra trata " " como vacío, por eso se usa trim()).
     */
    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
