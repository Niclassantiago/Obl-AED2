package dominio;

/**
 * Lista enlazada GENÉRICA.
 *
 * La letra exige que la Lista (si se usa) sea genérica.
 * NO se puede usar ArrayList ni java.util.
 *
 * Se usa sobre todo para devolver los recorridos del ABB y para
 * armar los listados que luego se concatenan en valorString.
 *
 * ============================================================
 * RESPONSABLE: Persona 1 (la usa junto con el ABB).
 *              Persona 2 también la usará en sus listados.
 * ============================================================
 *
 * @param <T> tipo de dato almacenado.
 */
public class Lista<T> {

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

    public Lista() {
        this.inicio = null;
        this.fin = null;
        this.cantidad = 0;
    }

    /**
     * Agrega un elemento al final de la lista. O(1) si se mantiene 'fin'.
     * TODO Persona 1.
     */
    public void agregarAlFinal(T elemento) {
        // TODO Persona 1
    }

    /**
     * Devuelve el elemento en la posición indicada (0-based).
     * TODO Persona 1.
     */
    public T obtener(int indice) {
        // TODO Persona 1
        return null;
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    /**
     * Devuelve los elementos separados por el separador indicado, sin
     * separador final. Útil para armar el valorString (separador "|").
     * Recordar: los listados NO terminan en "|".
     * TODO Persona 1.
     */
    public String comoString(String separador) {
        // TODO Persona 1
        return "";
    }
}
