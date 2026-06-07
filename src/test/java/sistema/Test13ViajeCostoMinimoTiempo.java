package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Mismo grafo que Test12:
 *
 *   P --(km1, t100)--> Q --(km1, t100)--> S
 *   P --(km100, t1)--> R --(km100, t1)--> S
 *   X  (aislado)
 *
 * En TIEMPO conviene P->R->S (2 min), distinto al camino más corto en distancia:
 * verifica que la 13 minimiza minutos (no km).
 */
public class Test13ViajeCostoMinimoTiempo {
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
    void caminoMinimoEnTiempo() {
        retorno = s.viajeCostoMinimoTiempo("P", "S");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(2, retorno.getValorInteger()); // 1 + 1 min
        assertEquals("P;P;Montevideo;dp|R;R;Montevideo;dr|S;S;Montevideo;ds", retorno.getValorString());
    }

    @Test
    void origenIgualDestino() {
        retorno = s.viajeCostoMinimoTiempo("P", "P");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(0, retorno.getValorInteger());
        assertEquals("P;P;Montevideo;dp", retorno.getValorString());
    }

    @Test
    void error1ParametrosVacios() {
        retorno = s.viajeCostoMinimoTiempo(null, "S");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.viajeCostoMinimoTiempo("P", "");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.viajeCostoMinimoTiempo("P", "   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void error2OrigenInexistente() {
        retorno = s.viajeCostoMinimoTiempo("NO_EXISTE", "S");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void error3DestinoInexistente() {
        retorno = s.viajeCostoMinimoTiempo("P", "NO_EXISTE");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void error4SinCamino() {
        retorno = s.viajeCostoMinimoTiempo("P", "X");
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }
}
