import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        ProcesadorPago procesador = new ProcesadorPago(new PagoTarjeta());

        procesador.procesar(new BigDecimal("100.00"));

        procesador.setEstrategia(new PagoPayPal());

        procesador.procesar(new BigDecimal("150.00"));

        procesador.setEstrategia(new PagoBizum());

        procesador.procesar(new BigDecimal("75.00"));
    }
}
