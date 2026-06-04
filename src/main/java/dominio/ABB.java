package dominio;

public class ABB<T extends Comparable<T>> {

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

    public void insertar(T elemento) {
        raiz = insertar(raiz, elemento);
    }

    private Nodo insertar(Nodo actual, T elemento) {
        if (actual == null) {
            cantidad++;
            return new Nodo(elemento);
        }
        int cmp = elemento.compareTo(actual.dato);
        if (cmp < 0) {
            actual.izquierda = insertar(actual.izquierda, elemento);
        } else if (cmp > 0) {
            actual.derecha = insertar(actual.derecha, elemento);
        }
        // cmp == 0: ya existe, no se inserta duplicado.
        return actual;
    }

    public T buscar(T clave) {
        Nodo actual = raiz;
        while (actual != null) {
            int cmp = clave.compareTo(actual.dato);
            if (cmp == 0) {
                return actual.dato;
            } else if (cmp < 0) {
                actual = actual.izquierda;
            } else {
                actual = actual.derecha;
            }
        }
        return null;
    }

    public int contarVisitadosEnBusqueda(T clave) {
        int visitados = 0;
        Nodo actual = raiz;
        while (actual != null) {
            visitados++;
            int cmp = clave.compareTo(actual.dato);
            if (cmp == 0) {
                return visitados;
            } else if (cmp < 0) {
                actual = actual.izquierda;
            } else {
                actual = actual.derecha;
            }
        }
        return visitados;
    }

    public boolean existe(T clave) {
        return buscar(clave) != null;
    }


    public Lista<T> listarAscendente() {
        Lista<T> lista = new Lista<>();
        inOrdenAscendente(raiz, lista);
        return lista;
    }

    private void inOrdenAscendente(Nodo actual, Lista<T> lista) {
        if (actual == null) {
            return;
        }
        inOrdenAscendente(actual.izquierda, lista);
        lista.agregarAlFinal(actual.dato);
        inOrdenAscendente(actual.derecha, lista);
    }


    public Lista<T> listarDescendente() {
        Lista<T> lista = new Lista<>();
        inOrdenDescendente(raiz, lista);
        return lista;
    }

    private void inOrdenDescendente(Nodo actual, Lista<T> lista) {
        if (actual == null) {
            return;
        }
        inOrdenDescendente(actual.derecha, lista);
        lista.agregarAlFinal(actual.dato);
        inOrdenDescendente(actual.izquierda, lista);
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean estaVacio() {
        return raiz == null;
    }
}
