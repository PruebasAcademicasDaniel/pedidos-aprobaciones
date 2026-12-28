package pe.curso.pedidos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PoliticaAprobacionTest {

    private final PoliticaAprobacion politica = new PoliticaAprobacion();

    @ParameterizedTest
    @CsvSource({"0.01, SUPERVISOR", "5000.00, SUPERVISOR", "5000.01, GERENTE"})
    void asignaElNivelSegunElMonto(BigDecimal monto, NivelAprobacion esperado) {
        assertEquals(esperado, politica.nivelPara(monto));
    }

    @Test
    void rechazaMontosNoPositivos() {
        assertThrows(IllegalArgumentException.class,
                () -> politica.nivelPara(BigDecimal.ZERO));
    }
}
