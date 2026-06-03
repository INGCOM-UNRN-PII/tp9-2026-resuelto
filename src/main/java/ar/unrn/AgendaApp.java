package ar.unrn;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.modelo.Grupo;
import ar.unrn.secuencias.base.ArregloDinamico;
import java.time.LocalDate;

/**
 * Punto de entrada para probar la agenda.
 */
public class AgendaApp {

    /**
     * main.
     * @param args argumentos
     */
    public static void main(String[] args) {
        System.out.println("Iniciando Agenda...");
        Agenda agenda = new Agenda();
        
        Contacto juan = new Contacto("Juan", "Perez", "juan@test.com", LocalDate.of(1990, 1, 1), LocalDate.now());
        Contacto ana = new Contacto("Ana", "Gomez", "ana@test.com", LocalDate.of(1992, 5, 5), LocalDate.now());
        Contacto carlos = new Contacto("Carlos", "Alvarez", "carlos@test.com", LocalDate.of(1985, 3, 10), LocalDate.now());
        
        agenda.agregarContacto(juan);
        agenda.agregarContacto(ana);
        agenda.agregarContacto(carlos);
        
        System.out.println("Contactos ordenados por nombre:");
        ArregloDinamico<Contacto> porNombre = agenda.listarContactosOrdenadosPorNombreApellido();
        for (Contacto c : porNombre) {
            System.out.println(" - " + c.toString());
        }
        
        System.out.println("Contactos ordenados por edad:");
        ArregloDinamico<Contacto> porEdad = agenda.listarContactosOrdenadosPorFechaDeNacimiento();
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
