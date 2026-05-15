package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.Indexable;
import ar.unrn.agenda.estructuras.ListaIndexable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Estrategia de ordenamiento por Fecha de Nacimiento.
 */
public class OrdenadorPorFechaNacimiento implements Ordenador {
    private static class ComparadorPorFechaNacimiento implements Comparator<Contacto> {
        @Override
        public int compare(Contacto c1, Contacto c2) {
            return c1.obtenerFechaNacimiento().compareTo(c2.obtenerFechaNacimiento());
        }
    }

    @Override
    public Indexable<Contacto> ordenar(Indexable<Contacto> contactos) {
        List<Contacto> lista = new ArrayList<>();
        for (Contacto c : contactos) {
            lista.add(c);
        }
        Collections.sort(lista, new ComparadorPorFechaNacimiento());
        return new ListaIndexable<>(lista);
    }
}
