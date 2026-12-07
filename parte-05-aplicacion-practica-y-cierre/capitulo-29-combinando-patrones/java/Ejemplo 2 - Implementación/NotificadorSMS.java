public class NotificadorSMS implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {

        System.out.println(
            "[SMS] Pedido "
            + evento.idPedido()
            + ": "
            + evento.estadoActual()
        );
    }
}