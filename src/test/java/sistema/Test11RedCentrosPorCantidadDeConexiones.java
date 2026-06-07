package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests de la operación 11 (BFS por niveles sobre el grafo).
 *
 * Grafo usado en la mayoría de los casos:
 *
 *     A -> B -> D -> E
 *     A -> C -> D
 *     Z   (aislado, sin conexiones)
 *
 * D es alcanzable desde A en 2 conexiones por dos caminos (vía B y vía C):
 * sirve para verificar que no se repite. El origen SÍ se incluye (alcanzable
 * con 0 conexiones) y la salida va ordenada por código creciente, sin "|" final.
 */
public class Test11RedCentrosPorCantidadDeConexiones {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
        s.registrarCentroLogistico("A", "Centro A", "Montevideo", "Dir A");
        s.registrarCentroLogistico("B", "Centro B", "Montevideo", "Dir B");
        s.registrarCentroLogistico("C", "Centro C", "Canelones", "Dir C");
        s.registrarCentroLogistico("D", "Centro D", "Maldonado", "Dir D");
        s.registrarCentroLogistico("E", "Centro E", "Salto", "Dir E");
        s.registrarCentroLogistico("Z", "Centro Z", "Rivera", "Dir Z");

        s.registrarConexion("A", "B", 1, 1);
        s.registrarConexion("A", "C", 1, 1);
        s.registrarConexion("B", "D", 1, 1);
        s.registrarConexion("C", "D", 1, 1);
        s.registrarConexion("D", "E", 1, 1);
    }

    @Test
    void redCentrosError1() {
        retorno = s.redCentrosPorCantidadDeConexiones("A", -1);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void redCentrosError2() {
        retorno = s.redCentrosPorCantidadDeConexiones(null, 1);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.redCentrosPorCantidadDeConexiones("", 1);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.redCentrosPorCantidadDeConexiones("   ", 1);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void redCentrosError3() {
        retorno = s.redCentrosPorCantidadDeConexiones("NO_EXISTE", 1);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void cantidadCeroSoloDevuelveElOrigen() {
        retorno = s.redCentrosPorCantidadDeConexiones("A", 0);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("A;Centro A;Montevideo;Dir A", retorno.getValorString());
    }

    @Test
    void unaConexionDevuelveOrigenYVecinosOrdenados() {
        retorno = s.redCentrosPorCantidadDeConexiones("A", 1);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(
                "A;Centro A;Montevideo;Dir A" +
                "|B;Centro B;Montevideo;Dir B" +
                "|C;Centro C;Canelones;Dir C",
                retorno.getValorString());
    }

    @Test
    void dosConexionesIncluyeDSinRepetir() {
        // D es alcanzable por A->B->D y A->C->D: debe aparecer una sola vez.
        retorno = s.redCentrosPorCantidadDeConexiones("A", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(
                "A;Centro A;Montevideo;Dir A" +
                "|B;Centro B;Montevideo;Dir B" +
                "|C;Centro C;Canelones;Dir C" +
                "|D;Centro D;Maldonado;Dir D",
                retorno.getValorString());
    }

    @Test
    void cantidadGrandeAlcanzaTodoLoConectado() {
        // Con un límite alto se alcanza todo lo conectado (A, B, C, D, E),
        // incluyendo el origen A pero nunca el centro aislado Z.
        retorno = s.redCentrosPorCantidadDeConexiones("A", 99);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(
                "A;Centro A;Montevideo;Dir A" +
                "|B;Centro B;Montevideo;Dir B" +
                "|C;Centro C;Canelones;Dir C" +
                "|D;Centro D;Maldonado;Dir D" +
                "|E;Centro E;Salto;Dir E",
                retorno.getValorString());
    }

    @Test
    void centroAisladoSoloSeAlcanzaASiMismo() {
        retorno = s.redCentrosPorCantidadDeConexiones("Z", 5);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("Z;Centro Z;Rivera;Dir Z", retorno.getValorString());
    }
}
