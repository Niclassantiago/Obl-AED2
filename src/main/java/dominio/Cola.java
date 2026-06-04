package dominio;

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
