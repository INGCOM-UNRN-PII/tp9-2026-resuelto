package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.Indexable;
import ar.unrn.agenda.estructuras.ListaIndexable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Estrategia de ordenamiento por Apellido y luego Nombre.
 */
public class OrdenadorPorApellidoNombre implements Ordenador {
    private static class ComparadorPorApellidoNombre implements Comparator<Contacto> {
        @Override
        public int compare(Contacto c1, Contacto c2) {
            int cmp = c1.obtenerApellido().compareTo(c2.obtenerApellido());
            if (cmp == 0) {
                cmp = c1.obtenerNombre().compareTo(c2.obtenerNombre());
            }
            return cmp;
        }
    }

    @Override
    public Indexable<Contacto> ordenar(Indexable<Contacto> contactos) {
        List<Contacto> lista = new ArrayList<>();
        for (Contacto c : contactos) {
            lista.add(c);
        }
        Collections.sort(lista, new ComparadorPorApellidoNombre());
        return new ListaIndexable<>(lista);
    }
}
