package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.DatoInvalidoException;
import ar.unrn.agenda.patrones.visitor.AgendaVisitor;
import ar.unrn.secuencias.filtrators.FiltratorBuilder;
import ar.unrn.secuencias.interfaces.Filtrator;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;

/**
 * Representa un contacto inmutable e individual en la agenda. Tomando el email como
 * campo principal para la identidad y ordenamiento.
 */
public class Contacto implements ContactoComposite, Comparable<Contacto> {

    /// El nombre como está en el DNI.
    private final String nombre;
    /// El apellido como está en el DNI.
    private final String apellido;
    /// El email que es utilizado como 'clave primaria'
    private final String email;
    // Cuando nació
    private final LocalDate fechaNacimiento;
    // Cuando fue el último contacto
    private final LocalDate fechaUltimoContacto;

    /**
     * Construye un nuevo contacto validando los datos.
     *
     * @param elNombre       nombre del contacto
     * @param elApellido     apellido del contacto
     * @param suEmail        correo electrónico único
     * @param cuandoNacio    fecha de nacimiento
     * @param ultimoContacto fecha del último contacto
     *
     * @throws DatoInvalidoException si algún dato es inválido
     */
    public Contacto(String elNombre, String elApellido, String suEmail,
                    LocalDate cuandoNacio, LocalDate ultimoContacto) {
        if (elNombre == null || elNombre.isEmpty()) {
            throw new DatoInvalidoException("El nombre no puede estar vacío");
        }
        if (elApellido == null || elApellido.isEmpty()) {
            throw new DatoInvalidoException("El apellido no puede estar vacío");
        }
        if (suEmail == null || !suEmail.contains("@")) {
            throw new DatoInvalidoException("El email es inválido");
        }
        if (cuandoNacio == null) {
            throw new DatoInvalidoException("La fecha de nacimiento no puede ser nula");
        }
        if (ultimoContacto == null) {
            throw new DatoInvalidoException("La fecha de último contacto no puede ser " +
                    "nula");
        }
        this.nombre = elNombre;
        this.apellido = elApellido;
        this.email = suEmail;
        this.fechaNacimiento = cuandoNacio;
        this.fechaUltimoContacto = ultimoContacto;
    }

    public Contacto(String elNombre, String elApellido, String suEmail,
                    LocalDate cuandoNacio) {
        this(elNombre, elApellido, suEmail, cuandoNacio,
                LocalDate.now(ZoneId.systemDefault()));
    }

    /**
     * Builder especializado para construir criterios de filtrado sobre Contactos
     * accediendo directamente a sus campos privados.
     */
    public static class FiltroBuilder {
        private Filtrator<Contacto> actual;

        private FiltroBuilder and(Filtrator<Contacto> nuevo) {
            if (actual == null) {
                actual = nuevo;
            } else {
                actual = new ar.unrn.secuencias.filtrators.AndFiltrator<>(actual, nuevo);
            }
            return this;
        }

        public FiltroBuilder nombreIgual(String nombre) {
            return and(c -> c.nombre.equals(nombre));
        }

        public FiltroBuilder apellidoIgual(String apellido) {
            return and(c -> c.apellido.equals(apellido));
        }

        public FiltroBuilder emailIgual(String email) {
            return and(c -> c.email.equals(email));
        }

        public FiltroBuilder nacidoAntesDe(LocalDate fecha) {
            return and(c -> c.fechaNacimiento.isBefore(fecha));
        }

        public FiltroBuilder nacidoDespuesDe(LocalDate fecha) {
            return and(c -> c.fechaNacimiento.isAfter(fecha));
        }

        public FiltroBuilder o(Filtrator<Contacto> otro) {
            if (actual != null) {
                actual = new ar.unrn.secuencias.filtrators.OrFiltrator<>(actual, otro);
            }
            return this;
        }

        public Filtrator<Contacto> build() {
            return actual != null ? actual : c -> true;
        }
    }

    /**
     * Retorna un nuevo builder específico para Contacto.
     *
     * @return Una instancia de FiltroBuilder.
     */
    public static FiltroBuilder nuevoFiltro() {
        return new FiltroBuilder();
    }

