package ar.unrn.agenda.patrones.strategy;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Define el contrato para las estrategias de búsqueda en la agenda. Implementa el patrón
 * Strategy para permitir diferentes criterios de búsqueda.
 */
public interface BusquedaStrategy {

    /**
     * Crea un criterio de filtrado basado en un término de búsqueda.
     *
     * @param termino el texto o valor a buscar.
     *
     * @return un {@link Filtrator} configurado con el término.
     */
    Filtrator<Contacto> crearCriterio(String termino);
}
