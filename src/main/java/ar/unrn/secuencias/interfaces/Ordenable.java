package ar.unrn.secuencias.interfaces;

import java.util.Comparator;
import java.util.Iterator;

/**
 * Define un contrato para secuencias que pueden ser iteradas en orden según un comparador.
 *
 * <p>Implementaciones de esta interfaz permiten obtener un iterador que retorna
 * los elementos ordenados según el criterio especificado sin modificar la secuencia original.</p>
 *
 * @param <T> El tipo de elementos que esta secuencia ordena.
 */
public interface Ordenable<T> {

    /**
     * Retorna un iterador que itera sobre los elementos en orden según el comparador.
     *
     * <p>La iteración respeta el orden definido por el comparador sin alterar
     * la estructura de datos original. El iterador es una vista de solo lectura.</p>
     *
     * @param comparador el criterio de ordenamiento a aplicar.
     * @return un iterador que retorna los elementos ordenados.
     * @contract.pre comparador != null
     * @contract.post el iterador comienza en el primer elemento del orden especificado.
     */
    Iterator<T> ordenadoPor(Comparator<T> comparador);
}
