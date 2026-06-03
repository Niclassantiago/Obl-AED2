
package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test03BuscarMercaderiaPorId {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void buscarMedicamentoOk() {
        s.registrarMercaderia("COD01", "XX-001-XXX123", "Descripción 1", false, Categoria.OTROS);
        retorno = s.buscarMercaderiaPorId("COD01");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(1, retorno.getValorInteger());
        assertEquals("COD01;XX-001-XXX123;Descripción 1;false;Otros", retorno.getValorString());
    }

    @Test
    void buscarMercaderiaError1() {
        retorno = s.buscarMercaderiaPorId(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMercaderiaPorId("");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMercaderiaPorId("   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void buscarMercaderiaError2() {
        s.registrarMercaderia("COD01", "XX-001-XXX123", "Descripción 1", false, Categoria.OTROS);

        retorno = s.buscarMercaderiaPorId("NO_EXISTE");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    /**
     * Inserción en este orden -> forma de ABB por id (string):
     *
     *            M
     *          /   \
     *         F     T
     *        / \
     *       A   H
     *
     * valorEntero = cantidad de nodos visitados en la búsqueda.
     */
    @Test
    void buscarMercaderiaCuentaNodosVisitados() {
        s.registrarMercaderia("M", "XX-001-XXX001", "raiz", false, Categoria.OTROS);
        s.registrarMercaderia("F", "XX-002-XXX002", "izq", false, Categoria.OTROS);
        s.registrarMercaderia("T", "XX-003-XXX003", "der", false, Categoria.OTROS);
        s.registrarMercaderia("A", "XX-004-XXX004", "izq-izq", false, Categoria.OTROS);
        s.registrarMercaderia("H", "XX-005-XXX005", "izq-der", false, Categoria.OTROS);

        assertEquals(1, s.buscarMercaderiaPorId("M").getValorInteger()); // raíz
        assertEquals(2, s.buscarMercaderiaPorId("T").getValorInteger()); // M -> T
        assertEquals(2, s.buscarMercaderiaPorId("F").getValorInteger()); // M -> F
        assertEquals(3, s.buscarMercaderiaPorId("A").getValorInteger()); // M -> F -> A
        assertEquals(3, s.buscarMercaderiaPorId("H").getValorInteger()); // M -> F -> H
    }

}
