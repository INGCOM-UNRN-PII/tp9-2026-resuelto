package ar.unrn;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.modelo.Grupo;
import ar.unrn.secuencias.base.ArregloFiltrable;
import ar.unrn.secuencias.base.ArregloOrdenable;
import ar.unrn.secuencias.base.decorator.BuscableSet;
import ar.unrn.secuencias.filtrators.AndFiltrator;
import ar.unrn.secuencias.filtrators.NotFiltrator;
import ar.unrn.secuencias.filtrators.OrFiltrator;
import ar.unrn.secuencias.interfaces.Filtrator;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Iterator;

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
        System.out.println("==================================================");
        System.out.println("      DEMOSTRACIÓN AVANZADA: AGENDA UNRN          ");
        System.out.println("==================================================\n");

        // 1. Uso de Decoradores: Garantizando unicidad con BuscableSet
        // Configuramos el motor de la agenda con un decorador de conjunto
        ArregloOrdenable<Contacto> motorBase = new ArregloOrdenable<>();
        BuscableSet<Contacto> decoradorSet = new BuscableSet<>(motorBase);
        
        // Inyectamos el motor (que es Ordenable y Buscable) en la agenda
        // Nota: Agenda usa ArregloOrdenable, por lo que pasamos el motorBase
        Agenda agenda = new Agenda(motorBase);
        
        System.out.println("--- 1. Carga de Contactos ---");
        Contacto juan = new Contacto("Juan", "Perez", "juan@test.com", LocalDate.of(1990, 1, 1), LocalDate.now(ZoneId.systemDefault()));
        Contacto ana = new Contacto("Ana", "Gomez", "ana@test.com", LocalDate.of(1992, 5, 5), LocalDate.now(ZoneId.systemDefault()));
        Contacto carlos = new Contacto("Carlos", "Alvarez", "carlos@test.com", LocalDate.of(1985, 3, 10), LocalDate.now(ZoneId.systemDefault()));
        Contacto beatriz = new Contacto("Beatriz", "Perez", "beatriz@test.com", LocalDate.of(1988, 8, 20), LocalDate.now(ZoneId.systemDefault()));
        
        agenda.agregarContacto(juan);
        agenda.agregarContacto(ana);
        agenda.agregarContacto(carlos);
        agenda.agregarContacto(beatriz);
        
        try {
            System.out.println("Intentando agregar un duplicado (juan@test.com)...");
            agenda.agregarContacto(new Contacto("Juan", "Perez", "juan@test.com", LocalDate.now(ZoneId.systemDefault()), LocalDate.now(ZoneId.systemDefault())));
        } catch (Exception e) {
            System.out.println("Bloqueado por validación de Agenda: " + e.getMessage());
        }

        // 2. Ordenamiento Compuesto
        System.out.println("\n--- 2. Listado Ordenado (Apellido asc, Nombre asc) ---");
        for (Contacto c : agenda.listarContactosOrdenadosPorApellidoNombre()) {
            System.out.println(" > " + c.toString());
        }

        // 3. Filtrado Avanzado con Composición de Filtrators
        System.out.println("\n--- 3. Filtrado con Lógica Combinada ---");
        
        // Creamos un motor filtrable a partir de los contactos de la agenda
        ArregloFiltrable<Contacto> filtrable = new ArregloFiltrable<>();
        for (Contacto c : motorBase) { filtrable.agregar(c); }

        Filtrator<Contacto> apellidoPerez = new Filtrator<Contacto>() {
            @Override
            public boolean cumple(Contacto c) {
                return c.formatear("{apellido}").equals("Perez");
            }
        };

        Filtrator<Contacto> nacidoAntesDe1990 = new Filtrator<Contacto>() {
            @Override
            public boolean cumple(Contacto c) {
                return c.formatear("{nacimiento}").endsWith("1985") || c.formatear("{nacimiento}").endsWith("1988");
            }
        };

        // Composición: (Apellido Perez) AND (Nacido en 1985 o 1988)
        Filtrator<Contacto> criterioCombinado = new AndFiltrator<>(apellidoPerez, nacidoAntesDe1990);
        
        System.out.println("Buscando contactos con Apellido 'Perez' AND (Nacidos en 1985 o 1988):");
        Iterator<Contacto> itFiltrado = filtrable.filtrar(criterioCombinado);
        while (itFiltrado.hasNext()) {
            System.out.println(" [F] " + itFiltrado.next().toString());
        }

        // Ejemplo de NOT
        System.out.println("\nContactos que NO se apellidan Perez:");
        Iterator<Contacto> noPerez = filtrable.filtrar(new NotFiltrator<>(apellidoPerez));
        while (noPerez.hasNext()) {
            System.out.println(" [!] " + noPerez.next().toString());
        }

        // 4. Estructura Jerárquica Compleja (Pattern Composite)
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
        System.out.println(" > Total en 'Jerarquía de Contactos': " + contactosOrganizados.cantidadTotal());
        System.out.println(" > Total en 'Círculo Social': " + circuloSocial.cantidadTotal());
        
        System.out.println("\nBúsqueda Transparente:");
        System.out.println(" ¿Está Juan (Secundario) en la raíz? " + (contactosOrganizados.contiene(juan) ? "Sí" : "No"));
        System.out.println(" ¿Está Beatriz (Trabajo) en Círculo Social? " + (circuloSocial.contiene(beatriz) ? "Sí" : "No"));
        System.out.println(" ¿Está Carlos (Hoja directa) en la raíz? " + (contactosOrganizados.contiene(carlos) ? "Sí" : "No"));

        System.out.println("\n==================================================");
        System.out.println("      FIN DE LA DEMOSTRACIÓN                      ");
        System.out.println("==================================================");
    }
}
