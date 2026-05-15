package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.Indexable;

/**
 * Interfaz Strategy para el ordenamiento de contactos.
 */
public interface Ordenador {
    /**
     * Ordena una colección de contactos sin alterar la original.
     * @param contactos los contactos a ordenar
     * @return una nueva colección indexable ordenada
     */
    Indexable<Contacto> ordenar(Indexable<Contacto> contactos);
}
