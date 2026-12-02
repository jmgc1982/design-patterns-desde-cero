import java.math.BigDecimal;
import java.util.Objects;

public class ProcesadorPago {

    private EstrategiaPago estrategia;

    public ProcesadorPago(EstrategiaPago estrategia) {
        setEstrategia(estrategia);
    }

    public void setEstrategia(EstrategiaPago estrategia) {
        this.estrategia = Objects.requireNonNull(estrategia);
    }

    public void procesar(BigDecimal cantidad) {

        Objects.requireNonNull(cantidad);

        if (cantidad.signum() <= 0) {
            throw new IllegalArgumentException("El importe debe ser positivo");
        }

        estrategia.pagar(cantidad);
    }
}
