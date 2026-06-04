package sistema;

import interfaz.*;
import dominio.*;

/**
 * ============================================================
 *  OBLIGATORIO AED2 - MARZO 2026
 *  Integrante 1: [NOMBRE] - [NRO ESTUDIANTE]
 *  Integrante 2: [NOMBRE] - [NRO ESTUDIANTE]
 * ============================================================
 *
 * REPARTO DE TAREAS (división por estructura, para que ambos
 * dominen ABB y Grafo de cara a la defensa):
 *
 *   PERSONA 1 (dueña del ABB + Lista):
 *     - Implementa: ABB<T>, Lista<T>
 *     - Operaciones: 02, 03, 04  (mercaderías por id)
 *     - Operación de grafo: 11   (BFS - usa la Cola de Persona 2)
 *
 *   PERSONA 2 (dueña del Grafo + Cola):
 *     - Implementa: Grafo, Cola<T>
 *     - Operaciones: 09, 10, 12, 13  (centros y Dijkstra)
 *     - Operaciones de mercaderías (usan ABB): 05, 06, 07, 08
 *
 *   JUNTOS: operación 01 y clases de dominio simples
 *           (Mercaderia, CentroLogistico).
 *
 * RECORDATORIOS DE LA LETRA:
 *   - Prohibido ArrayList / HashMap y similares de java.util.
 *   - No imprimir nada en consola.
 *   - Los listados de valorString NO terminan en "|".
 *   - Respetar los órdenes de eficiencia pedidos.
 */
public class ImplementacionSistema implements Sistema {

    // ----- Estructuras del sistema (definir JUNTOS en la reunión) -----

    // Mercaderías indexadas por id  -> operaciones 02, 03, 04, 05
    private ABB<MercaderiaPorId> mercaderiasPorId;

    // Mercaderías indexadas por codigo -> operaciones 06, 07
    private ABB<MercaderiaPorCodigo> mercaderiasPorCodigo;

    // Un ABB de mercaderías (por id) por cada categoría -> operación 08
    // El índice del arreglo se corresponde con Categoria.getIndice().
    private ABB<MercaderiaPorId>[] mercaderiasPorCategoria;

    // Grafo de centros logísticos -> operaciones 09 a 13
    private Grafo grafo;

    private int maxCentros;
    private boolean inicializado;


    // ===================== 01 - JUNTOS =====================
    @Override
    @SuppressWarnings("unchecked")
    public Retorno inicializarSistema(int maxCentros) {
        // TODO JUNTOS:
        //  - validar ERROR_1 si maxCentros <= 3
        //  - crear los ABB, el arreglo de ABB por categoría y el Grafo
        //  - marcar inicializado = true y retornar Retorno.ok()
        if (maxCentros <= 3) {
            return Retorno.error1("maxCentros debe ser mayor a 3");
        }

        this.maxCentros = maxCentros;

        // ABB de mercaderías indexado por id (ops 02, 03, 04, 05)
        this.mercaderiasPorId = new ABB<>();

        // ABB de mercaderías indexado por código (ops 06, 07)
        this.mercaderiasPorCodigo = new ABB<>();

        // Un ABB por cada categoría (op 08). Categoria tiene 5 valores.
        this.mercaderiasPorCategoria = new ABB[Categoria.values().length];
        for (int i = 0; i < mercaderiasPorCategoria.length; i++) {
            mercaderiasPorCategoria[i] = new ABB<>();
        }

        // Grafo de centros logísticos (ops 09 a 13)
        this.grafo = new Grafo(maxCentros);

        this.inicializado = true;
        return Retorno.ok();

        //El arreglo genérico new ABB[...] genera un warning de Java ("unchecked") — es inevitable y normal cuando se
        // hacen arreglos de tipos genéricos, por eso va el @SuppressWarnings("unchecked").
        // Es una decisión de diseño válida y la pueden mencionar en la defensa: usar un arreglo de 5 ABB (uno por categoría)
        // es lo que permite que la operación 08 sea O(k), porque vas directo al ABB de esa categoría sin filtrar todo.
    }

