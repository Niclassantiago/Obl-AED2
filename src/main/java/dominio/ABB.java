package dominio;

/**
 * Árbol Binario de Búsqueda GENÉRICO.
 *
 * La letra exige que el ABB se implemente de forma genérica.
 *
 * ============================================================
 * RESPONSABLE: Persona 1 (dueña del ABB).
 * ============================================================
 *
 * IMPORTANTE: las FIRMAS de los métodos públicos las acuerda el equipo
 * en la reunión y NO se cambian después, porque las usan ambas personas.
 * Si hay que cambiar una firma, avisar al compañero.
 *
 * Sugerencia de implementación: nodo interno con referencias izquierda/derecha.
 * Para los recorridos, usar la clase Lista&lt;T&gt; genérica del equipo
 * (NO usar ArrayList ni nada de java.util: la letra lo prohíbe).
 *
 * @param <T> tipo de dato almacenado, debe ser Comparable consigo mismo.
 */
public class ABB<T extends Comparable<T>> {

    // TODO Persona 1: definir el nodo interno (dato + hijo izq + hijo der).
    private Nodo raiz;
    private int cantidad;

    private class Nodo {
        T dato;
        Nodo izquierda;
        Nodo derecha;

        Nodo(T dato) {
            this.dato = dato;
        }
    }

    public ABB() {
        this.raiz = null;
        this.cantidad = 0;
    }

    /**
     * Inserta un elemento en el árbol manteniendo la propiedad de ABB.
     * Orden esperado: O(log n) promedio.
     * TODO Persona 1.
     */
    public void insertar(T elemento) {
        // TODO Persona 1
    }

    /**
     * Busca un elemento (por compareTo). Devuelve el dato encontrado o null.
     * Orden esperado: O(log n) promedio.
     * TODO Persona 1.
     */
    public T buscar(T clave) {
        // TODO Persona 1
        return null;
    }

    /**
     * Igual que buscar, pero además cuenta cuántos nodos se visitaron
     * durante la búsqueda. Necesario para las operaciones 03 y 06,
     * que piden devolver esa cantidad en valorEntero.
     *
     * Sugerencia: usar un contador (p. ej. un int[] de tamaño 1 como
     * acumulador, o un campo auxiliar) y devolver el resultado de la cuenta.
     * TODO Persona 1.
     */
    public int contarVisitadosEnBusqueda(T clave) {
        // TODO Persona 1
        return 0;
    }

    /**
     * Indica si un elemento existe en el árbol. O(log n) promedio.
     * TODO Persona 1.
     */
    public boolean existe(T clave) {
        return buscar(clave) != null;
    }

    /**
     * Recorrido in-orden ASCENDENTE. Devuelve los elementos ordenados
     * de menor a mayor. Orden: O(n).
     * Lo usan las operaciones 04, 07 y 08.
     * TODO Persona 1: devolver una Lista&lt;T&gt; del equipo.
     */
    public Lista<T> listarAscendente() {
        // TODO Persona 1
        return new Lista<>();
    }

    /**
     * Recorrido in-orden DESCENDENTE. Devuelve los elementos ordenados
     * de mayor a menor. Orden: O(n).
     * Lo usa la operación 05.
     * TODO Persona 1.
     */
    public Lista<T> listarDescendente() {
        // TODO Persona 1
        return new Lista<>();
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean estaVacio() {
        return raiz == null;
    }
}
