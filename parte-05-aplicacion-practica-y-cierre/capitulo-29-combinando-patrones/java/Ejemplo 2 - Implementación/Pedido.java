import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido {

    private final String id;

    private final BigDecimal total;

    private EstadoPedido estado;

    private final List<ObservadorPedido> observadores = new ArrayList<>();


    public Pedido(String id, BigDecimal total) {

        this.id = Objects.requireNonNull(id);

        if (id.isBlank()) {

            throw new IllegalArgumentException("El identificador es obligatorio");
        }

        this.total = Objects.requireNonNull(total).setScale(2, RoundingMode.UNNECESSARY);

        if (this.total.signum() <= 0) {

            throw new IllegalArgumentException(
                "El importe debe ser positivo"
            );
        }

        this.estado = new EstadoCreado();
    }


    public String getId() {
        return id;
    }


    public BigDecimal getTotal() {
        return total;
    }


    public SituacionPedido getSituacion() {
        return estado.situacion();
    }


    public void agregarObservador(ObservadorPedido observador) {
        observadores.add(Objects.requireNonNull(observador));
    }


    public void eliminarObservador(ObservadorPedido observador) {
        observadores.remove(observador);
    }


    public boolean pagar(EstrategiaPago estrategia) {

        Objects.requireNonNull(estrategia);

        EstadoPedido nuevoEstado = estado.pagar(total, estrategia);

        cambiarEstado(nuevoEstado);

        return getSituacion() == SituacionPedido.PAGADO;
    }


    public void enviar() {

        cambiarEstado(estado.enviar());
    }


    public void entregar() {

        cambiarEstado(estado.entregar());
    }


    public void cancelar() {

        cambiarEstado(estado.cancelar());
    }


    private void cambiarEstado(EstadoPedido nuevoEstado) {

        SituacionPedido anterior = estado.situacion();

        SituacionPedido actual = nuevoEstado.situacion();

        if (anterior == actual) {
            return;
        }

        estado = nuevoEstado;

        EventoPedido evento = new EventoPedido(id, anterior, actual);

        notificarObservadores(evento);
    }


    private void notificarObservadores(EventoPedido evento) {

        for (ObservadorPedido observador : List.copyOf(observadores)) {

            try {

                observador.actualizar(evento);

            } catch (RuntimeException error) {

                System.err.println(
                    "Error notificando el pedido "
                    + id
                    + ": "
                    + error.getMessage()
                );
            }
        }
    }
}