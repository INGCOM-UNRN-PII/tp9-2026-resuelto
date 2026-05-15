package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.DatoInvalidoException;
import java.time.LocalDate;
import java.util.Objects;
import java.time.format.DateTimeFormatter;

/**
 * Representa un contacto inmutable e individual en la agenda.
 */
public class Contacto implements ComponenteContacto, Comparable<Contacto> {
    private final String nombre;
    private final String apellido;
    private final String email;
    private final LocalDate fechaNacimiento;
    private final LocalDate fechaUltimoContacto;

    /**
     * Construye un nuevo contacto validando los datos.
     * @param nombre nombre del contacto
     * @param apellido apellido del contacto
     * @param email correo electrónico único
     * @param fechaNacimiento fecha de nacimiento
     * @param fechaUltimoContacto fecha del último contacto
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

    /**
     * Verifica si el contacto tiene un email específico.
     * @param emailBuscado email a verificar
     * @return verdadero si coincide
     */
    public boolean tieneEmail(String emailBuscado) {
        return this.email.equals(emailBuscado);
    }
    
    /**
     * Verifica si el contacto tiene un nombre específico.
     * @param nombreBuscado nombre a verificar
     * @return verdadero si coincide
     */
    public boolean tieneNombre(String nombreBuscado) {
        return this.nombre.equals(nombreBuscado);
    }
    
    /**
     * Verifica si el nombre o apellido contienen un texto parcial.
     * @param texto el texto a buscar
     * @return verdadero si está contenido
     */
    public boolean contieneNombre(String texto) {
        return this.nombre.contains(texto) || this.apellido.contains(texto);
    }
    
    /**
     * Retorna el email del contacto.
     * @return el email
     */
    public String obtenerEmail() {
        return this.email;
    }
    
    /**
     * Retorna el nombre del contacto.
     * @return el nombre
     */
    public String obtenerNombre() {
        return this.nombre;
    }
    
    /**
     * Retorna el apellido del contacto.
     * @return el apellido
     */
    public String obtenerApellido() {
        return this.apellido;
    }
    
    /**
     * Retorna la fecha de nacimiento.
     * @return la fecha de nacimiento
     */
    public LocalDate obtenerFechaNacimiento() {
        return this.fechaNacimiento;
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
     * @param formato plantilla con placeholders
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

    @Override
    public int compareTo(Contacto otro) {
        return this.email.compareTo(otro.email);
    }

    @Override
    public int cantidadTotal() {
        return 1;
    }

    @Override
    public boolean contiene(Contacto contacto) {
        return this.equals(contacto);
    }

    /**
     * Fábrica para propósitos de pruebas.
     * @return un contacto con datos aleatorios
     */
    public static Contacto crearAleatorio() {
        return new Contacto(
            "Prueba" + System.nanoTime(),
            "Aleatoria",
            "test" + System.nanoTime() + "@test.com",
            LocalDate.of(1990, 1, 1),
            LocalDate.now()
        );
    }
}
