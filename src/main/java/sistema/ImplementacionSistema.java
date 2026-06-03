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
        if (mercaderiasPorId.existe(clavePorId(id))) {
            return Retorno.error3("Ya existe una mercadería con ese id.");
        }
        // ERROR_4: ya existe mercadería con ese codigo
        if (mercaderiasPorCodigo.existe(clavePorCodigo(codigo))) {
            return Retorno.error4("Ya existe una mercadería con ese código.");
        }

        Mercaderia mercaderia = new Mercaderia(id, codigo, descripcion, fragil, categoria);
        mercaderiasPorId.insertar(new MercaderiaPorId(mercaderia));
        mercaderiasPorCodigo.insertar(new MercaderiaPorCodigo(mercaderia));
        mercaderiasPorCategoria[categoria.getIndice()].insertar(new MercaderiaPorId(mercaderia));

        return Retorno.ok();
    }

    // ===================== 03 - PERSONA 1 =====================
    @Override
    public Retorno buscarMercaderiaPorId(String id) {
        // ERROR_1: id vacío/null
        if (esVacio(id)) {
            return Retorno.error1("El id es obligatorio.");
        }
        MercaderiaPorId clave = clavePorId(id);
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

    /** Construye una clave de búsqueda por id (solo el id es relevante para compareTo). */
    private MercaderiaPorId clavePorId(String id) {
        return new MercaderiaPorId(new Mercaderia(id, null, null, false, null));
    }

    /** Construye una clave de búsqueda por código (solo el código es relevante para compareTo). */
    private MercaderiaPorCodigo clavePorCodigo(String codigo) {
        return new MercaderiaPorCodigo(new Mercaderia(null, codigo, null, false, null));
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
        // TODO Persona 2:
        //  - ERROR_1 si el grafo está lleno (maxCentros alcanzado)
        //  - ERROR_2 si codigo/nombre/departamento/direccion vacíos o null
        //  - ERROR_3 si ya existe un centro con ese codigo
        return Retorno.noImplementada();
    }

    // ===================== 10 - PERSONA 2 =====================
    @Override
    public Retorno registrarConexion(String codigoOrigen, String codigoDestino,
                                     int distancia, int tiempo) {
        // TODO Persona 2:
        //  - ERROR_1 parámetros vacíos/null ; ERROR_2/3 centros inexistentes
        //  - ERROR_4 distancia <= 0 ; ERROR_5 tiempo <= 0
        //  - ERROR_6 si ya existe la conexión origen->destino
        return Retorno.noImplementada();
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
        // TODO Persona 2 (Dijkstra por distancia):
        //  - ERROR_1 parámetros vacíos/null ; ERROR_2/3 centros inexistentes
        //  - ERROR_4 si no hay camino
        //  - valorEntero: total de km ; valorString: camino origen..destino
        return Retorno.noImplementada();
    }

    // ===================== 13 - PERSONA 2 =====================
    @Override
    public Retorno viajeCostoMinimoTiempo(String codigoOrigen, String codigoDestino) {
        // TODO Persona 2 (Dijkstra por tiempo): mismo esquema que la 12
        return Retorno.noImplementada();
    }
}
