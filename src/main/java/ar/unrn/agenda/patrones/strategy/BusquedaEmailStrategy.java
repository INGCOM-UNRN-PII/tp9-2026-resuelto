package ar.unrn.agenda.patrones.strategy;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Estrategia de búsqueda que filtra contactos por su dirección de email.
 * La búsqueda requiere una coincidencia exacta del email.
 */
public class BusquedaEmailStrategy implements BusquedaStrategy {

    @Override
    public Filtrator<Contacto> crearCriterio(String termino) {
        return Contacto.filtroPorEmail(termino);
    }
}
