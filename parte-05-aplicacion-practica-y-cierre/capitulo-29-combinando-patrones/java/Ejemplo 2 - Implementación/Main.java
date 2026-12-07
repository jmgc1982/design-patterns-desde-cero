import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Configuramos los observadores.

        ObservadorPedido email = new NotificadorEmail();

        ObservadorPedido auditoria = new RegistroAuditoria();


        // Creamos la fachada.

        TiendaFacade tienda = new TiendaFacade(List.of(email, auditoria));

        // Configuramos las estrategias.

        EstrategiaPago pagoPayPal = new PagoPayPal();

        EstrategiaPago pagoBanco = new PagoBancoAdapter(new PasarelaBancaria());


        // Primera compra: pago bancario.

        Pedido pedido1 = tienda.comprar("PED-001", new BigDecimal("149.99"), pagoBanco);

        pedido1.enviar();

        pedido1.entregar();

        System.out.println("Estado final: " + pedido1.getSituacion());


        // Segunda compra: pago rechazado.

        Pedido pedido2 =
                tienda.comprar(
                    "PED-002",
                    new BigDecimal("1500.00"),
                    pagoBanco
                );

        System.out.println("Estado tras el rechazo: " + pedido2.getSituacion());


        // Reintentamos utilizando PayPal.

        pedido2.pagar(pagoPayPal);

        System.out.println("Estado tras el reintento: " + pedido2.getSituacion());


        // Comprobamos una operación inválida.

        try {

            pedido2.entregar();

        } catch (IllegalStateException error) {

            System.out.println("Operación rechazada: " + error.getMessage());
        }
    }
}