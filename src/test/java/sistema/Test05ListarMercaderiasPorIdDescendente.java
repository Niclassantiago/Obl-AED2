package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test05ListarMercaderiasPorIdDescendente {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void listarVaciaDevuelveStringVacio() {
        retorno = s.listarMercaderiasPorIdDescendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());
    }

    @Test
    void listarUnaSinSeparadorFinal() {
        s.registrarMercaderia("COD01", "XX-001-XXX123", "Descripción 1", false, Categoria.OTROS);
        retorno = s.listarMercaderiasPorIdDescendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("COD01;XX-001-XXX123;Descripción 1;false;Otros", retorno.getValorString());
    }

    @Test
    void listarVariasOrdenadasDescendentePorId() {
        // Se insertan desordenadas a propósito.
        s.registrarMercaderia("M", "XX-001-XXX001", "media", false, Categoria.OTROS);
        s.registrarMercaderia("A", "XX-002-XXX002", "primera", true, Categoria.TEXTIL);
        s.registrarMercaderia("Z", "XX-003-XXX003", "ultima", false, Categoria.ELECTRONICA);
        s.registrarMercaderia("F", "XX-004-XXX004", "segunda", true, Categoria.ALIMENTOS);

        retorno = s.listarMercaderiasPorIdDescendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String esperado =
                "Z;XX-003-XXX003;ultima;false;Electrónica" +
                "|M;XX-001-XXX001;media;false;Otros" +
                "|F;XX-004-XXX004;segunda;true;Alimentos" +
                "|A;XX-002-XXX002;primera;true;Textil";
        assertEquals(esperado, retorno.getValorString());
    }
}
