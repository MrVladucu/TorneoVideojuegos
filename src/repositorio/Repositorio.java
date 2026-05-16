package repositorio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;


public class Repositorio<T> {

    private final List<T> elementos = new ArrayList<>();


    public void agregar(T elemento) {
        if (elemento == null)
            throw new IllegalArgumentException("No se puede agregar un elemento nulo.");
        elementos.add(elemento);
    }


    public boolean eliminar(Predicate<T> criterio) {
        return elementos.removeIf(criterio);
    }


    public Optional<T> buscarPrimero(Predicate<T> criterio) {
        return elementos.stream()
                .filter(criterio)
                .findFirst();
    }


    public List<T> filtrar(Predicate<T> criterio) {
        return elementos.stream()
                .filter(criterio)
                .toList();
    }


    public List<T> obtenerTodos() {
        return Collections.unmodifiableList(elementos);
    }


    public int tamanio() {
        return elementos.size();
    }


    public boolean existe(Predicate<T> criterio) {
        return elementos.stream().anyMatch(criterio);
    }
}
