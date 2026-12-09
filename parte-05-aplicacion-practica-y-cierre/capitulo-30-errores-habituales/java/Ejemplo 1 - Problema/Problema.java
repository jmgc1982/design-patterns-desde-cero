boolean cobrado = metodoPago.cobrar(importe);

if (cobrado) {
    pedido.marcarComoPagado();
}

avisador.enviarConfirmacion(pedido);