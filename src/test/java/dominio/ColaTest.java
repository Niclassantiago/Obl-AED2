package dominio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests de la Cola genérica (FIFO). La usa la operación 11 para el BFS.
 */
public class ColaTest {

    @Test
    void colaNuevaEstaVacia() {
        Cola<Integer> cola = new Cola<>();
        assertTrue(cola.estaVacia());
        assertEquals(0, cola.getCantidad());
    }

    @Test
    void respetaOrdenFIFO() {
        Cola<String> cola = new Cola<>();
        cola.encolar("A");
        cola.encolar("B");
        cola.encolar("C");

        assertEquals(3, cola.getCantidad());
        assertFalse(cola.estaVacia());
        assertEquals("A", cola.desencolar());
        assertEquals("B", cola.desencolar());
        assertEquals("C", cola.desencolar());
        assertTrue(cola.estaVacia());
    }

    @Test
    void desencolarVaciaDevuelveNull() {
        Cola<Integer> cola = new Cola<>();
        assertNull(cola.desencolar());
    }

    @Test
    void vaciarYVolverAUsar() {
        // Tras vaciarse, la cola debe poder usarse de nuevo sin arrastrar estado.
        Cola<Integer> cola = new Cola<>();
        cola.encolar(1);
        cola.desencolar();
        assertTrue(cola.estaVacia());

        cola.encolar(2);
        cola.encolar(3);
        assertEquals(2, cola.getCantidad());
        assertEquals(Integer.valueOf(2), cola.desencolar());
        assertEquals(Integer.valueOf(3), cola.desencolar());
        assertTrue(cola.estaVacia());
    }
}
