import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PruebasTienda {

    public static void main(String[] args) {

        comprobarPagoCorrecto();

        comprobarPagoRechazado();

        comprobarPagoDuplicado();

        comprobarTransicionInvalida();

        comprobarNotificaciones();

        comprobarAdaptacionMonetaria();

        comprobarCompraConFacade();

        System.out.println(
            "\nTodas las pruebas superadas"
        );
    }


    private static void comprobarPagoCorrecto() {

        Pedido pedido = nuevoPedido();

        EstrategiaPago estrategia = cantidad -> true;

        verificar(
            pedido.pagar(estrategia),
            "El pago debería aceptarse"
        );

        verificar(
            pedido.getSituacion()
                == SituacionPedido.PAGADO,
            "El pedido debería estar PAGADO"
        );
    }


    private static void comprobarPagoRechazado() {

        Pedido pedido = nuevoPedido();

        EstrategiaPago estrategia =
                cantidad -> false;

        verificar(
            !pedido.pagar(estrategia),
            "El pago debería rechazarse"
        );

        verificar(
            pedido.getSituacion()
                == SituacionPedido.CREADO,
            "El pedido debería seguir CREADO"
        );
    }


    private static void comprobarPagoDuplicado() {

        Pedido pedido = nuevoPedido();

        pedido.pagar(cantidad -> true);

        esperarEstadoInvalido(
            () -> pedido.pagar(cantidad -> {

                throw new AssertionError(
                    "No debería ejecutarse otro pago"
                );
            })
        );
    }


    private static void comprobarTransicionInvalida() {

        Pedido pedido = nuevoPedido();

        esperarEstadoInvalido(pedido::enviar);

        verificar(
            pedido.getSituacion()
                == SituacionPedido.CREADO,
            "El estado no debería cambiar"
        );
    }


    private static void comprobarNotificaciones() {

        Pedido pedido = nuevoPedido();

        List<EventoPedido> eventos = new ArrayList<>();

        pedido.agregarObservador(eventos::add);

        pedido.pagar(cantidad -> false);

        verificar(
            eventos.isEmpty(),
            "No debe notificarse una transición inexistente"
        );

        pedido.pagar(cantidad -> true);

        pedido.enviar();

        pedido.entregar();

        verificar(
            eventos.size() == 3,
            "Deberían recibirse tres eventos"
        );

        verificar(
            eventos.get(0).estadoAnterior()
                == SituacionPedido.CREADO,
            "El primer estado anterior debe ser CREADO"
        );

        verificar(
            eventos.get(0).estadoActual()
                == SituacionPedido.PAGADO,
            "El primer evento debe indicar PAGADO"
        );

        verificar(
            eventos.get(2).estadoActual()
                == SituacionPedido.ENTREGADO,
            "El último evento debe indicar ENTREGADO"
        );
    }


    private static void comprobarAdaptacionMonetaria() {

        class BancoPrueba extends PasarelaBancaria {

            long importeRecibido;

            @Override
            public boolean ejecutarTransaccion(long centimos) {

                importeRecibido = centimos;
                return true;
            }
        }

        BancoPrueba banco = new BancoPrueba();

        EstrategiaPago adapter = new PagoBancoAdapter(banco);

        adapter.pagar(new BigDecimal("149.99"));

        verificar(
            banco.importeRecibido == 14999,
            "La conversión a céntimos es incorrecta"
        );
    }


    private static void comprobarCompraConFacade() {

        List<EventoPedido> eventos = new ArrayList<>();

        TiendaFacade tienda =
                new TiendaFacade(
                    List.of(eventos::add)
                );

        Pedido pedido =
                tienda.comprar(
                    "PED-TEST",
                    new BigDecimal("100.00"),
                    cantidad -> true
                );

        verificar(
            pedido.getSituacion()
                == SituacionPedido.PAGADO,
            "La compra debería finalizar en PAGADO"
        );

        verificar(
            eventos.size() == 1,
            "La fachada debería configurar el observador"
        );
    }


    private static Pedido nuevoPedido() {

        return new Pedido(
            "TEST-001",
            new BigDecimal("100.00")
        );
    }


    private static void esperarEstadoInvalido(Runnable operacion) {

        try {
            operacion.run();

        } catch (IllegalStateException esperada) {
            return;
        }

        throw new AssertionError(
            "Se esperaba IllegalStateException"
        );
    }


    private static void verificar(
            boolean condicion,
            String mensaje) {

        if (!condicion) {

            throw new AssertionError(
                mensaje
            );
        }
    }
}