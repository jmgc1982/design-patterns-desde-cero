import java.util.Objects;

public class ExpresionOr implements Expresion {

    private final Expresion izquierda;
    private final Expresion derecha;

    public ExpresionOr(Expresion izquierda, Expresion derecha) {

        this.izquierda = Objects.requireNonNull(izquierda);
        this.derecha = Objects.requireNonNull(derecha);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        return izquierda.interpretar(contexto) || derecha.interpretar(contexto);
    }
}
