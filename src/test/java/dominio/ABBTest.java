package dominio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test de EJEMPLO para el ABB genérico.
 *
 * Sirve como punto de partida para Persona 1. Estos tests fallarán
 * hasta que el ABB esté implementado: son una guía de lo que debe cumplir.
 *
 * El equipo debe entregar un conjunto de pruebas unitarias propio
 * (lo pide la letra), así que conviene ampliar esta clase.
 */
public class ABBTest {

    @Test
    void arbolNuevoEstaVacio() {
        ABB<Integer> abb = new ABB<>();
        assertTrue(abb.estaVacio());
        assertEquals(0, abb.getCantidad());
    }

    @Test
    void insertarYBuscar() {
        ABB<Integer> abb = new ABB<>();
        abb.insertar(50);
        abb.insertar(30);
        abb.insertar(70);

        assertTrue(abb.existe(30));
        assertFalse(abb.existe(99));
        assertEquals(3, abb.getCantidad());
    }

    @Test
    void recorridoAscendenteDevuelveOrdenado() {
        ABB<Integer> abb = new ABB<>();
        abb.insertar(50);
        abb.insertar(30);
        abb.insertar(70);
        abb.insertar(20);

        Lista<Integer> asc = abb.listarAscendente();
        assertEquals(4, asc.getCantidad());
        assertEquals(Integer.valueOf(20), asc.obtener(0));
        assertEquals(Integer.valueOf(30), asc.obtener(1));
        assertEquals(Integer.valueOf(50), asc.obtener(2));
        assertEquals(Integer.valueOf(70), asc.obtener(3));
    }
}
