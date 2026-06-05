package ar.unrn;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.modelo.Grupo;
import ar.unrn.agenda.patrones.adapter.RepositorioAdapter;
import ar.unrn.agenda.patrones.strategy.BusquedaEmailStrategy;
import ar.unrn.agenda.patrones.strategy.BusquedaStrategy;
import ar.unrn.secuencias.base.decorator.FiltrableDecorador;
import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import ar.unrn.secuencias.base.decorator.SetDecorador;
import ar.unrn.secuencias.filtrators.AndFiltrator;
import ar.unrn.secuencias.filtrators.NotFiltrator;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.memento.ArregloPersistente;
import ar.unrn.secuencias.memento.ElementoCodec;
import ar.unrn.secuencias.memento.InMemoryMementoStorage;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Aplicación de demostración para el sistema de Agenda.
 *
 * <p>Esta clase sirve como punto de entrada (main) para ejemplificar el uso
 * de los patrones de diseño aplicados (Composite, Iterator, Decorator, Strategy) y las
 * funcionalidades de ordenamiento y filtrado de la agenda.</p>
 */
public class AgendaApp {

    private static final int CONTACTOS_MASIVOS = 20000;
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String SEPARADOR_CODEC = "\u001F";

    /**
     * Punto de entrada principal de la aplicación.
     *
     * <p>Crea una agenda, agrega contactos individuales, organiza contactos
     * en grupos jerárquicos (Composite) y muestra listas ordenadas por diferentes
     * criterios.</p>
     *
     * @param args argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      DEMOSTRACIÓN AVANZADA: AGENDA UNRN          ");
        System.out.println("==================================================\n");

        // 1. Motor persistente + Decoradores (Set/Ordenable)
        ArregloPersistente<Contacto> motorBase = new ArregloPersistente<>(
                new InMemoryMementoStorage(),
                new ContactoCodec()
        );
        SetDecorador<Contacto> decoradorSet = new SetDecorador<>(motorBase);
        OrdenableDecorator<Contacto> motorOrdenable =
                new OrdenableDecorator<>(decoradorSet);

        // Inyectamos el motor desacoplado mediante un Adapter
        Agenda agenda = new Agenda(new RepositorioAdapter<>(motorOrdenable));

        System.out.println("--- 1. Carga de Contactos (masiva) ---");
        Contacto juan = new Contacto("Juan", "Perez", "juan@test.com",
                LocalDate.of(1990, 1, 1));
        Contacto ana = new Contacto("Ana", "Gomez", "ana@test.com",
                LocalDate.of(1992, 5, 5));
        Contacto carlos = new Contacto("Carlos", "Alvarez", "carlos@test.com",
                LocalDate.of(1985, 3, 10));
        Contacto beatriz = new Contacto("Beatriz", "Perez", "beatriz@test.com",
                LocalDate.of(1988, 8, 20));

        agenda.agregarContacto(juan);
        agenda.agregarContacto(ana);
        agenda.agregarContacto(carlos);
        agenda.agregarContacto(beatriz);
        for (int i = 0; i < CONTACTOS_MASIVOS; i++) {
            agenda.agregarContacto(new Contacto(
                    "Nombre" + i,
                    "Apellido" + (i % 400),
                    "contacto+" + i + "@unrn.test",
                    LocalDate.of(1970 + (i % 40), (i % 12) + 1, (i % 28) + 1)
            ));
        }
        System.out.println("Contactos cargados: " + agenda.cantidadTotalDeContactos());

        try {
            System.out.println("Intentando agregar un duplicado (juan@test.com)...");
            agenda.agregarContacto(new Contacto("Juan", "Perez",
                    "juan@test.com",
                    LocalDate.now(ZoneId.systemDefault()),
                    LocalDate.now(ZoneId.systemDefault())));
        } catch (Exception e) {
            System.out.println("Bloqueado por validación de Agenda: " + e.getMessage());
        }

        // 2. Memento: snapshot/restauración sobre carga grande
        System.out.println("\n--- 2. Memento sobre carga grande ---");
        motorBase.guardarSnapshot("estado-inicial-masivo");
        for (int i = 0; i < 120; i++) {
            agenda.eliminarContacto("contacto+" + i + "@unrn.test");
        }
        for (int i = 0; i < 60; i++) {
            agenda.agregarContacto(new Contacto(
                    "Extra" + i,
                    "PostSnapshot",
                    "extra+" + i + "@unrn.test",
                    LocalDate.of(1995, (i % 12) + 1, (i % 28) + 1)
            ));
        }
        System.out.println("Contactos luego de mutaciones: " +
                agenda.cantidadTotalDeContactos());
        motorBase.restaurarSnapshot("estado-inicial-masivo");
        System.out.println("Contactos tras restaurar snapshot: " +
                agenda.cantidadTotalDeContactos());

        // 3. Ordenamiento Compuesto
        System.out.println("\n--- 3. Listado Ordenado (Apellido asc, Nombre asc) ---");
        int impresosOrden = 0;
        for (Contacto c : agenda.listarContactosOrdenadosPorApellidoNombre()) {
            if (impresosOrden >= 8) {
                break;
            }
            System.out.println(" > " + c.toString());
            impresosOrden++;
        }

        // 4. Filtrado Avanzado con Composición de Filtrators
        System.out.println("\n--- 4. Filtrado con Lógica Combinada ---");

        // Aplicamos el decorador de filtrado sobre el motor de la agenda (que ya es
        // indexable)
        FiltrableDecorador<Contacto> filtrable = new FiltrableDecorador<>(motorBase);

        Filtrator<Contacto> apellidoPerez = new Filtrator<Contacto>() {
            @Override
            public boolean cumple(Contacto c) {
                return c.formatear("{apellido}").equals("Perez");
            }
        };

        Filtrator<Contacto> nacidoAntesDe1990 = new Filtrator<Contacto>() {
            @Override
            public boolean cumple(Contacto c) {
                return c.formatear("{nacimiento}").endsWith("1985") ||
                        c.formatear("{nacimiento}").endsWith("1988");
            }
        };

        // Composición: (Apellido Perez) AND (Nacido en 1985 o 1988)
        Filtrator<Contacto> criterioCombinado = new AndFiltrator<>(apellidoPerez,
                nacidoAntesDe1990);

        System.out.println("Buscando contactos con Apellido 'Perez' " +
                "AND (Nacidos en 1985 o 1988):");
        int impresosFiltro = 0;
        for (Contacto c : filtrable.filtrar(criterioCombinado)) {
            if (impresosFiltro >= 8) {
                break;
            }
            System.out.println(" [F] " + c.toString());
            impresosFiltro++;
        }

        // Ejemplo de NOT
        System.out.println("\nContactos que NO se apellidan Perez:");
        int impresosNoPerez = 0;
        for (Contacto c : filtrable.filtrar(new NotFiltrator<>(apellidoPerez))) {
            if (impresosNoPerez >= 8) {
                break;
            }
            System.out.println(" [!] " + c.toString());
            impresosNoPerez++;
        }

        // Ejemplo de uso del nuevo FiltroBuilder interno (sin getters)
        System.out.println("\n--- 4b. Filtrado con Builder Interno (sin getters) ---");
        Filtrator<Contacto> filtroInterno = Contacto.nuevoFiltro()
                .nombreIgual("Juan")
                .apellidoIgual("Perez")
                .nacidoAntesDe(LocalDate.of(1995, 1, 1))
                .build();

        System.out.println("Buscando 'Juan Perez' nacidos antes de 1995:");
        for (Contacto c : filtrable.filtrar(filtroInterno)) {
            System.out.println(" [B] " + c.toString());
        }

        // 5. Estructura Jerárquica Compleja (Pattern Composite)
        System.out.println("\n--- 4. Organización Jerárquica (Composite) ---");

        // Nivel 3: Subgrupos muy específicos
        Grupo amigosSecundario = new Grupo("Amigos del Secundario");
        amigosSecundario.agregarMiembro(juan);

        Grupo amigosFacultad = new Grupo("Amigos de la Facultad");
        amigosFacultad.agregarMiembro(ana);

        // Nivel 2: Grupos intermedios
        Grupo circuloSocial = new Grupo("Círculo Social");
        circuloSocial.agregarMiembro(amigosSecundario);
        circuloSocial.agregarMiembro(amigosFacultad);

        Grupo trabajo = new Grupo("Entorno Laboral");
        trabajo.agregarMiembro(beatriz);

        // Nivel 1: Grupo raíz de la jerarquía
        Grupo contactosOrganizados = new Grupo("Jerarquía de Contactos");
        contactosOrganizados.agregarMiembro(circuloSocial);
        contactosOrganizados.agregarMiembro(trabajo);
        contactosOrganizados.agregarMiembro(carlos); // Miembro directo (hoja)

        System.out.println("Estructura creada:");
        System.out.println(" - " + contactosOrganizados.obtenerNombre() + " (Raíz)");
        System.out.println("    |-- " + circuloSocial.obtenerNombre());
        System.out.println("    |    |-- " + amigosSecundario.obtenerNombre());
        System.out.println("    |    |-- " + amigosFacultad.obtenerNombre());
        System.out.println("    |-- " + trabajo.obtenerNombre());
        System.out.println("    |-- " + carlos.obtenerNombre() + " (Hoja)");

        System.out.println("\nValidación Recursiva:");
        System.out.println(" > Total en 'Jerarquía de Contactos': " +
                contactosOrganizados.cantidadTotal());
        System.out.println(" > Total en 'Círculo Social': " +
                circuloSocial.cantidadTotal());

        System.out.println("\nBúsqueda Transparente:");
        System.out.println(" ¿Está Juan (Secundario) en la raíz? " +
                (contactosOrganizados.contiene(juan) ? "Sí" : "No"));
        System.out.println(" ¿Está Beatriz (Trabajo) en Círculo Social? " +
                (circuloSocial.contiene(beatriz) ? "Sí" : "No"));
        System.out.println(" ¿Está Carlos (Hoja directa) en la raíz? " +
                (contactosOrganizados.contiene(carlos) ? "Sí" : "No"));

        // 6. Patrón Strategy
        System.out.println("\n--- 5. Búsqueda por Estrategia (Pattern Strategy) ---");
        BusquedaStrategy estrategiaEmail = new BusquedaEmailStrategy();
        System.out.println("Buscando 'ana@test.com' usando BusquedaEmailStrategy:");
        for (Contacto c : agenda.buscar("ana@test.com", estrategiaEmail)) {
            System.out.println(" [S] " + c.toString());
        }

        System.out.println("\n==================================================");
        System.out.println("      FIN DE LA DEMOSTRACIÓN                      ");
        System.out.println("==================================================");
    }

    private static final class ContactoCodec implements ElementoCodec<Contacto> {

        @Override
        public void escribir(Contacto valor, DataOutput out) throws IOException {
            out.writeUTF(valor.formatear(
                    "{nombre}" + SEPARADOR_CODEC +
                            "{apellido}" + SEPARADOR_CODEC +
                            "{email}" + SEPARADOR_CODEC +
                            "{nacimiento}"
            ));
        }

        @Override
        public Contacto leer(DataInput in) throws IOException {
            String serializado = in.readUTF();
            String[] partes = serializado.split(SEPARADOR_CODEC, -1);
            if (partes.length != 4) {
                throw new IOException("Formato de Contacto inválido.");
            }
            try {
                LocalDate nacimiento = LocalDate.parse(partes[3], FORMATO_FECHA);
                return new Contacto(partes[0], partes[1], partes[2], nacimiento);
            } catch (DateTimeParseException e) {
                throw new IOException("Fecha de nacimiento inválida.", e);
            }
        }
    }
}
