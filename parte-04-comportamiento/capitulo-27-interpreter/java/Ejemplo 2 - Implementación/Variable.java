import java.util.Objects;

public class Variable implements Expresion {

    private final String nombre;

    public Variable(String nombre) {

        this.nombre = Objects.requireNonNull(nombre);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        return contexto.obtener(nombre);
    }
}
