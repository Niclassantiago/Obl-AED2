package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test06BuscarMercaderiaPorCodigo {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void buscarMercaderiaOk() {
        s.registrarMercaderia("COD01", "XX-001-XXX123", "Descripción 1", false, Categoria.OTROS);
        retorno = s.buscarMercaderiaPorCodigo("XX-001-XXX123");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(1, retorno.getValorInteger());
        assertEquals("COD01;XX-001-XXX123;Descripción 1;false;Otros", retorno.getValorString());
    }

    @Test
    void buscarMercaderiaError1() {
        retorno = s.buscarMercaderiaPorCodigo(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMercaderiaPorCodigo("");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMercaderiaPorCodigo("   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void buscarMercaderiaError2() {
        s.registrarMercaderia("COD01", "XX-001-XXX123", "Descripción 1", false, Categoria.OTROS);

        retorno = s.buscarMercaderiaPorCodigo("ZZ-999-ZZZ999");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    /**
     * Inserción en este orden -> forma del ABB por código:
     *
     *           MN-005
     *          /      \
     *      FF-002      TT-009
     *      /    \
     *  AA-001   HH-004
     *
     * valorEntero = cantidad de nodos visitados en la búsqueda.
     */
    @Test
    void buscarMercaderiaCuentaNodosVisitados() {
        s.registrarMercaderia("1", "MN-005-XXX001", "raiz", false, Categoria.OTROS);
        s.registrarMercaderia("2", "FF-002-XXX002", "izq", false, Categoria.OTROS);
        s.registrarMercaderia("3", "TT-009-XXX003", "der", false, Categoria.OTROS);
        s.registrarMercaderia("4", "AA-001-XXX004", "izq-izq", false, Categoria.OTROS);
        s.registrarMercaderia("5", "HH-004-XXX005", "izq-der", false, Categoria.OTROS);

        assertEquals(1, s.buscarMercaderiaPorCodigo("MN-005-XXX001").getValorInteger()); // raíz
        assertEquals(2, s.buscarMercaderiaPorCodigo("TT-009-XXX003").getValorInteger()); // MN -> TT
        assertEquals(2, s.buscarMercaderiaPorCodigo("FF-002-XXX002").getValorInteger()); // MN -> FF
        assertEquals(3, s.buscarMercaderiaPorCodigo("AA-001-XXX004").getValorInteger()); // MN -> FF -> AA
        assertEquals(3, s.buscarMercaderiaPorCodigo("HH-004-XXX005").getValorInteger()); // MN -> FF -> HH
    }
}
