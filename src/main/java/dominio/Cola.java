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
     *
     * Mantenemos una referencia directa al último nodo ('fin'), por eso
     * insertar al final no requiere recorrer la cola: es O(1).
     */
    public void encolar(T elemento) {
        Nodo nuevo = new Nodo(elemento);
        if (inicio == null) {
            // Cola vacía: el nuevo nodo es a la vez inicio y fin.
            inicio = nuevo;
            fin = nuevo;
        } else {
            // Engancho el nuevo al final y muevo el puntero 'fin'.
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        cantidad++;
    }

    /**
     * Desencola y devuelve el elemento del frente. O(1).
     *
     * Devuelve null si la cola está vacía.
     */
    public T desencolar() {
        if (inicio == null) {
            return null;
        }
        T dato = inicio.dato;
        inicio = inicio.siguiente;
        if (inicio == null) {
            // Si quedó vacía, también limpio 'fin' para no dejar una
            // referencia colgada a un nodo que ya no pertenece a la cola.
            fin = null;
        }
        cantidad--;
        return dato;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}
