package ar.unrn.secuencias.interfaces;

/**
 * Define un contrato para objetos que actúan como predicados ofiltros sobre elementos de
 * tipo {@code T}.
 *
 * <p>Instancias de esta clase permiten desacoplar la lógica de selección de elementos
 * de la estructura de datos que los contiene y preservar el encapsulamiento, de paso
 * </p>
 *
 * @param <T> El tipo de elementos que este filtro puede evaluar.
 */
public interface Filtrator<T> {

    /**
     * Evalúa si un elemento dado cumple con las condiciones definidas por el filtro.
     *
     * <p>La implementación de este método debe ser determinística: para un mismo estado
     * del elemento y del filtro, el resultado debe ser el mismo en llamadas
     * sucesivas.</p>
     *
     * @param elemento El objeto a evaluar.
     *
     * @return {@code true} si el elemento cumple la condición, {@code false} en caso
     * contrario.
     *
     * @contract.pre {@code elemento != null} (dependiendo de la implementación, algunos
     * filtros podrían permitir nulos, pero se recomienda evitarlo).
     * @contract.post El estado del elemento no debe ser modificado por la evaluación
     * (método puro).
     */
    boolean cumple(T elemento);
}
