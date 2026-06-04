package ar.unrn.agenda.patrones.adapter;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import ar.unrn.secuencias.base.decorator.abstracto.IndexableDecorable;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class RepositorioAdapterCoverageTest {

    @Test
    void cubrirDelegacionesYConstructorInvalido() {
        IndexableDecorable<Integer> soloIndexable =
                new IndexableDecorable<>(new ArregloDinamico<>());
        assertThrows(IllegalArgumentException.class,
                () -> new RepositorioAdapter<>(soloIndexable));

        RepositorioAdapter<Integer> repo =
                new RepositorioAdapter<>(new OrdenableDecorator<>(new ArregloDinamico<>()));
        repo.agregar(3);
        repo.agregar(1);
        repo.agregar(2);

        assertEquals(3, repo.largo());
        assertTrue(repo.contiene(1));
        assertTrue(repo.contiene(n -> n == 2));
        assertEquals(0, repo.indiceDe(3));
        assertEquals(2, repo.ultimoIndiceDe(2));
        assertEquals(1, repo.indiceDe(n -> n == 1));
        assertEquals(2, repo.ultimoIndiceDe(n -> n <= 2));
        assertEquals(2, repo.cuantosCoinciden(n -> n <= 2));
        assertTrue(repo.coincidencias(n -> n == 3).iterator().hasNext());
        assertEquals(1, repo.ordenadoPor(Comparator.naturalOrder()).iterator().next());
        assertTrue(repo.iterator().hasNext());

        repo.modificar(0, 4);
        assertEquals(4, repo.obtener(0));
        assertEquals(4, repo.remover(0));
    }
}
