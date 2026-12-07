public record EventoPedido(

    String idPedido,

    SituacionPedido estadoAnterior,

    SituacionPedido estadoActual

) {
}