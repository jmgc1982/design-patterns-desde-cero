import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DemoErroresHabituales {

    enum Estado { PENDIENTE, PAGADO }

    enum ResultadoPago { CONFIRMADO, RECHAZADO, YA_PAGADO }

    @FunctionalInterface
    interface MetodoPago {
        boolean cobrar(BigDecimal importe);
    }

    @FunctionalInterface
    interface SuscriptorPago {
        void alPagarse(String idPedido);
    }

    static final class Pedido {
        private final String id;
        private final BigDecimal importe;
        private final List<SuscriptorPago> suscriptores = new ArrayList<>();
        private Estado estado = Estado.PENDIENTE;

        Pedido(String id, BigDecimal importe) {
            this.id = id;
            this.importe = importe;
        }

        void suscribir(SuscriptorPago suscriptor) {
            suscriptores.add(suscriptor);
        }

        ResultadoPago pagar(MetodoPago metodo) {
            if (estado == Estado.PAGADO) {
                return ResultadoPago.YA_PAGADO;
            }

            if (!metodo.cobrar(importe)) {
                return ResultadoPago.RECHAZADO;
            }

            estado = Estado.PAGADO;
            for (SuscriptorPago suscriptor : suscriptores) {
                suscriptor.alPagarse(id);
            }
            return ResultadoPago.CONFIRMADO;
        }
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido("PED-30", new BigDecimal("49.90"));
        pedido.suscribir(id -> System.out.println("Correo: pedido " + id + " pagado"));

        MetodoPago pagoRechazado = importe -> false;
        MetodoPago pagoAceptado = importe -> {
            System.out.println("Cobro aceptado: " + importe + " EUR");
            return true;
        };

        System.out.println(pedido.pagar(pagoRechazado));
        System.out.println(pedido.pagar(pagoAceptado));
        System.out.println(pedido.pagar(pagoAceptado));
    }
}