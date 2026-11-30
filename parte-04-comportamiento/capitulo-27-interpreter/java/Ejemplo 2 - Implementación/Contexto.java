import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

public class Contexto {

    private final Map<String, Boolean> variables = new HashMap<>();

    public void establecer(String nombre, boolean valor) {

        variables.put(Objects.requireNonNull(nombre), valor);
    }

    public boolean obtener(String nombre) {

        Boolean valor = variables.get(nombre);

        if (valor == null) {

            throw new NoSuchElementException("Variable no definida: " + nombre);
        }

        return valor;
    }
}
