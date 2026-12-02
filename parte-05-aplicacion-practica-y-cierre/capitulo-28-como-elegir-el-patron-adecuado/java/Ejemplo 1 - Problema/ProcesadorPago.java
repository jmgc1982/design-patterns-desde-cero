import java.math.BigDecimal;

public class ProcesadorPago {

    public void pagar(String metodo, BigDecimal cantidad) {

        switch (metodo) {

            case "TARJETA":
                System.out.println("Pago con tarjeta: " + cantidad + " €");
                break;

            case "PAYPAL":
                System.out.println("Pago con PayPal: " + cantidad + " €");
                break;

            case "BIZUM":
                System.out.println("Pago con Bizum: " + cantidad + " €");
                break;

            default:
                throw new IllegalArgumentException("Método de pago no soportado");
        }
    }
}
