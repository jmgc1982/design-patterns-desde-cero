import java.util.Objects;

public class ExpresionNot implements Expresion {

    private final Expresion expresion;

    public ExpresionNot(Expresion expresion) {

        this.expresion = Objects.requireNonNull(expresion);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        return !expresion.interpretar(contexto);
    }
}
