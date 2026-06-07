package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test08ListarMercaderiasPorCategoria {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void categoriaSinMercaderiasDevuelveStringVacio() {
        retorno = s.listarMercaderiasPorCategoria(Categoria.ALIMENTOS);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());
    }

    @Test
    void listaSoloLasDeEsaCategoriaOrdenadasPorId() {
        // TEXTIL: 300 y 100 (se devuelven ascendente por id: 100, 300).
        // ELECTRONICA: 200 (no debe aparecer al pedir TEXTIL).
        s.registrarMercaderia("300", "XX-001-AAA001", "c", false, Categoria.TEXTIL);
        s.registrarMercaderia("100", "XX-002-AAA002", "a", true, Categoria.TEXTIL);
        s.registrarMercaderia("200", "XX-003-AAA003", "b", false, Categoria.ELECTRONICA);

        retorno = s.listarMercaderiasPorCategoria(Categoria.TEXTIL);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(
                "100;XX-002-AAA002;a;true;Textil" +
                "|300;XX-001-AAA001;c;false;Textil",
                retorno.getValorString());
    }

    @Test
    void cadaCategoriaDevuelveLoSuyo() {
        s.registrarMercaderia("300", "XX-001-AAA001", "c", false, Categoria.TEXTIL);
        s.registrarMercaderia("100", "XX-002-AAA002", "a", true, Categoria.TEXTIL);
        s.registrarMercaderia("200", "XX-003-AAA003", "b", false, Categoria.ELECTRONICA);

        assertEquals("200;XX-003-AAA003;b;false;Electrónica",
                s.listarMercaderiasPorCategoria(Categoria.ELECTRONICA).getValorString());
        assertEquals("", s.listarMercaderiasPorCategoria(Categoria.DOCUMENTACION).getValorString());
        assertEquals("", s.listarMercaderiasPorCategoria(Categoria.OTROS).getValorString());
    }
}
