package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para FiltratorBuilder (OO Puro)")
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
    @DisplayName("Debe combinar con AND por defecto (usando clases anónimas)")
    void testAndDefault() {
        Filtrator<Persona> nombreJuan = new Filtrator<Persona>() {
            @Override
            public boolean cumple(Persona p) {
                return p.nombre.equals("Juan");
            }
        };

        Filtrator<Persona> mayor18 = new Filtrator<Persona>() {
            @Override
            public boolean cumple(Persona p) {
                return p.edad > 18;
            }
        };

        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .and(nombreJuan)
                .and(mayor18)
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Juan", 15)));
        assertFalse(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe negar con NOT")
    void testNot() {
        Filtrator<Persona> nombreJuan = new Filtrator<Persona>() {
            @Override
            public boolean cumple(Persona p) {
                return p.nombre.equals("Juan");
            }
        };

        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .and(nombreJuan)
                .not()
                .build();

        assertFalse(filtro.cumple(new Persona("Juan", 20)));
        assertTrue(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe soportar composición manual (OR)")
    void testOrManual() {
        Filtrator<Persona> nombreJuan = new Filtrator<Persona>() {
            @Override
            public boolean cumple(Persona p) {
                return p.nombre.equals("Juan");
            }
        };

        Filtrator<Persona> nombrePedro = new Filtrator<Persona>() {
            @Override
            public boolean cumple(Persona p) {
                return p.nombre.equals("Pedro");
            }
        };

        FiltratorBuilder<Persona> builder = FiltratorBuilder.create();
        Filtrator<Persona> filtro = builder
                .and(nombreJuan)
                .or(nombrePedro)
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertTrue(filtro.cumple(new Persona("Pedro", 20)));
        assertFalse(filtro.cumple(new Persona("Maria", 20)));
    }
}
