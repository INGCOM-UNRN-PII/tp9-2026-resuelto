package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.patrones.adapter.ArrayListRepositorioAdapter;
import ar.unrn.agenda.patrones.adapter.RepositorioAdapter;
import ar.unrn.agenda.patrones.command.AgregarContactoCommand;
import ar.unrn.agenda.patrones.factory.AgendaFactory;
import ar.unrn.agenda.patrones.observer.ConsoleLoggerObserver;
import ar.unrn.agenda.patrones.strategy.BusquedaEmailStrategy;
import ar.unrn.agenda.patrones.visitor.ReporteTextoVisitor;
import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para Patrones de Diseño (Nivel A y B)")
public class PatronesTest {

    @Test
    @DisplayName("Adapter: Repositorio desacopla el motor")
    void testAdapter() {
        OrdenableDecorator<Contacto> motor =
                new OrdenableDecorator<>(new ArregloDinamico<>());
        RepositorioAdapter<Contacto> adapter = new RepositorioAdapter<>(motor);
        Agenda agenda = new Agenda(adapter);

        Contacto c = Contacto.crearAleatorio();
        agenda.agregarContacto(c);
        assertEquals(1, agenda.cantidadTotalDeContactos());
        assertTrue(agenda.verificarExistenciaDeContacto(c));
    }

    @Test
    @DisplayName("Adapter: Repositorio con ArrayList (Java Collections)")
    void testArrayListAdapter() {
        ArrayListRepositorioAdapter<Contacto> adapter =
                new ArrayListRepositorioAdapter<>();
        Agenda agenda = new Agenda(adapter);

        Contacto c = Contacto.crearAleatorio();
        agenda.agregarContacto(c);

        assertEquals(1, agenda.cantidadTotalDeContactos());
        assertEquals(c, agenda.buscarContactoPorEmail(c.formatear("{email}")));

        agenda.eliminarContacto(c.formatear("{email}"));
        assertEquals(0, agenda.cantidadTotalDeContactos());
    }

    @Test
    @DisplayName("Factory: Creación de agendas configuradas")
    void testFactory() {
        AgendaFactory factory = new AgendaFactory.PersonalAgendaFactory();
        Agenda agenda = factory.crearAgenda();
        assertNotNull(agenda);
        assertEquals(0, agenda.cantidadTotalDeContactos());
    }

    @Test
    @DisplayName("Observer: Notificación de cambios")
    void testObserver() {
        Agenda agenda = new Agenda();
        final boolean[] notificado = {false};

        agenda.agregarObservador(new ConsoleLoggerObserver() {
            @Override
            public void contactoAgregado(Contacto c) {
                notificado[0] = true;
            }
        });

        agenda.agregarContacto(Contacto.crearAleatorio());
        assertTrue(notificado[0], "El observador debería haber sido notificado");
    }

    @Test
    @DisplayName("Strategy: Intercambio de algoritmos de búsqueda")
    void testStrategy() {
        Agenda agenda = new Agenda();
        Contacto c = new Contacto("Test", "User", "test@strategy.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));
        agenda.agregarContacto(c);

        Iterable<Contacto> r1 = agenda.buscar("test@strategy.com",
                new BusquedaEmailStrategy());
        java.util.Iterator<Contacto> it1 = r1.iterator();
        assertTrue(it1.hasNext());
        assertEquals(c, it1.next());
        assertFalse(it1.hasNext());

        Iterable<Contacto> r2 = agenda.buscar("inexistente",
                new BusquedaEmailStrategy());
        assertFalse(r2.iterator().hasNext());
    }

    @Test
    @DisplayName("Visitor: Operaciones externas sobre el modelo")
    void testVisitor() {
        Agenda agenda = new Agenda();
        agenda.agregarContacto(Contacto.crearAleatorio());

        ReporteTextoVisitor visitor = new ReporteTextoVisitor();
        agenda.aceptar(visitor);

        String reporte = visitor.obtenerReporte();
        assertTrue(reporte.contains("REPORTE DE AGENDA"));
        assertTrue(reporte.contains("Total: 1"));
    }

    @Test
    @DisplayName("Command: Encapsulamiento de acciones y undo")
    void testCommand() {
        Agenda agenda = new Agenda();
        Contacto c = Contacto.crearAleatorio();
        AgregarContactoCommand cmd = new AgregarContactoCommand(agenda, c);

        cmd.ejecutar();
        assertEquals(1, agenda.cantidadTotalDeContactos());

        cmd.deshacer();
        assertEquals(0, agenda.cantidadTotalDeContactos());
    }
}
