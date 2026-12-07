import java.math.BigDecimal;

interface EstadoPedido {

    SituacionPedido situacion();

    default EstadoPedido pagar(BigDecimal cantidad, EstrategiaPago estrategia) {
        throw new IllegalStateException("No se puede pagar desde " + situacion());
    }

    default EstadoPedido enviar() {
        throw new IllegalStateException("No se puede enviar desde " + situacion());
    }

    default EstadoPedido entregar() {
        throw new IllegalStateException("No se puede entregar desde " + situacion());
    }

    default EstadoPedido cancelar() {
        throw new IllegalStateException("No se puede cancelar desde " + situacion());
    }
}

final class EstadoCreado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.CREADO;
    }

    @Override
    public EstadoPedido pagar(BigDecimal cantidad, EstrategiaPago estrategia) {

        boolean aceptado = estrategia.pagar(cantidad);

        if (aceptado) {
            return new EstadoPagado();
        }

        return this;
    }

    @Override
    public EstadoPedido cancelar() {
        return new EstadoCancelado();
    }
}


final class EstadoPagado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.PAGADO;
    }

    @Override
    public EstadoPedido enviar() {
        return new EstadoEnviado();
    }
}


final class EstadoEnviado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.ENVIADO;
    }

    @Override
    public EstadoPedido entregar() {
        return new EstadoEntregado();
    }
}


final class EstadoEntregado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.ENTREGADO;
    }
}


final class EstadoCancelado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.CANCELADO;
    }
}