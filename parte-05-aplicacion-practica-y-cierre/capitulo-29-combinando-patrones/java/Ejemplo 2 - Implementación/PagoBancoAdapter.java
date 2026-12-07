import java.math.BigDecimal;
import java.util.Objects;

public class PagoBancoAdapter implements EstrategiaPago {

    private final PasarelaBancaria banco;

    public PagoBancoAdapter(PasarelaBancaria banco) {

        this.banco = Objects.requireNonNull(banco);
    }

    @Override
    public boolean pagar(BigDecimal cantidad) {

        long centimos = cantidad.movePointRight(2).longValueExact();
        return banco.ejecutarTransaccion(centimos);
    }
}