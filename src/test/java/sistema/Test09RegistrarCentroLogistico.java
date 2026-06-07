package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test09RegistrarCentroLogistico {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(4); // máximo 4 centros (para poder probar "lleno")
    }

    @Test
    void registrarCentroOk() {
        retorno = s.registrarCentroLogistico("C1", "Centro 1", "Montevideo", "Dir 1");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarCentroError1SistemaLleno() {
        s.registrarCentroLogistico("C1", "Centro 1", "Montevideo", "Dir 1");
        s.registrarCentroLogistico("C2", "Centro 2", "Montevideo", "Dir 2");
        s.registrarCentroLogistico("C3", "Centro 3", "Montevideo", "Dir 3");
        s.registrarCentroLogistico("C4", "Centro 4", "Montevideo", "Dir 4"); // se alcanza maxCentros

        retorno = s.registrarCentroLogistico("C5", "Centro 5", "Montevideo", "Dir 5");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void registrarCentroError2ParametrosVacios() {
        retorno = s.registrarCentroLogistico(null, "Centro", "Montevideo", "Dir");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("C1", null, "Montevideo", "Dir");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("C1", "Centro", null, "Dir");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("C1", "Centro", "Montevideo", null);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("", "Centro", "Montevideo", "Dir");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("C1", "   ", "Montevideo", "Dir");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("C1", "Centro", "  ", "Dir");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("C1", "Centro", "Montevideo", "   ");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void registrarCentroError3CodigoDuplicado() {
        s.registrarCentroLogistico("C1", "Centro 1", "Montevideo", "Dir 1");
        retorno = s.registrarCentroLogistico("C1", "Otro", "Salto", "Otra dir");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }
}
