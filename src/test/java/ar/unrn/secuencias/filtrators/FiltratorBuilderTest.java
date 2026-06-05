package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para FiltratorBuilder (OO)")
public class FiltratorBuilderTest {

    static class Persona {
        String nombre;
        int edad;

        Persona(String nombre, int edad) {
            this.nombre = nombre;
            this.edad = edad;
        }
    }

    @Test
    @DisplayName("Debe filtrar por igualdad")
    void testIgualdad() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .igual(new Extractor<Persona, String>() {
                    @Override
                    public String extraer(Persona p) {
                        return p.nombre;
                    }
                }, "Juan")
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe filtrar por mayor")
    void testMayor() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .mayor(new Extractor<Persona, Integer>() {
                    @Override
                    public Integer extraer(Persona p) {
                        return p.edad;
                    }
                }, 18)
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Nene", 10)));
    }

    @Test
    @DisplayName("Debe combinar con AND por defecto")
    void testAndDefault() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .igual(new Extractor<Persona, String>() {
                    @Override
                    public String extraer(Persona p) {
                        return p.nombre;
                    }
                }, "Juan")
                .mayor(new Extractor<Persona, Integer>() {
                    @Override
                    public Integer extraer(Persona p) {
                        return p.edad;
                    }
                }, 18)
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Juan", 15)));
        assertFalse(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe negar con NOT")
    void testNot() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .igual(new Extractor<Persona, String>() {
                    @Override
                    public String extraer(Persona p) {
                        return p.nombre;
                    }
                }, "Juan")
                .not()
                .build();

        assertFalse(filtro.cumple(new Persona("Juan", 20)));
        assertTrue(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe soportar composición manual (OR)")
    void testOrManual() {
        FiltratorBuilder<Persona> builder = FiltratorBuilder.create();
        Filtrator<Persona> filtro = builder
                .igual(new Extractor<Persona, String>() {
                    @Override
                    public String extraer(Persona p) {
                        return p.nombre;
                    }
                }, "Juan")
                .or(new EqualFiltrator<>(new Extractor<Persona, String>() {
                    @Override
                    public String extraer(Persona p) {
                        return p.nombre;
                    }
                }, "Pedro"))
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertTrue(filtro.cumple(new Persona("Pedro", 20)));
        assertFalse(filtro.cumple(new Persona("Maria", 20)));
    }
}
