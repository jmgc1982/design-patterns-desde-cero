public class NotificadorEmail implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {

        System.out.println(
            "[EMAIL] Pedido "
            + evento.idPedido()
            + " actualizado a "
            + evento.estadoActual()
        );
    }
}