    /**
     * Retorna un builder para construir criterios de filtrado sobre Contactos.
     *
     * @return Un FiltratorBuilder para Contacto.
     */
    public static FiltratorBuilder<Contacto> filtrar() {
        return FiltratorBuilder.create();
    }

    /**
     * Crea un comparador que ordena contactos por email en orden natural.
     *
     * <p>Utiliza comparación lexicográfica de las direcciones de email.</p>
     *
     * @return un Comparator que ordena por email ascendentemente.
     */
    public static Comparator<Contacto> ordenPorEmail() {
        return new Comparator<Contacto>() {
            /**
             * Compara dos contactos por email.
             *
             * @param o1 primer contacto.
             * @param o2 segundo contacto.
             * @return el resultado de comparar lexicográficamente los emails.
             */
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.email.compareTo(o2.email);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por nombre.
     *
     * <p>Utiliza comparación lexicográfica del nombre de pila.</p>
     *
     * @return un Comparator que ordena por nombre ascendentemente.
     */
    public static Comparator<Contacto> ordenPorNombre() {
        return new Comparator<Contacto>() {
            /**
             * Compara dos contactos por nombre.
             *
             * @param o1 primer contacto.
             * @param o2 segundo contacto.
             * @return el resultado de comparar lexicográficamente los nombres.
             */
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.nombre.compareTo(o2.nombre);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por apellido.
     *
     * <p>Utiliza comparación lexicográfica del apellido.</p>
     *
     * @return un Comparator que ordena por apellido ascendentemente.
     */
    public static Comparator<Contacto> ordenPorApellido() {
        return new Comparator<Contacto>() {
            /**
             * Compara dos contactos por apellido.
             *
             * @param o1 primer contacto.
             * @param o2 segundo contacto.
             * @return el resultado de comparar lexicográficamente los apellidos.
             */
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.apellido.compareTo(o2.apellido);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por fecha de nacimiento.
     *
     * <p>Utiliza comparación cronológica de fechas, de más antigua a más reciente.</p>
     *
     * @return un Comparator que ordena por fecha de nacimiento ascendentemente.
     */
    public static Comparator<Contacto> ordenPorFechaNacimiento() {
        return new Comparator<Contacto>() {
            /**
             * Compara dos contactos por fecha de nacimiento.
             *
             * @param o1 primer contacto.
             * @param o2 segundo contacto.
             * @return el resultado de comparar cronológicamente las fechas de
             * nacimiento.
             */
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.fechaNacimiento.compareTo(o2.fechaNacimiento);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por fecha de último contacto.
     *
     * <p>Utiliza comparación cronológica de fechas, de más antigua a más reciente.</p>
     *
     * @return un Comparator que ordena por fecha de último contacto ascendentemente.
     */
    public static Comparator<Contacto> ordenPorFechaUltimoContacto() {
        return new Comparator<Contacto>() {
            /**
             * Compara dos contactos por fecha de último contacto.
             *
             * @param o1 primer contacto.
             * @param o2 segundo contacto.
             * @return el resultado de comparar cronológicamente las fechas de último
             * contacto.
             */
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.fechaUltimoContacto.compareTo(o2.fechaUltimoContacto);
            }
        };
    }

    /**
     * Crea un filtrator que selecciona contactos cuyo email coincide exactamente.
     *
     * @param email el email a buscar.
     *
     * @return un Filtrator que retorna true para contactos con este email exacto.
     */
    public static Filtrator<Contacto> filtroPorEmail(String email) {
        return filtrar().igual(c -> c.email, email).build();
    }

    /**
     * Crea un filtrator que selecciona contactos cuyo nombre contiene la cadena
     * indicada.
     *
     * <p>La búsqueda no distingue entre mayúsculas y minúsculas.</p>
     *
     * @param nombre la cadena a buscar dentro del nombre.
     *
     * @return un Filtrator que retorna true para contactos cuyo nombre contiene la
     * cadena.
     */
    public static Filtrator<Contacto> filtroPorNombre(String nombre) {
        return new Filtrator<Contacto>() {
            /**
             * Verifica si el nombre del contacto contiene la cadena de búsqueda.
             *
             * @param elemento el contacto a evaluar.
             * @return true si el nombre contiene la cadena (sin distinción de
             * mayúsculas).
             */
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.nombre.toLowerCase(Locale.ROOT).
                        contains(nombre.toLowerCase(Locale.ROOT));
            }
        };
    }

    /**
     * Fábrica para propósitos de pruebas.
     *
     * @return un contacto con datos aleatorios
     */
    public static Contacto crearAleatorio() {
        return new Contacto(
                "Prueba" + System.nanoTime(),
                "Aleatoria" + System.nanoTime(),
                "test" + System.nanoTime() + "@test.com",
                LocalDate.of(1990, 1, 1),
                LocalDate.now(ZoneId.systemDefault())
        );
    }

    @Override
    public boolean equals(Object obj) {
        boolean esIgual = false;
        if (obj instanceof Contacto otro) {
            esIgual = this.email.equals(otro.email);
        }
        return esIgual;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.email);
    }

    @Override
    public String toString() {
        return this.nombre + " " + this.apellido + " <" + this.email + ">";
    }

    /**
     * Formatea los datos del contacto según una plantilla.
     *
     * @param formato plantilla con placeholders
     *
     * @return la cadena formateada
     */
    public String formatear(String formato) {
        String resultado = formato;
        resultado = resultado.replace("{nombre}", this.nombre);
        resultado = resultado.replace("{apellido}", this.apellido);
        resultado = resultado.replace("{email}", this.email);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        resultado = resultado.replace("{nacimiento}",
                this.fechaNacimiento.format(formatter));
        return resultado;
    }

    /**
     * Compara este contacto con otro utilizando el email como clave natural.
     *
     * <p>La comparación se realiza lexicográficamente sobre los valores de email.
     * Esta es la comparación natural de Contacto.</p>
     *
     * @param otro el contacto a comparar.
     *
     * @return negativo si este email es menor, cero si son iguales, positivo si es
     * mayor.
     */
    @Override
    public int compareTo(Contacto otro) {
        return this.email.compareTo(otro.email);
    }

    /**
     * Caso trivial del composite de Contacto/Grupo.
     */
    @Override
    public int cantidadTotal() {
        return 1;
    }

    /**
     * Caso trivial del composite de Contacto/Grupo.
     */
    @Override
    public boolean contiene(Contacto contacto) {
        return this.equals(contacto);
    }

    /**
     * Crea un filtrator que selecciona contactos cuyo apellido contiene la cadena
     * indicada.
     *
     * <p>La búsqueda no distingue entre mayúsculas y minúsculas.</p>
     *
     * @param unApellido a hacer coincidir.
     *
     * @return un Filtrator que retorna true para contactos cuyo apellido contiene la
     * cadena.
     */
    public Filtrator<Contacto> filtroPorApellido(String unApellido) {
        return new Filtrator<Contacto>() {
            /**
             * Verifica si el apellido del contacto contiene la cadena de búsqueda.
             *
             * @param elemento el contacto a evaluar.
             * @return true si el apellido contiene la cadena (sin distinción de
             * mayúsculas).
             */
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.apellido.toLowerCase(Locale.ROOT).
                        contains(unApellido.toLowerCase(Locale.ROOT));
            }
        };
    }

    /**
     * Crea un filtrator que selecciona contactos nacidos en la fecha especificada.
     *
     * @param fecha la fecha de nacimiento a buscar.
     *
     * @return un Filtrator que retorna true para contactos nacidos en esta fecha.
     */
    public Filtrator<Contacto> filtroPorFechaNacimiento(LocalDate fecha) {
        return filtrar().igual(c -> c.fechaNacimiento, fecha).build();
    }

    /**
     * Crea un filtrator que selecciona contactos con la fecha de último contacto
     * especificada.
     *
     * @param fecha la fecha de último contacto a buscar.
     *
     * @return un Filtrator que retorna true para contactos con este último contacto.
     */
    public Filtrator<Contacto> filtroPorFechaUltimoContacto(LocalDate fecha) {
        return filtrar().igual(c -> c.fechaUltimoContacto, fecha).build();
    }

    @Override
    public String obtenerNombre() {
        return this.nombre + " " + this.apellido;
    }

    /**
     * Acepta la visita de un objeto para realizar operaciones externas. Implementa el
     * patrón Visitor.
     *
     * @param visitor el objeto que visita este contacto.
     */
    public void aceptar(AgendaVisitor visitor) {
        visitor.visitarContacto(this);
    }
}
