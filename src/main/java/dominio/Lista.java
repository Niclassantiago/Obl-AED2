package dominio;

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

    public void agregarAlFinal(T elemento) {
        Nodo nuevo = new Nodo(elemento);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        cantidad++;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= cantidad) {
            return null;
        }
        Nodo actual = inicio;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public String comoString(String separador) {
        StringBuilder sb = new StringBuilder();
        Nodo actual = inicio;
        boolean primero = true;
        while (actual != null) {
            if (!primero) {
                sb.append(separador);
            }
            sb.append(actual.dato.toString());
            primero = false;
            actual = actual.siguiente;
        }
        return sb.toString();
    }
}
