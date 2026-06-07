package dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests del Grafo dirigido: registro de centros, conexiones dirigidas y
 * camino mínimo (Dijkstra) por distancia y por tiempo.
 */
public class GrafoTest {

    private Grafo grafo;

    @BeforeEach
    public void setUp() {
        grafo = new Grafo(5);
        grafo.agregarCentro(new CentroLogistico("A", "Centro A", "Mvd", "Dir A"));
        grafo.agregarCentro(new CentroLogistico("B", "Centro B", "Mvd", "Dir B"));
        grafo.agregarCentro(new CentroLogistico("C", "Centro C", "Mvd", "Dir C"));
        grafo.agregarCentro(new CentroLogistico("D", "Centro D", "Mvd", "Dir D"));
    }

    @Test
    void registrarYConsultarCentros() {
        assertTrue(grafo.existeCentro("A"));
        assertFalse(grafo.existeCentro("Z"));
        assertEquals("A", grafo.obtenerCentro("A").getCodigo());
        assertNull(grafo.obtenerCentro("Z"));
    }

    @Test
    void seLlenaAlAlcanzarMaxCentros() {
        assertFalse(grafo.estaLleno());
        grafo.agregarCentro(new CentroLogistico("E", "Centro E", "Mvd", "Dir E")); // quinto = máximo
        assertTrue(grafo.estaLleno());
    }

    @Test
    void conexionesSonDirigidas() {
        grafo.agregarConexion("A", "B", 5, 5);
        assertTrue(grafo.existeConexion("A", "B"));
        assertFalse(grafo.existeConexion("B", "A")); // dirigido: no es bidireccional
    }

    @Test
    void caminoMinimoEligeRutaIndirectaMasBarata() {
        // A->B directo = 4 km ; A->C->B = 1 + 1 = 2 km (mejor).
        grafo.agregarConexion("A", "B", 4, 1);
        grafo.agregarConexion("A", "C", 1, 1);
        grafo.agregarConexion("C", "B", 1, 1);

        Lista<CentroLogistico> camino = grafo.caminoMinimo("A", "B", false); // por distancia
        assertEquals(2, grafo.getUltimoCostoMinimo());
        assertEquals(3, camino.getCantidad());
        assertEquals("A", camino.obtener(0).getCodigo());
        assertEquals("C", camino.obtener(1).getCodigo());
        assertEquals("B", camino.obtener(2).getCodigo());
    }

    @Test
    void caminoMinimoPorTiempoPuedeDiferirDeDistancia() {
        // Distancia: A->C->B = 2 ; Tiempo: A->B directo = 1 (más rápido).
        grafo.agregarConexion("A", "B", 4, 1);
        grafo.agregarConexion("A", "C", 1, 5);
        grafo.agregarConexion("C", "B", 1, 5);

        Lista<CentroLogistico> porTiempo = grafo.caminoMinimo("A", "B", true);
        assertEquals(1, grafo.getUltimoCostoMinimo());
        assertEquals(2, porTiempo.getCantidad()); // A, B directo
        assertEquals("A", porTiempo.obtener(0).getCodigo());
        assertEquals("B", porTiempo.obtener(1).getCodigo());
    }

    @Test
    void caminoMinimoSinCaminoDevuelveListaVacia() {
        // D no tiene conexiones entrantes: inalcanzable desde A.
        grafo.agregarConexion("A", "B", 1, 1);
        Lista<CentroLogistico> camino = grafo.caminoMinimo("A", "D", false);
        assertTrue(camino.estaVacia());
    }

    @Test
    void centrosHastaNConexionesOrdenadosSinRepetidosIncluyeOrigen() {
        // A->B, A->C, B->D, C->D. Hasta 2 conexiones desde A: el origen A más
        // B, C, D (sin repetir D). Ordenados por código, sin repetidos.
        grafo.agregarConexion("A", "B", 1, 1);
        grafo.agregarConexion("A", "C", 1, 1);
        grafo.agregarConexion("B", "D", 1, 1);
        grafo.agregarConexion("C", "D", 1, 1);

        Lista<CentroLogistico> alcanzables = grafo.centrosHastaNConexiones("A", 2);
        assertEquals(4, alcanzables.getCantidad());
        assertEquals("A", alcanzables.obtener(0).getCodigo());
        assertEquals("B", alcanzables.obtener(1).getCodigo());
        assertEquals("C", alcanzables.obtener(2).getCodigo());
        assertEquals("D", alcanzables.obtener(3).getCodigo());
    }

    @Test
    void centrosHastaNConexionesCeroDevuelveSoloOrigen() {
        grafo.agregarConexion("A", "B", 1, 1);
        Lista<CentroLogistico> alcanzables = grafo.centrosHastaNConexiones("A", 0);
        assertEquals(1, alcanzables.getCantidad());
        assertEquals("A", alcanzables.obtener(0).getCodigo());
    }
}