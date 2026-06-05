package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para FiltratorBuilder")
public class FiltratorBuilderTest {

    static class Persona {
        String nombre;
        int edad;

        Persona(String nombre, int edad) {
            this.nombre = nombre;
            this.edad = edad;
        }

        String getNombre() { return nombre; }
        Integer getEdad() { return edad; }
    }

    @Test
    @DisplayName("Debe filtrar por igualdad")
    void testIgualdad() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .igual(Persona::getNombre, "Juan")
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe filtrar por mayor")
    void testMayor() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .mayor(Persona::getEdad, 18)
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Nene", 10)));
        assertFalse(filtro.cumple(new Persona("Nene", 18)));
    }

    @Test
    @DisplayName("Debe filtrar por menor")
    void testMenor() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .menor(Persona::getEdad, 18)
                .build();

        assertTrue(filtro.cumple(new Persona("Nene", 10)));
        assertFalse(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Nene", 18)));
    }

    @Test
    @DisplayName("Debe combinar con AND por defecto")
    void testAndDefault() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .igual(Persona::getNombre, "Juan")
                .mayor(Persona::getEdad, 18)
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertFalse(filtro.cumple(new Persona("Juan", 15)));
        assertFalse(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe combinar con OR")
    void testOr() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .igual(Persona::getNombre, "Juan")
                .or(new EqualFiltrator<>(Persona::getNombre, "Pedro"))
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertTrue(filtro.cumple(new Persona("Pedro", 20)));
        assertFalse(filtro.cumple(new Persona("Maria", 20)));
    }

    @Test
    @DisplayName("Debe negar con NOT")
    void testNot() {
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .igual(Persona::getNombre, "Juan")
                .not()
                .build();

        assertFalse(filtro.cumple(new Persona("Juan", 20)));
        assertTrue(filtro.cumple(new Persona("Pedro", 20)));
    }

    @Test
    @DisplayName("Debe soportar agrupamiento complejo")
    void testAgrupamiento() {
        // (Nombre == Juan OR Nombre == Pedro) AND Edad > 18
        Filtrator<Persona> filtro = FiltratorBuilder.<Persona>create()
                .andGroup(sub -> sub.igual(Persona::getNombre, "Juan")
                               .or(new EqualFiltrator<>(Persona::getNombre, "Pedro")))
                .mayor(Persona::getEdad, 18)
                .build();

        assertTrue(filtro.cumple(new Persona("Juan", 20)));
        assertTrue(filtro.cumple(new Persona("Pedro", 20)));
        assertFalse(filtro.cumple(new Persona("Juan", 15)));
        assertFalse(filtro.cumple(new Persona("Maria", 25)));
    }
}
