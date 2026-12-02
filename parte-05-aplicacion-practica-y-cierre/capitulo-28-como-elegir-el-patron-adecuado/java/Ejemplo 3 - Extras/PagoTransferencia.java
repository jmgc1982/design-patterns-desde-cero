import java.math.BigDecimal;

public class PagoTransferencia implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago mediante transferencia: " + cantidad + " €");
    }
}
