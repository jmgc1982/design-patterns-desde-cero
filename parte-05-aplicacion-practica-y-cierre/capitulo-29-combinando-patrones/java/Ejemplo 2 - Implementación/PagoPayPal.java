import java.math.BigDecimal;

public class PagoPayPal implements EstrategiaPago {

    @Override
    public boolean pagar(BigDecimal cantidad) {
        System.out.println("[PayPal] Procesando pago de " + cantidad + " EUR");
        return true;
    }
}