    // ===================== 02 - PERSONA 1 =====================
    @Override
    public Retorno registrarMercaderia(String id, String codigo, String descripcion,
                                       boolean fragil, Categoria categoria) {
        // ERROR_1: algún parámetro vacío/null
        if (esVacio(id) || esVacio(codigo) || esVacio(descripcion) || categoria == null) {
            return Retorno.error1("Todos los parámetros son obligatorios.");
        }
        // ERROR_2: el codigo no cumple el formato AA-BBB-CCCCCC
        if (!codigo.matches("[A-Za-z]{2}-[0-9]{3}-[A-Za-z0-9]{6}")) {
            return Retorno.error2("El código no cumple el formato AA-BBB-CCCCCC.");
        }
        // ERROR_3: ya existe mercadería con ese id
        if (mercaderiasPorId.existe(MercaderiaPorId.clave(id))) {
            return Retorno.error3("Ya existe una mercadería con ese id.");
        }
        // ERROR_4: ya existe mercadería con ese codigo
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

    // ===================== 03 - PERSONA 1 =====================
    @Override
    public Retorno buscarMercaderiaPorId(String id) {
        // ERROR_1: id vacío/null
        if (esVacio(id)) {
            return Retorno.error1("El id es obligatorio.");
        }
        MercaderiaPorId clave = MercaderiaPorId.clave(id);
        // valorEntero: cantidad de nodos recorridos durante la búsqueda
        int visitados = mercaderiasPorId.contarVisitadosEnBusqueda(clave);
        MercaderiaPorId encontrada = mercaderiasPorId.buscar(clave);
        // ERROR_2: no existe
        if (encontrada == null) {
            return Retorno.error2("No existe una mercadería con ese id.");
        }
        return Retorno.ok(visitados, encontrada.getMercaderia().toString());
    }

    // ===================== 04 - PERSONA 1 =====================
    @Override
    public Retorno listarMercaderiasPorIdAscendente() {
        // Recorrido in-orden ascendente del ABB por id, O(n)
        Lista<MercaderiaPorId> listado = mercaderiasPorId.listarAscendente();
        return Retorno.ok(listado.comoString("|"));
    }

    // ----- Helpers de Persona 1 -----

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }

    // ===================== 05 - PERSONA 2 =====================
    @Override
    public Retorno listarMercaderiasPorIdDescendente() {
        // TODO Persona 2: recorrido in-orden descendente del ABB por id, O(n)
        return Retorno.noImplementada();
    }

    // ===================== 06 - PERSONA 2 =====================
    @Override
    public Retorno buscarMercaderiaPorCodigo(String codigo) {
        // TODO Persona 2:
        //  - ERROR_1 si codigo vacío/null ; ERROR_2 si no existe
        //  - valorString con los datos ; valorEntero con nodos recorridos
        return Retorno.noImplementada();
    }

    // ===================== 07 - PERSONA 2 =====================
    @Override
    public Retorno listarMercaderiasPorCodigoAscendente() {
        // TODO Persona 2: recorrido in-orden ascendente del ABB por codigo, O(n)
        return Retorno.noImplementada();
    }

    // ===================== 08 - PERSONA 2 =====================
    @Override
    public Retorno listarMercaderiasPorCategoria(Categoria unaCategoria) {
        // TODO Persona 2: recorrer SOLO el ABB de esa categoría -> O(k)
        return Retorno.noImplementada();
    }

    // ===================== 09 - PERSONA 2 =====================
    @Override
    public Retorno registrarCentroLogistico(String codigo, String nombre,
                                            String departamento, String direccion) {
        // Orden de validación según la letra: 1) lleno, 2) vacío/null, 3) duplicado.
        if (grafo.estaLleno()) {
            return Retorno.error1("Ya se alcanzó el máximo de centros (maxCentros)");
        }
        if (esVacio(codigo) || esVacio(nombre) || esVacio(departamento) || esVacio(direccion)) {
            return Retorno.error2("codigo, nombre, departamento y direccion no pueden ser vacíos ni null");
        }
        if (grafo.existeCentro(codigo)) {
            return Retorno.error3("Ya existe un centro logístico con ese codigo");
        }

        CentroLogistico centro = new CentroLogistico(codigo, nombre, departamento, direccion);
        grafo.agregarCentro(centro);
        return Retorno.ok();
    }

