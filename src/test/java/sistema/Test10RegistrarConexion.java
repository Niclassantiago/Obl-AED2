package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test10RegistrarConexion {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
        s.registrarCentroLogistico("C1", "Centro 1", "Montevideo", "Dir 1");
        s.registrarCentroLogistico("C2", "Centro 2", "Canelones", "Dir 2");
    }

    @Test
    void registrarConexionOk() {
        retorno = s.registrarConexion("C1", "C2", 10, 5);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarConexionError1ParametrosVacios() {
        retorno = s.registrarConexion(null, "C2", 10, 5);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("C1", null, 10, 5);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("", "C2", 10, 5);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("C1", "   ", 10, 5);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void registrarConexionError2OrigenInexistente() {
        retorno = s.registrarConexion("NO_EXISTE", "C2", 10, 5);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void registrarConexionError3DestinoInexistente() {
        retorno = s.registrarConexion("C1", "NO_EXISTE", 10, 5);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void registrarConexionError4DistanciaInvalida() {
        retorno = s.registrarConexion("C1", "C2", 0, 5);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("C1", "C2", -3, 5);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }

    @Test
    void registrarConexionError5TiempoInvalido() {
        retorno = s.registrarConexion("C1", "C2", 10, 0);
        assertEquals(Retorno.Resultado.ERROR_5, retorno.getResultado());

        retorno = s.registrarConexion("C1", "C2", 10, -3);
        assertEquals(Retorno.Resultado.ERROR_5, retorno.getResultado());
    }

    @Test
    void registrarConexionError6Duplicada() {
        s.registrarConexion("C1", "C2", 10, 5);
        retorno = s.registrarConexion("C1", "C2", 99, 99);
        assertEquals(Retorno.Resultado.ERROR_6, retorno.getResultado());
    }

    @Test
    void conexionesSonDirigidas() {
        // C1->C2 no implica C2->C1: registrar la inversa debe ser OK.
        s.registrarConexion("C1", "C2", 10, 5);
        retorno = s.registrarConexion("C2", "C1", 7, 7);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }
}
