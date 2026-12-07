public class PasarelaBancaria {

    public boolean ejecutarTransaccion(long centimos) {

        System.out.println("[Banco] Procesando " + centimos + " céntimos");

        // Límite simulado de 1.000 EUR.

        return centimos > 0 && centimos <= 100_000;
    }
}