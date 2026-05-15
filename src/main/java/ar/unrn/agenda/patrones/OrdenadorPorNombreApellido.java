package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.Indexable;
import ar.unrn.agenda.estructuras.ListaIndexable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Estrategia de ordenamiento por Nombre y luego Apellido.
 */
public class OrdenadorPorNombreApellido implements Ordenador {
    private static class ComparadorPorNombreApellido implements Comparator<Contacto> {
        @Override
        public int compare(Contacto c1, Contacto c2) {
            int cmp = c1.obtenerNombre().compareTo(c2.obtenerNombre());
            if (cmp == 0) {
                cmp = c1.obtenerApellido().compareTo(c2.obtenerApellido());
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
        Collections.sort(lista, new ComparadorPorNombreApellido());
        return new ListaIndexable<>(lista);
    }
}
