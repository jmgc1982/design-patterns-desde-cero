import java.math.BigDecimal;

public class PagoPayPal implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago con PayPal: " + cantidad + " €");
    }
}
