package dominio;

/**
 * Cola (FIFO) GENÉRICA.
 *
 * La letra exige que la Cola (si se usa) sea genérica.
 * NO se puede usar nada de java.util.
 *
 * Se usa en la operación 11 (redCentrosPorCantidadDeConexiones),
 * que recorre el grafo por niveles (BFS).
 *
 * ============================================================
 * RESPONSABLE: Persona 2 (dueña del Grafo + Cola).
 *              La consume Persona 1 en la operación 11.
 * ============================================================
 *
 * @param <T> tipo de dato almacenado.
 */
public class Cola<T> {

    private Nodo inicio;
    private Nodo fin;
    private int cantidad;

    private class Nodo {
        T dato;
        Nodo siguiente;

        Nodo(T dato) {
            this.dato = dato;
        }
    }

    public Cola() {
        this.inicio = null;
        this.fin = null;
        this.cantidad = 0;
    }

    /**
     * Encola un elemento al final. O(1).
     * TODO Persona 2.
     */
    public void encolar(T elemento) {
        // TODO Persona 2
    }

    /**
     * Desencola y devuelve el elemento del frente. O(1).
     * TODO Persona 2.
     */
    public T desencolar() {
        // TODO Persona 2
        return null;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}
