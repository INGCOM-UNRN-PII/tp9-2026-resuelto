package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Builder para construir criterios de filtrado de forma fluida.
 * Permite combinar comparaciones simples con operaciones lógicas.
 *
 * @param <T> El tipo de objeto a filtrar.
 */
public class FiltratorBuilder<T> {

    @Nullable
    private Filtrator<T> current;

    private FiltratorBuilder() {
    }

    /**
     * Crea una nueva instancia de FiltratorBuilder.
     *
     * @param <T> El tipo de objeto a filtrar.
     * @return Una nueva instancia de FiltratorBuilder.
     */
    public static <T> FiltratorBuilder<T> create() {
        return new FiltratorBuilder<>();
    }

    /**
     * Agrega un criterio de igualdad al filtro actual (usando AND por defecto si ya existe uno).
     *
     * @param extractor Función para extraer el valor del elemento.
     * @param valor     Valor con el que comparar.
     * @param <V>       El tipo del valor a comparar.
     * @return El builder para seguir encadenando.
     */
    public <V> FiltratorBuilder<T> igual(Function<T, V> extractor, V valor) {
        return and(new EqualFiltrator<>(extractor, valor));
    }

    /**
     * Agrega un criterio de 'mayor que' al filtro actual (usando AND por defecto if ya existe uno).
     *
     * @param extractor Función para extraer el valor del elemento.
     * @param valor     Valor con el que comparar.
     * @param <V>       El tipo del valor comparable.
     * @return El builder para seguir encadenando.
     */
    public <V extends Comparable<V>> FiltratorBuilder<T> mayor(Function<T, V> extractor, V valor) {
        return and(new GreaterFiltrator<>(extractor, valor));
    }

    /**
     * Agrega un criterio de 'menor que' al filtro actual (usando AND por defecto if ya existe uno).
     *
     * @param extractor Función para extraer el valor del elemento.
     * @param valor     Valor con el que comparar.
     * @param <V>       El tipo del valor comparable.
     * @return El builder para seguir encadenando.
     */
    public <V extends Comparable<V>> FiltratorBuilder<T> menor(Function<T, V> extractor, V valor) {
        return and(new LessFiltrator<>(extractor, valor));
    }

    /**
     * Combina el filtro actual con otro Filtrator usando una operación AND.
     *
     * @param otro El otro filtrator a combinar.
     * @return El builder para seguir encadenando.
     */
    public FiltratorBuilder<T> and(Filtrator<T> otro) {
        if (current == null) {
            current = otro;
        } else {
            current = new AndFiltrator<>(current, otro);
        }
        return this;
    }

    /**
     * Combina el filtro actual con otro Filtrator usando una operación OR.
     *
     * @param otro El otro filtrator a combinar.
     * @return El builder para seguir encadenando.
     */
    public FiltratorBuilder<T> or(Filtrator<T> otro) {
        if (current == null) {
            current = otro;
        } else {
            current = new OrFiltrator<>(current, otro);
        }
        return this;
    }

    /**
     * Niega el filtro construido hasta el momento.
     *
     * @return El builder para seguir encadenando.
     */
    public FiltratorBuilder<T> not() {
        if (current != null) {
            current = new NotFiltrator<>(current);
        }
        return this;
    }

    /**
     * Combina el filtro actual con un grupo de criterios (configurados vía un sub-builder)
     * usando una operación AND.
     *
     * @param configurador El consumidor que configura el sub-builder.
     * @return El builder para seguir encadenando.
     */
    public FiltratorBuilder<T> andGroup(Consumer<FiltratorBuilder<T>> configurador) {
        FiltratorBuilder<T> subBuilder = FiltratorBuilder.create();
        configurador.accept(subBuilder);
        return and(subBuilder.build());
    }

    /**
     * Combina el filtro actual con un grupo de criterios (configurados vía un sub-builder)
     * usando una operación OR.
     *
     * @param configurador El consumidor que configura el sub-builder.
     * @return El builder para seguir encadenando.
     */
    public FiltratorBuilder<T> orGroup(Consumer<FiltratorBuilder<T>> configurador) {
        FiltratorBuilder<T> subBuilder = FiltratorBuilder.create();
        configurador.accept(subBuilder);
        return or(subBuilder.build());
    }

    /**
     * Construye y retorna el Filtrator resultante.
     *
     * @return El Filtrator construido. Si no se agregaron criterios, retorna uno que siempre es true.
     */
    public Filtrator<T> build() {
        if (current == null) {
            return elemento -> true;
        }
        return current;
    }
}
