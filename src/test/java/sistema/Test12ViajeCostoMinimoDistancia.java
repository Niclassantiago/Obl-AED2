package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Grafo usado:
 *
 *   P --(km1, t100)--> Q --(km1, t100)--> S
 *   P --(km100, t1)--> R --(km100, t1)--> S
 *   X  (aislado)
 *
 * En DISTANCIA conviene P->Q->S (2 km). En TIEMPO conviene P->R->S (2 min):
 * sirve para verificar que la 12 minimiza km (no minutos).
 */
public class Test12ViajeCostoMinimoDistancia {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(6);
        s.registrarCentroLogistico("P", "P", "Montevideo", "dp");
        s.registrarCentroLogistico("Q", "Q", "Montevideo", "dq");
        s.registrarCentroLogistico("R", "R", "Montevideo", "dr");
        s.registrarCentroLogistico("S", "S", "Montevideo", "ds");
        s.registrarCentroLogistico("X", "X", "Montevideo", "dx"); // aislado
        s.registrarConexion("P", "Q", 1, 100);
        s.registrarConexion("Q", "S", 1, 100);
        s.registrarConexion("P", "R", 100, 1);
        s.registrarConexion("R", "S", 100, 1);
    }

    @Test
    void caminoMinimoEnDistancia() {
        retorno = s.viajeCostoMinimoDistancia("P", "S");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(2, retorno.getValorInteger()); // 1 + 1 km
        assertEquals("P;P;Montevideo;dp|Q;Q;Montevideo;dq|S;S;Montevideo;ds", retorno.getValorString());
    }

    @Test
    void origenIgualDestino() {
        retorno = s.viajeCostoMinimoDistancia("P", "P");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(0, retorno.getValorInteger());
        assertEquals("P;P;Montevideo;dp", retorno.getValorString());
    }

    @Test
    void error1ParametrosVacios() {
        retorno = s.viajeCostoMinimoDistancia(null, "S");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.viajeCostoMinimoDistancia("P", "");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.viajeCostoMinimoDistancia("P", "   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void error2OrigenInexistente() {
        retorno = s.viajeCostoMinimoDistancia("NO_EXISTE", "S");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void error3DestinoInexistente() {
        retorno = s.viajeCostoMinimoDistancia("P", "NO_EXISTE");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void error4SinCamino() {
        // X está aislado: no hay forma de llegar.
        retorno = s.viajeCostoMinimoDistancia("P", "X");
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }
}
