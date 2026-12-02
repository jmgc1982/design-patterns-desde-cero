import java.math.BigDecimal;

public class PagoTarjeta implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago con tarjeta: " + cantidad + " €");
    }
}
