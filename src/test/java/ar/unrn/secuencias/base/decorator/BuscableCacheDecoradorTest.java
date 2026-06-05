package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Tests para BuscableCacheDecorador")
class BuscableCacheDecoradorTest {

    @Test
    @DisplayName("Reutiliza coincidencias cacheadas por criterio")
    void cacheaCoincidenciasPorCriterio() {
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        motor.agregar("uno");
        motor.agregar("dos");
        motor.agregar("tres");

        BuscableCacheDecorador<String> decorador = new BuscableCacheDecorador<>(motor);
        FiltratorContador longitudTres = new FiltratorContador(s -> s.length() == 3);

        assertEquals(2, contar(decorador.coincidencias(longitudTres)));
        assertEquals(3, longitudTres.cantidadEvaluaciones());
        assertEquals(2, contar(decorador.coincidencias(longitudTres)));
        assertEquals(3, longitudTres.cantidadEvaluaciones());
    }

    @Test
    @DisplayName("Invalida cache cuando se modifica un elemento")
    void invalidaCacheAlModificar() {
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        motor.agregar("aa");
        motor.agregar("bbb");

        BuscableCacheDecorador<String> decorador = new BuscableCacheDecorador<>(motor);
        FiltratorContador dosCaracteres = new FiltratorContador(s -> s.length() == 2);

        assertEquals(1, contar(decorador.coincidencias(dosCaracteres)));
        assertEquals(2, dosCaracteres.cantidadEvaluaciones());

        decorador.modificar(0, "cccc");

        assertEquals(0, contar(decorador.coincidencias(dosCaracteres)));
        assertEquals(4, dosCaracteres.cantidadEvaluaciones());
    }

    @Test
    @DisplayName("El decorador base buscable se comporta transparente")
    void decoradorBaseBuscableTransparente() {
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        motor.agregar("alpha");
        motor.agregar("beta");

        BuscableDecorador<String> decorador = new BuscableDecorador<>(motor);

        assertTrue(decorador.contiene("alpha"));
        assertEquals(1, decorador.indiceDe(s -> s.startsWith("b")));
        assertEquals(2, decorador.largo());
    }

    private int contar(Iterable<String> iterable) {
        int cantidad = 0;
        Iterator<String> iterator = iterable.iterator();
        while (iterator.hasNext()) {
            iterator.next();
            cantidad++;
        }
        return cantidad;
    }

    private static class FiltratorContador implements Filtrator<String> {

        private final Filtrator<String> filtrator;
        private int evaluaciones;

        FiltratorContador(Filtrator<String> filtrator) {
            this.filtrator = filtrator;
        }

        @Override
        public boolean cumple(String elemento) {
            this.evaluaciones++;
            return this.filtrator.cumple(elemento);
        }

        int cantidadEvaluaciones() {
            return this.evaluaciones;
        }
    }
}
