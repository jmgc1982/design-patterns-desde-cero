import java.math.BigDecimal;

public class PagoBizum implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago con Bizum: " + cantidad + " €");
    }
}
