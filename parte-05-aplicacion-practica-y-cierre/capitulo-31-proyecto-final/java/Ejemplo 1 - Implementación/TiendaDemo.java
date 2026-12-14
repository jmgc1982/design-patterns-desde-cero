import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class TiendaDemo {

    enum Resultado { CONFIRMADO, RECHAZADO, YA_PAGADO }

    // Strategy: contrato que utiliza el pedido para cobrar en euros.
    interface MetodoPago {
        boolean cobrar(BigDecimal euros);
    }

    // API de la pasarela externa: espera un número entero de céntimos.
    interface Banco {
        boolean cargarCentimos(long centimos);
    }

    // Adapter: permite usar la pasarela como método de pago.
    record Tarjeta(Banco banco) implements MetodoPago {
        @Override
        public boolean cobrar(BigDecimal euros) {
            long centimos = euros.movePointRight(2).longValueExact();
            return banco.cargarCentimos(centimos);
        }
    }

    // State: cada estado admite las operaciones que le corresponden.
    enum Estado {
        PENDIENTE {
            @Override
            Resultado pagar(Pedido pedido, MetodoPago metodo) {
                if (!metodo.cobrar(pedido.total)) {
                    return Resultado.RECHAZADO;
                }
                pedido.estado = PAGADO;
                return Resultado.CONFIRMADO;
            }
        },
        PAGADO {
            @Override
            void enviar(Pedido pedido) {
                pedido.estado = ENVIADO;
            }
        },
        ENVIADO;

        // Tanto PAGADO como ENVIADO corresponden a un pedido ya cobrado.
        Resultado pagar(Pedido pedido, MetodoPago metodo) {
            return Resultado.YA_PAGADO;
        }

        void enviar(Pedido pedido) {
            throw new IllegalStateException("Envío no permitido en estado " + this);
        }
    }

    static final class Pedido {
        private final String id;
        private final BigDecimal total;
        private Estado estado = Estado.PENDIENTE;

        Pedido(String id, BigDecimal total) {
            if (total.signum() <= 0) {
                throw new IllegalArgumentException("El total debe ser positivo");
            }
            this.id = id;
            this.total = total.setScale(2, RoundingMode.UNNECESSARY);
        }

        Resultado pagar(MetodoPago metodo) {
            return estado.pagar(this, metodo);
        }

        void enviar() {
            estado.enviar(this);
        }
    }

    // Observer: true indica que este suscriptor ha entregado su aviso.
    interface Suscriptor {
        boolean alPagarse(String idPedido);
    }

    record Aviso(String idPedido, Suscriptor destino) {}

    static final class TiendaFacade {
        private final List<Suscriptor> suscriptores = new ArrayList<>();
        private final List<Aviso> pendientes = new ArrayList<>();

        void suscribir(Suscriptor suscriptor) {
            suscriptores.add(suscriptor);
        }

        Resultado confirmarCompra(Pedido pedido, MetodoPago metodo) {
            Resultado resultado = pedido.pagar(metodo);

            if (resultado == Resultado.CONFIRMADO) {
                for (Suscriptor destino : suscriptores) {
                    pendientes.add(new Aviso(pedido.id, destino));
                }
            }

            return resultado;
        }

        void despacharAvisos() {
            var iterador = pendientes.iterator();

            while (iterador.hasNext()) {
                Aviso aviso = iterador.next();
                if (aviso.destino().alPagarse(aviso.idPedido())) {
                    iterador.remove();
                }
            }
        }
    }

    public static void main(String[] args) {
        var tienda = new TiendaFacade();
        var pedido = new Pedido("PED-31", new BigDecimal("49.90"));

        tienda.suscribir(id -> {
            System.out.println("Correo de confirmación: " + id);
            return true;
        });

        MetodoPago tarjeta = new Tarjeta(centimos -> {
            System.out.println("Banco: cargo de " + centimos + " céntimos");
            return true;
        });

        MetodoPago pagoRechazado = euros -> false;

        System.out.println(tienda.confirmarCompra(pedido, pagoRechazado));
        tienda.despacharAvisos();

        System.out.println(tienda.confirmarCompra(pedido, tarjeta));
        tienda.despacharAvisos();

        System.out.println(tienda.confirmarCompra(pedido, tarjeta));
        tienda.despacharAvisos();

        pedido.enviar();
        System.out.println("Estado final: " + pedido.estado);
    }
}
