package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.DatoInvalidoException;
import ar.unrn.secuencias.interfaces.Filtrator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Objects;

/**
 * Representa un contacto inmutable e individual en la agenda.
 * Tomando el email como campo principal para la identidad y ordenamiento.
 */
public class Contacto implements ContactoComposite, Comparable<Contacto> {

    private final String nombre;
    private final String apellido;
    private final String email;
    private final LocalDate fechaNacimiento;
    private final LocalDate fechaUltimoContacto;

    /**
     * Construye un nuevo contacto validando los datos.
     *
     * @param nombre              nombre del contacto
     * @param apellido            apellido del contacto
     * @param email               correo electrónico único
     * @param fechaNacimiento     fecha de nacimiento
     * @param fechaUltimoContacto fecha del último contacto
     *
     * @throws DatoInvalidoException si algún dato es inválido
     */
    public Contacto(String nombre, String apellido, String email, LocalDate fechaNacimiento, LocalDate fechaUltimoContacto) {
        if (nombre == null || nombre.isEmpty()) {
            throw new DatoInvalidoException("El nombre no puede estar vacío");
        }
        if (apellido == null || apellido.isEmpty()) {
            throw new DatoInvalidoException("El apellido no puede estar vacío");
        }
        if (email == null || !email.contains("@")) {
            throw new DatoInvalidoException("El email es inválido");
        }
        if (fechaNacimiento == null) {
            throw new DatoInvalidoException("La fecha de nacimiento no puede ser nula");
        }
        if (fechaUltimoContacto == null) {
            throw new DatoInvalidoException("La fecha de último contacto no puede ser nula");
        }
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaUltimoContacto = fechaUltimoContacto;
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
        resultado = resultado.replace("{nacimiento}", this.fechaNacimiento.format(formatter));
        return resultado;
    }

    public String obtenerEmail() {
        return this.email;
    }

    /**
     * Retorna el nombre del contacto.
     *
     * @return el nombre del contacto.
     */
    public String obtenerNombre() {
        return this.nombre;
    }

    /**
     * Retorna el apellido del contacto.
     *
     * @return el apellido del contacto.
     */
    public String obtenerApellido() {
        return this.apellido;
    }

    /**
     * Retorna la fecha de nacimiento del contacto.
     *
     * @return la fecha de nacimiento.
     */
    public LocalDate obtenerFechaNacimiento() {
        return this.fechaNacimiento;
    }

    /**
     * Retorna la fecha del último contacto.
     *
     * @return la fecha del último contacto registrado.
     */
    public LocalDate obtenerFechaUltimoContacto() {
        return this.fechaUltimoContacto;
    }

    /**
     * Compara este contacto con otro utilizando el email como clave natural.
     *
     * <p>La comparación se realiza lexicográficamente sobre los valores de email.
     * Esta es la comparación natural de Contacto.</p>
     *
     * @param otro el contacto a comparar.
     * @return negativo si este email es menor, cero si son iguales, positivo si es mayor.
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
     * Crea un comparador que ordena contactos por email en orden natural.
     *
     * <p>Utiliza comparación lexicográfica de las direcciones de email.</p>
     *
     * @return un Comparator que ordena por email ascendentemente.
     */
    public static Comparator<Contacto> porEmail() {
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
    public static Comparator<Contacto> porNombre() {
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
    public static Comparator<Contacto> porApellido() {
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
    public static Comparator<Contacto> porFechaNacimiento() {
        return new Comparator<Contacto>() {
            /**
             * Compara dos contactos por fecha de nacimiento.
             *
             * @param o1 primer contacto.
             * @param o2 segundo contacto.
             * @return el resultado de comparar cronológicamente las fechas de nacimiento.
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
    public static Comparator<Contacto> porFechaUltimoContacto() {
        return new Comparator<Contacto>() {
            /**
             * Compara dos contactos por fecha de último contacto.
             *
             * @param o1 primer contacto.
             * @param o2 segundo contacto.
             * @return el resultado de comparar cronológicamente las fechas de último contacto.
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
     * @return un Filtrator que retorna true para contactos con este email exacto.
     */
    public Filtrator<Contacto> porEmail(String email) {
        return new Filtrator<Contacto>() {
            /**
             * Verifica si el contacto tiene el email especificado.
             *
             * @param elemento el contacto a evaluar.
             * @return true si el email del contacto coincide exactamente.
             */
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.email.equals(email);
            }
        };
    }

    /**
     * Crea un filtrator que selecciona contactos cuyo nombre contiene la cadena indicada.
     *
     * <p>La búsqueda no distingue entre mayúsculas y minúsculas.</p>
     *
     * @param nombre la cadena a buscar dentro del nombre.
     * @return un Filtrator que retorna true para contactos cuyo nombre contiene la cadena.
     */
    public Filtrator<Contacto> porNombre(String nombre) {
        return new Filtrator<Contacto>() {
            /**
             * Verifica si el nombre del contacto contiene la cadena de búsqueda.
             *
             * @param elemento el contacto a evaluar.
             * @return true si el nombre contiene la cadena (sin distinción de mayúsculas).
             */
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.nombre.toLowerCase().contains(nombre.toLowerCase());
            }
        };
    }

    /**
     * Crea un filtrator que selecciona contactos cuyo apellido contiene la cadena indicada.
     *
     * <p>La búsqueda no distingue entre mayúsculas y minúsculas.</p>
     *
     * @param apellido la cadena a buscar dentro del apellido.
     * @return un Filtrator que retorna true para contactos cuyo apellido contiene la cadena.
     */
    public Filtrator<Contacto> porApellido(String apellido) {
        return new Filtrator<Contacto>() {
            /**
             * Verifica si el apellido del contacto contiene la cadena de búsqueda.
             *
             * @param elemento el contacto a evaluar.
             * @return true si el apellido contiene la cadena (sin distinción de mayúsculas).
             */
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.apellido.toLowerCase().contains(apellido.toLowerCase());
            }
        };
    }

    /**
     * Crea un filtrator que selecciona contactos nacidos en la fecha especificada.
     *
     * @param fecha la fecha de nacimiento a buscar.
     * @return un Filtrator que retorna true para contactos nacidos en esta fecha.
     */
    public Filtrator<Contacto> porFechaNacimiento(LocalDate fecha) {
        return new Filtrator<Contacto>() {
            /**
             * Verifica si el contacto tiene la fecha de nacimiento especificada.
             *
             * @param elemento el contacto a evaluar.
             * @return true si la fecha de nacimiento del contacto coincide exactamente.
             */
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.fechaNacimiento.equals(fecha);
            }
        };
    }

    /**
     * Crea un filtrator que selecciona contactos con la fecha de último contacto especificada.
     *
     * @param fecha la fecha de último contacto a buscar.
     * @return un Filtrator que retorna true para contactos con este último contacto.
     */
    public Filtrator<Contacto> porFechaUltimoContacto(LocalDate fecha) {
        return new Filtrator<Contacto>() {
            /**
             * Verifica si el contacto tiene la fecha de último contacto especificada.
             *
             * @param elemento el contacto a evaluar.
             * @return true si la fecha de último contacto del contacto coincide exactamente.
             */
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.fechaUltimoContacto.equals(fecha);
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
                LocalDate.now()
        );
    }
}
