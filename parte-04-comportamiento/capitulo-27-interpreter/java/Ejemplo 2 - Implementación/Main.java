public class Main {

    public static void main(String[] args) {

        Contexto contexto = new Contexto();

        contexto.establecer("ACTIVO", true);
        contexto.establecer("PREMIUM", false);
        contexto.establecer("ADMIN", true);
        contexto.establecer("BLOQUEADO", false);

        // Expresiones terminales

        Expresion activo = new Variable("ACTIVO");

        Expresion premium = new Variable("PREMIUM");

        Expresion admin = new Variable("ADMIN");

        Expresion bloqueado = new Variable("BLOQUEADO");

        // PREMIUM OR ADMIN

        Expresion premiumOAdmin = new ExpresionOr(premium, admin);

        // ACTIVO AND (PREMIUM OR ADMIN)

        Expresion reglaAcceso = new ExpresionAnd(activo, premiumOAdmin);

        System.out.println("Regla: ACTIVO AND (PREMIUM OR ADMIN)");

        System.out.println("Resultado: " + reglaAcceso.interpretar(contexto));

        // ACTIVO AND NOT BLOQUEADO

        Expresion reglaSeguridad = new ExpresionAnd( activo, new ExpresionNot(bloqueado));

        System.out.println();

        System.out.println("Regla: ACTIVO AND NOT BLOQUEADO");

        System.out.println("Resultado: " + reglaSeguridad.interpretar(contexto));

        // Modificamos el contexto

        contexto.establecer("ADMIN", false);

        System.out.println();

        System.out.println("Después de cambiar ADMIN a false:");

        System.out.println("Resultado acceso: " + reglaAcceso.interpretar(contexto));
    }
}
