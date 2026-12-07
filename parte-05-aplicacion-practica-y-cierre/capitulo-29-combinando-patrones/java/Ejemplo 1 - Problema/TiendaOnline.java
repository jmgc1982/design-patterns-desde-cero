public class TiendaOnline {

    public void comprar(String producto, double cantidad, String metodoPago) {

        System.out.println("Creando pedido");

        if (metodoPago.equals("TARJETA")) {

            System.out.println("Pagando con tarjeta");

        } else if (metodoPago.equals("PAYPAL")) {

            System.out.println("Pagando con PayPal");
        }

        System.out.println("Actualizando estado del pedido");

        System.out.println("Enviando email");
    }
}