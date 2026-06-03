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

    ///  Comparación natural por email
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


    //TODO: Crear los otros comparators por los demás campos
    public static Comparator<Contacto> porEmail() {
        return new Comparator<Contacto>() {
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.email.compareTo(o2.email);
            }
        };
    }

    //TODO: Crear los otros filtrators por los demás campos.

    public Filtrator<Contacto> porEmail(String email) {
        return new Filtrator<Contacto>() {
            @Override
            public boolean cumple(Contacto elemento) {
                return elemento.email.equals(email);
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
