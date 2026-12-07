import java.math.BigDecimal;

public class PagoBizum implements EstrategiaPago {

    @Override
    public boolean pagar(BigDecimal cantidad) {

        System.out.println(
            "[Bizum] Procesando "
            + cantidad
            + " EUR"
        );

        return true;
    }
}