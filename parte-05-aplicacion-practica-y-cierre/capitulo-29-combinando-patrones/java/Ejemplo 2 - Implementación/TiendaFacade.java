import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class TiendaFacade {

    private final List<ObservadorPedido> observadores;

    public TiendaFacade(List<ObservadorPedido> observadores) {

        this.observadores = List.copyOf(observadores);
    }


    public Pedido comprar(String idPedido, BigDecimal total, EstrategiaPago estrategia) {

        Objects.requireNonNull(estrategia);

        System.out.println("\n[TIENDA] Creando pedido " + idPedido);

        Pedido pedido = new Pedido(idPedido, total);

        for (ObservadorPedido observador : observadores) {

            pedido.agregarObservador(observador);
        }

        boolean pagado = pedido.pagar(estrategia);

        if (pagado) {

            System.out.println("[TIENDA] Compra aceptada");

        } else {

            System.out.println("[TIENDA] Pago rechazado");
        }

        return pedido;
    }
}