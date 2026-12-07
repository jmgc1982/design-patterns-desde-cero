public class RegistroAuditoria implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {

        System.out.println(
            "[AUDITORÍA] "
            + evento.idPedido()
            + ": "
            + evento.estadoAnterior()
            + " -> "
            + evento.estadoActual()
        );
    }
}