    // ===================== 10 - PERSONA 2 =====================
    @Override
    public Retorno registrarConexion(String codigoOrigen, String codigoDestino,
                                     int distancia, int tiempo) {
        // Orden de validación según la letra: 1) vacío/null, 2) no existe origen,
        // 3) no existe destino, 4) distancia<=0, 5) tiempo<=0, 6) conexión ya existe.
        if (esVacio(codigoOrigen) || esVacio(codigoDestino)) {
            return Retorno.error1("Los códigos de origen y destino no pueden ser vacíos ni null");
        }
        if (!grafo.existeCentro(codigoOrigen)) {
            return Retorno.error2("No existe el centro logístico de origen");
        }
        if (!grafo.existeCentro(codigoDestino)) {
            return Retorno.error3("No existe el centro logístico de destino");
        }
        if (distancia <= 0) {
            return Retorno.error4("La distancia debe ser mayor a cero");
        }
        if (tiempo <= 0) {
            return Retorno.error5("El tiempo debe ser mayor a cero");
        }
        if (grafo.existeConexion(codigoOrigen, codigoDestino)) {
            return Retorno.error6("Ya existe una conexión de ese origen a ese destino");
        }

        grafo.agregarConexion(codigoOrigen, codigoDestino, distancia, tiempo);
        return Retorno.ok();
    }

    // ===================== 11 - PERSONA 1 =====================
    @Override
    public Retorno redCentrosPorCantidadDeConexiones(String codigoOrigen, int cantidad) {
        // TODO Persona 1 (BFS sobre el grafo, usando la Cola genérica):
        //  - ERROR_1 cantidad < 0 ; ERROR_2 codigo vacío/null
        //  - ERROR_3 si el centro no está registrado
        //  - listar centros alcanzables ordenados por codigo, sin repetidos
        return Retorno.noImplementada();
    }

    // ===================== 12 - PERSONA 2 =====================
    @Override
    public Retorno viajeCostoMinimoDistancia(String codigoOrigen, String codigoDestino) {
        // Dijkstra usando DISTANCIA como peso (usarTiempo = false).
        return viajeCostoMinimo(codigoOrigen, codigoDestino, false);
    }

    // ===================== 13 - PERSONA 2 =====================
    @Override
    public Retorno viajeCostoMinimoTiempo(String codigoOrigen, String codigoDestino) {
        // Dijkstra usando TIEMPO como peso (usarTiempo = true).
        return viajeCostoMinimo(codigoOrigen, codigoDestino, true);
    }

    /**
     * Lógica común a las ops 12 y 13. Lo único que cambia entre ellas es el
     * peso a minimizar, decidido por 'usarTiempo' (true = minutos, false = km).
     *
     * Orden de validación (según la letra): 1) vacío/null, 2) no existe origen,
     * 3) no existe destino, 4) no hay camino.
     *
     * En OK: valorEntero = costo total (km o min), valorString = camino completo
     * origen..destino, con cada centro en formato "codigo;nombre;departamento;
     * direccion" separados por "|" (sin "|" final).
     */
    private Retorno viajeCostoMinimo(String codigoOrigen, String codigoDestino, boolean usarTiempo) {
        if (esVacio(codigoOrigen) || esVacio(codigoDestino)) {
            return Retorno.error1("Los códigos de origen y destino no pueden ser vacíos ni null");
        }
        if (!grafo.existeCentro(codigoOrigen)) {
            return Retorno.error2("No existe el centro logístico de origen");
        }
        if (!grafo.existeCentro(codigoDestino)) {
            return Retorno.error3("No existe el centro logístico de destino");
        }

        Lista<CentroLogistico> camino = grafo.caminoMinimo(codigoOrigen, codigoDestino, usarTiempo);

        // caminoMinimo devuelve una Lista vacía cuando no hay camino posible.
        // (Si origen == destino devuelve un único centro y costo 0, lo cual es OK.)
        if (camino.estaVacia()) {
            return Retorno.error4("No existe camino entre el origen y el destino");
        }

        int costo = grafo.getUltimoCostoMinimo();
        String valorString = camino.comoString("|"); // los toString de CentroLogistico ya dan el formato
        return Retorno.ok(costo, valorString);
    }


    // ===================== Auxiliares privados =====================

    /**
     * Un String se considera "vacío" si es null o si, al quitarle los espacios,
     * no queda nada. La letra (op 02) trata " " (solo espacios) como vacío,
     * por eso usamos trim().
     */
    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
