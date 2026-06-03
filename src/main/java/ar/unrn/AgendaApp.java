package ar.unrn;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.modelo.Grupo;
import java.time.LocalDate;
import java.time.ZoneId;

/**
 * Aplicación de demostración para el sistema de Agenda.
 *
 * <p>Esta clase sirve como punto de entrada (main) para ejemplificar el uso
 * de los patrones de diseño aplicados (Composite, Iterator, Decorator) y
 * las funcionalidades de ordenamiento y filtrado de la agenda.</p>
 */
public class AgendaApp {

    /**
     * Punto de entrada principal de la aplicación.
     *
     * <p>Crea una agenda, agrega contactos individuales, organiza contactos
     * en grupos jerárquicos (Composite) y muestra listas ordenadas por
     * diferentes criterios.</p>
     *
     * @param args argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        System.out.println("Iniciando Agenda...");
        Agenda agenda = new Agenda();
        
        Contacto juan = new Contacto("Juan", "Perez", "juan@test.com", LocalDate.of(1990, 1, 1), LocalDate.now(ZoneId.systemDefault()));
        Contacto ana = new Contacto("Ana", "Gomez", "ana@test.com", LocalDate.of(1992, 5, 5), LocalDate.now(ZoneId.systemDefault()));
        Contacto carlos = new Contacto("Carlos", "Alvarez", "carlos@test.com", LocalDate.of(1985, 3, 10), LocalDate.now(ZoneId.systemDefault()));
        
        agenda.agregarContacto(juan);
        agenda.agregarContacto(ana);
        agenda.agregarContacto(carlos);
        
        System.out.println("Contactos ordenados por nombre:");
        Iterable<Contacto> porNombre = agenda.listarContactosOrdenadosPorNombreApellido();
        for (Contacto c : porNombre) {
            System.out.println(" - " + c.toString());
        }
        
        System.out.println("Contactos ordenados por edad:");
        Iterable<Contacto> porEdad = agenda.listarContactosOrdenadosPorFechaDeNacimiento();
        for (Contacto c : porEdad) {
            System.out.println(" - " + c.formatear("{nombre} {apellido} nació el {nacimiento}"));
        }
        
        System.out.println("Creando grupos (Composite)...");
        Grupo amigos = new Grupo("Amigos");
        amigos.agregarMiembro(juan);
        amigos.agregarMiembro(ana);
        
        Grupo familia = new Grupo("Familia");
        familia.agregarMiembro(carlos);
        
        Grupo todos = new Grupo("Todos mis contactos");
        todos.agregarMiembro(amigos);
        todos.agregarMiembro(familia);
        
        System.out.println("El grupo 'Todos mis contactos' contiene: " + todos.cantidadTotal() + " personas.");
        System.out.println("¿Contiene a Juan? " + todos.contiene(juan));
    }
}
