package pe.curso.pedidos;

import java.math.BigDecimal;

public final class PoliticaAprobacion {

    static final BigDecimal LIMITE_SUPERVISOR = new BigDecimal("5000.00");

    public NivelAprobacion nivelPara(BigDecimal monto) {
        if (monto == null || monto.signum() <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero");
        }
        return monto.compareTo(LIMITE_SUPERVISOR) <= 0
                ? NivelAprobacion.SUPERVISOR
                : NivelAprobacion.GERENTE;
    }
}
