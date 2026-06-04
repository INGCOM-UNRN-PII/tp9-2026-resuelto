package ar.unrn.secuencias.base;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.patrones.adapter.RepositorioAdapter;
import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import ar.unrn.secuencias.base.decorator.SetDecorador;
import ar.unrn.secuencias.base.decorator.abstracto.ExpandableDecorable;
import ar.unrn.secuencias.excepciones.ConfiguracionInvalidaException;
import ar.unrn.secuencias.interfaces.Indexable;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CoberturaSecuenciasAdicionalTest {

    @Test
    void cubrirConstructoresYCasosDeArregloDinamico() {
        ArregloDinamico<String> base = new ArregloDinamico<>();
        base.agregar("a");
        base.agregar("b");
        base.agregar("a");

        ArregloDinamico<String> copia1 = new ArregloDinamico<>(base);
        ArregloDinamico<String> copia2 = new ArregloDinamico<>((Indexable<String>) base);
        ArregloDinamico<String> copia3 =
                new ArregloDinamico<>((ar.unrn.secuencias.interfaces.Expandable<String>) base);
        assertEquals(3, copia1.largo());
        assertEquals(3, copia2.largo());
        assertEquals(3, copia3.largo());

        assertThrows(ConfiguracionInvalidaException.class,
                () -> new ArregloDinamico<>((Indexable<String>) null));
        assertThrows(NullPointerException.class,
                () -> copia1.contiene((ar.unrn.secuencias.interfaces.Filtrator<String>) null));
        assertThrows(NullPointerException.class,
                () -> copia1.indiceDe((ar.unrn.secuencias.interfaces.Filtrator<String>) null));
        assertThrows(NullPointerException.class,
                () -> copia1.ultimoIndiceDe((ar.unrn.secuencias.interfaces.Filtrator<String>) null));
        assertThrows(NullPointerException.class,
                () -> copia1.coincidencias(null).iterator().hasNext());
        assertThrows(NullPointerException.class, () -> copia1.cuantosCoinciden(null));

        Iterator<String> it = copia1.coincidencias(s -> s.equals("z")).iterator();
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void cubrirSecuenciaDecoratorRepositorioYDecoradorAbstracto() {
        ArregloDinamico<Integer> motor = new ArregloDinamico<>();
        SetDecorador<Integer> set = new SetDecorador<>(motor);
        set.agregar(1);
        set.agregar(2);

        assertTrue(set.contiene(1));
        assertTrue(set.contiene(n -> n == 2));
        assertEquals(1, set.indiceDe(n -> n == 2));
        assertEquals(1, set.ultimoIndiceDe(n -> n == 2));
        assertEquals(1, set.cuantosCoinciden(n -> n == 1));
        assertTrue(set.coincidencias(n -> n > 0).iterator().hasNext());
        assertEquals(2, set.remover(1));
        assertThrows(IllegalArgumentException.class, () -> set.agregar(1));
        assertThrows(IllegalArgumentException.class, () -> set.modificar(0, 1));

        ExpandableDecorable<Integer> expandable = new ExpandableDecorable<>(motor);
        expandable.agregar(3);
        assertEquals(3, expandable.remover(expandable.largo() - 1));

        OrdenableDecorator<Contacto> ordenable =
                new OrdenableDecorator<>(new SetDecorador<>(new ArregloDinamico<>()));
        RepositorioAdapter<Contacto> repo = new RepositorioAdapter<>(ordenable);
        Contacto c = new Contacto("X", "Y", "x@y.com", LocalDate.of(1990, 1, 1),
                LocalDate.of(2024, 1, 1));
        repo.agregar(c);
        assertTrue(repo.contiene(c));
        assertEquals(0, repo.indiceDe(c));
        assertEquals(0, repo.ultimoIndiceDe(c));
        assertEquals(1, repo.cuantosCoinciden(ct -> true));
        assertTrue(repo.coincidencias(ct -> true).iterator().hasNext());
        assertTrue(repo.ordenadoPor(Contacto.ordenPorEmail()).iterator().hasNext());
        assertTrue(repo.iterator().hasNext());
        assertEquals(c, repo.remover(0));
    }
}
