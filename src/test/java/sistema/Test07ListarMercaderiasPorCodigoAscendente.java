package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test07ListarMercaderiasPorCodigoAscendente {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void listarVaciaDevuelveStringVacio() {
        retorno = s.listarMercaderiasPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());
    }

    @Test
    void listarUnaSinSeparadorFinal() {
        s.registrarMercaderia("COD01", "XX-001-XXX123", "Descripción 1", false, Categoria.OTROS);
        retorno = s.listarMercaderiasPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("COD01;XX-001-XXX123;Descripción 1;false;Otros", retorno.getValorString());
    }

    @Test
    void listarVariasOrdenadasAscendentePorCodigo() {
        // Se insertan desordenadas por código a propósito.
        s.registrarMercaderia("1", "MN-005-XXX001", "raiz", false, Categoria.OTROS);
        s.registrarMercaderia("2", "FF-002-XXX002", "b", false, Categoria.OTROS);
        s.registrarMercaderia("3", "TT-009-XXX003", "e", false, Categoria.OTROS);
        s.registrarMercaderia("4", "AA-001-XXX004", "a", false, Categoria.OTROS);
        s.registrarMercaderia("5", "HH-004-XXX005", "c", false, Categoria.OTROS);

        retorno = s.listarMercaderiasPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String esperado =
                "4;AA-001-XXX004;a;false;Otros" +
                "|2;FF-002-XXX002;b;false;Otros" +
                "|5;HH-004-XXX005;c;false;Otros" +
                "|1;MN-005-XXX001;raiz;false;Otros" +
                "|3;TT-009-XXX003;e;false;Otros";
        assertEquals(esperado, retorno.getValorString());
    }
}
