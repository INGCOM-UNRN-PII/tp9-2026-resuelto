package ar.unrn.agenda.patrones.factory;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.patrones.adapter.RepositorioAdapter;
import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import ar.unrn.secuencias.base.decorator.SetDecorador;

/**
 * Fábrica abstracta para la creación de instancias de Agenda configuradas. Implementa el
 * patrón Factory Method / Abstract Factory.
 */
public abstract class AgendaFactory {

    /**
     * Crea una instancia de Agenda con la configuración por defecto de la fábrica.
     */
    public abstract Agenda crearAgenda();

    /**
     * Fábrica para agendas personales que garantizan unicidad.
     *
     * <p>Crea una agenda que utiliza un decorador de conjunto para prevenir
     * la inserción de contactos duplicados a nivel de motor.</p>
     */
    public static class PersonalAgendaFactory extends AgendaFactory {
        /**
         * Crea una Agenda personal con motor de unicidad.
         *
         * @return una nueva instancia de {@link Agenda}.
         */
        @Override
        public Agenda crearAgenda() {
            ArregloDinamico<Contacto> motor = new ArregloDinamico<>();
            // Aplicamos el decorador de unicidad y el decorador de ordenamiento
            SetDecorador<Contacto> seguro = new SetDecorador<>(motor);
            OrdenableDecorator<Contacto> ordenable = new OrdenableDecorator<>(seguro);
            return new Agenda(new RepositorioAdapter<>(ordenable));
        }
    }

    /**
     * Fábrica para agendas de solo lectura o rápidas (sin decoradores extras).
     *
     * <p>Provee una agenda con configuración mínima para máxima velocidad de
     * acceso.</p>
     */
    public static class RapidaAgendaFactory extends AgendaFactory {
        /**
         * Crea una Agenda rápida sin decoradores adicionales.
         *
         * @return una nueva instancia de {@link Agenda}.
         */
        @Override
        public Agenda crearAgenda() {
            ArregloDinamico<Contacto> motor = new ArregloDinamico<>();
            OrdenableDecorator<Contacto> ordenable = new OrdenableDecorator<>(motor);
            return new Agenda(new RepositorioAdapter<>(ordenable));
        }
    }
}
