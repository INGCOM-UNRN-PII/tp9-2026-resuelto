package ar.unrn.secuencias.filtrators;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Pruebas Exhaustivas de Infraestructura de Filtrado")
public class ExhaustiveFiltratorTest {

    @Test
    @DisplayName("Null Safety: Filtradores deben manejar elementos nulos")
    void testNullSafety() {
        Extractor<String, Integer> largoExtractor = new Extractor<String, Integer>() {
            @Override
            public Integer extraer(String s) {
                return s.length();
            }
        };

        Filtrator<String> igual = new EqualFiltrator<>(largoExtractor, 5);
        Filtrator<String> mayor = new GreaterFiltrator<>(largoExtractor, 5);
        Filtrator<String> menor = new LessFiltrator<>(largoExtractor, 5);

        assertFalse(igual.cumple(null), "EqualFiltrator debe retornar false para null");
        assertFalse(mayor.cumple(null), "GreaterFiltrator debe retornar false para null");
        assertFalse(menor.cumple(null), "LessFiltrator debe retornar false para null");
    }

    @Test
    @DisplayName("Composición Lógica Compleja: (A AND B) OR (C AND NOT D)")
    void testComplexLogicComposition() {
        // Objeto de prueba simple
        class Item {
            int v;
            Item(int v) { this.v = v; }
        }
        
        Extractor<Item, Integer> ext = new Extractor<Item, Integer>() {
            @Override public Integer extraer(Item i) { return i.v; }
        };

        // Construcción manual siguiendo la estructura: (v > 10 AND v < 20) OR (v == 5 AND NOT v < 0)
        Filtrator<Item> vMayor10 = new GreaterFiltrator<>(ext, 10);
        Filtrator<Item> vMenor20 = new LessFiltrator<>(ext, 20);
        Filtrator<Item> vIgual5 = new EqualFiltrator<>(ext, 5);
        Filtrator<Item> vMenor0 = new LessFiltrator<>(ext, 0);

        Filtrator<Item> parte1 = new AndFiltrator<>(vMayor10, vMenor20);
        Filtrator<Item> parte2 = new AndFiltrator<>(vIgual5, new NotFiltrator<>(vMenor0));
        
        Filtrator<Item> finalCriterio = new OrFiltrator<>(parte1, parte2);

        assertTrue(finalCriterio.cumple(new Item(15)), "15 está entre 10 y 20");
        assertTrue(finalCriterio.cumple(new Item(5)), "5 cumple la segunda parte");
        assertFalse(finalCriterio.cumple(new Item(25)), "25 no cumple nada");
        assertFalse(finalCriterio.cumple(new Item(8)), "8 no cumple nada");
    }

    @Test
    @DisplayName("FiltroBuilder de Contacto: Combinaciones exhaustivas")
    void testContactoBuilderExhaustive() {
        LocalDate nac = LocalDate.of(1990, 5, 20);
        Contacto c = new Contacto("Juan", "Perez", "juan@test.com", nac);

        // Caso: Nombre coincide Y Apellido coincide Y (Nacido después de 1980 O Email termina en .com)
        Filtrator<Contacto> complex = Contacto.nuevoFiltro()
                .nombreIgual("Juan")
                .apellidoIgual("Perez")
                .and(Contacto.nuevoFiltro()
                        .nacidoDespuesDe(LocalDate.of(1980, 1, 1))
                        .or(new Filtrator<Contacto>() {
                            @Override
                            public boolean cumple(Contacto c) {
                                return c.formatear("{email}").endsWith(".com");
                            }
                        })
                        .build())
                .build();

        assertTrue(complex.cumple(c));
        
        // Caso: NOT (Email igual a juan@test.com)
        Filtrator<Contacto> notEmail = Contacto.nuevoFiltro()
                .emailIgual("juan@test.com")
                .not()
                .build();
        
        assertFalse(notEmail.cumple(c));
        assertTrue(notEmail.cumple(new Contacto("A", "B", "otro@test.com", nac)));
    }

    @Test
    @DisplayName("Greater/Less Filtrator: Diferentes tipos Comparables")
    void testComparableTypes() {
        Extractor<String, String> self = new Extractor<String, String>() {
            @Override public String extraer(String s) { return s; }
        };

        Filtrator<String> alfabetico = new GreaterFiltrator<>(self, "M");
        assertTrue(alfabetico.cumple("Z"));
        assertFalse(alfabetico.cumple("A"));
        assertFalse(alfabetico.cumple("M"));

        Filtrator<String> menorAlfabetico = new LessFiltrator<>(self, "M");
        assertTrue(menorAlfabetico.cumple("A"));
        assertFalse(menorAlfabetico.cumple("Z"));
    }

    @Test
    @DisplayName("FiltratorBuilder: Build sin criterios retorna identidad (true)")
    void testEmptyBuilder() {
        Filtrator<Object> siempreTrue = FiltratorBuilder.create().build();
        assertTrue(siempreTrue.cumple(new Object()));
        assertTrue(siempreTrue.cumple(null)); // La implementación anónima actual retorna true
    }
}
