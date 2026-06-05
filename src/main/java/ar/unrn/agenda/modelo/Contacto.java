package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.DatoInvalidoException;
import ar.unrn.agenda.patrones.visitor.AgendaVisitor;
import ar.unrn.secuencias.filtrators.ComparableFiltrator;
import ar.unrn.secuencias.filtrators.FiltratorBuilder;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.memento.ElementoCodec;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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

    /**
     * Constructor simplificado que utiliza la fecha actual como último contacto.
     *
     * @param elNombre    nombre del contacto
     * @param elApellido  apellido del contacto
     * @param suEmail     correo electrónico único
     * @param cuandoNacio fecha de nacimiento
     */
    public Contacto(String elNombre, String elApellido, String suEmail,
                    LocalDate cuandoNacio) {
        this(elNombre, elApellido, suEmail, cuandoNacio,
                LocalDate.now(ZoneId.systemDefault()));
    }

    /**
     * Builder especializado para construir criterios de filtrado sobre Contactos.
     *
     * <p>Esta clase extiende {@link FiltratorBuilder} para reutilizar la lógica
     * de composición lógica. Al ser una clase interna, tiene acceso directo a los campos
     * {@code private} de {@code Contacto}, definiendo los criterios de comparación
     * directamente.</p>
     */
    public static class FiltroBuilder extends FiltratorBuilder<Contacto> {

        /**
         * Crea una nueva instancia de FiltroBuilder.
         */
        private FiltroBuilder() {
            super();
        }

        /**
         * Filtra contactos cuyo nombre coincide exactamente.
         *
         * @param nombre El nombre a buscar.
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder nombreIgual(final String nombre) {
            final Filtrator<String> validador = ComparableFiltrator.igualA(nombre);
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return validador.cumple(c.nombre);
                }
                @Override
                public String toString() {
                    return "nombre " + validador.toString();
                }
            });
        }

        /**
         * Filtra contactos cuyo nombre contiene la cadena especificada.
         *
         * @param cadena La cadena a buscar (case-insensitive).
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder nombreContiene(final String cadena) {
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return c.nombre.toLowerCase(Locale.ROOT).
                            contains(cadena.toLowerCase(Locale.ROOT));
                }
                @Override
                public String toString() {
                    return "nombre contiene '" + cadena + "'";
                }
            });
        }

        /**
         * Filtra contactos cuyo apellido coincide exactamente.
         *
         * @param apellido El apellido a buscar.
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder apellidoIgual(final String apellido) {
            final Filtrator<String> validador = ComparableFiltrator.igualA(apellido);
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return validador.cumple(c.apellido);
                }
                @Override
                public String toString() {
                    return "apellido " + validador.toString();
                }
            });
        }

        /**
         * Filtra contactos cuyo apellido contiene la cadena especificada.
         *
         * @param cadena La cadena a buscar (case-insensitive).
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder apellidoContiene(final String cadena) {
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return c.apellido.toLowerCase(Locale.ROOT).
                            contains(cadena.toLowerCase(Locale.ROOT));
                }
                @Override
                public String toString() {
                    return "apellido contiene '" + cadena + "'";
                }
            });
        }

        /**
         * Filtra contactos cuyo email coincide exactamente.
         *
         * @param email El email a buscar.
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder emailIgual(final String email) {
            final Filtrator<String> validador = ComparableFiltrator.igualA(email);
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return validador.cumple(c.email);
                }
                @Override
                public String toString() {
                    return "email " + validador.toString();
                }
            });
        }

        /**
         * Filtra contactos nacidos en la fecha especificada.
         *
         * @param fecha La fecha de nacimiento exacta.
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder nacidoEn(final LocalDate fecha) {
            final Filtrator<LocalDate> validador = ComparableFiltrator.igualA(fecha);
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return validador.cumple(c.fechaNacimiento);
                }
                @Override
                public String toString() {
                    return "fechaNacimiento " + validador.toString();
                }
            });
        }

        /**
         * Filtra contactos nacidos antes de la fecha especificada.
         *
         * @param fecha El límite superior exclusivo.
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder nacidoAntesDe(final LocalDate fecha) {
            final Filtrator<LocalDate> validador = ComparableFiltrator.menorQue(fecha);
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return validador.cumple(c.fechaNacimiento);
                }
                @Override
                public String toString() {
                    return "fechaNacimiento " + validador.toString();
                }
            });
        }

        /**
         * Filtra contactos nacidos después de la fecha especificada.
         *
         * @param fecha El límite inferior exclusivo.
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder nacidoDespuesDe(final LocalDate fecha) {
            final Filtrator<LocalDate> validador = ComparableFiltrator.mayorQue(fecha);
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return validador.cumple(c.fechaNacimiento);
                }
                @Override
                public String toString() {
                    return "fechaNacimiento " + validador.toString();
                }
            });
        }

        /**
         * Filtra contactos cuya fecha de último contacto coincide exactamente.
         *
         * @param fecha La fecha de último contacto exacta.
         *
         * @return Esta instancia del builder.
         */
        public FiltroBuilder ultimoContactoEn(final LocalDate fecha) {
            final Filtrator<LocalDate> validador = ComparableFiltrator.igualA(fecha);
            return and(new Filtrator<Contacto>() {
                @Override
                public boolean cumple(Contacto c) {
                    return validador.cumple(c.fechaUltimoContacto);
                }
                @Override
                public String toString() {
                    return "fechaUltimoContacto " + validador.toString();
                }
            });
        }


        /**
         * Combina el criterio actual con otro mediante un AND lógico.
         * <p>Es necesario sobrescribir este método (usando covarianza de tipos de retorno)
         * para que devuelva {@code FiltroBuilder} en lugar de {@code FiltratorBuilder<Contacto>}.
         * Esto permite mantener la fluidez de la API, posibilitando el encadenamiento de 
         * métodos específicos de esta subclase (ej. {@code and(...).nombreIgual(...)}).</p>
         *
         * @param otro El filtro a combinar.
         * @return Esta instancia del builder.
         */
        @Override
        public FiltroBuilder and(Filtrator<Contacto> otro) {
            super.and(otro);
            return this;
        }

        /**
         * Combina el criterio actual con otro mediante un OR lógico.
         * <p>Es necesario sobrescribir este método (usando covarianza de tipos de retorno)
         * para que devuelva {@code FiltroBuilder} en lugar de {@code FiltratorBuilder<Contacto>}.
         * Esto permite mantener la fluidez de la API y seguir encadenando métodos específicos.</p>
         *
         * @param otro El filtro a combinar.
         * @return Esta instancia del builder.
         */
        @Override
        public FiltroBuilder or(Filtrator<Contacto> otro) {
            super.or(otro);
            return this;
        }

        /**
         * Niega el criterio acumulado hasta el momento.
         * <p>Es necesario sobrescribir este método (usando covarianza de tipos de retorno)
         * para que devuelva {@code FiltroBuilder} en lugar de {@code FiltratorBuilder<Contacto>}.
         * Esto permite mantener la fluidez de la API y seguir encadenando métodos específicos.</p>
         *
         * @return Esta instancia del builder.
         */
        @Override
        public FiltroBuilder not() {
            super.not();
            return this;
        }
    }

    /**
     * Crea un nuevo {@link FiltroBuilder} para realizar búsquedas avanzadas
     * sobre contactos de forma fluida.
     *
     * @return Una nueva instancia de FiltroBuilder.
     */
    public static FiltroBuilder nuevoFiltro() {
        return new FiltroBuilder();
    }

    /**
     * Provee un codificador/decodificador (Codec) para objetos de tipo Contacto
     * implementado como una clase anónima interna. Esto simplifica la extracción
     * de los atributos privados del contacto durante la serialización.
     *
     * @return una instancia de {@link ElementoCodec} configurada para Contacto.
     */
    public static ElementoCodec<Contacto> codec() {
        return new ElementoCodec<Contacto>() {
            private static final String SEPARADOR_CODEC = "::";
            private static final DateTimeFormatter FORMATO_FECHA =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy");

            @Override
            public void escribir(Contacto valor, DataOutput out) throws IOException {
                if (valor == null) {
                    throw new IOException("No se puede serializar un contacto nulo.");
                }
                out.writeUTF(
                        valor.nombre + SEPARADOR_CODEC +
                        valor.apellido + SEPARADOR_CODEC +
                        valor.email + SEPARADOR_CODEC +
                        valor.fechaNacimiento.format(FORMATO_FECHA)
                );
            }

            @Override
            public Contacto leer(DataInput in) throws IOException {
                String serializado = in.readUTF();
                String[] partes = serializado.split(SEPARADOR_CODEC, -1);

                if (partes.length < 4) {
                    throw new IOException("Formato de contacto inválido en disco: " + serializado);
                }

                try {
                    LocalDate nac = LocalDate.parse(partes[3], FORMATO_FECHA);
                    return new Contacto(partes[0], partes[1], partes[2], nac, LocalDate.now(ZoneId.systemDefault()));
                } catch (DateTimeParseException e) {
                    throw new IOException("Error al parsear fecha de contacto: " + partes[3], e);
                }
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por email en orden natural.
     *
     * @return un Comparator que ordena por email ascendentemente.
     */
    public static Comparator<Contacto> ordenPorEmail() {
        return new Comparator<Contacto>() {
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.email.compareTo(o2.email);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por nombre.
     *
     * @return un Comparator que ordena por nombre ascendentemente.
     */
    public static Comparator<Contacto> ordenPorNombre() {
        return new Comparator<Contacto>() {
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.nombre.compareTo(o2.nombre);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por apellido.
     *
     * @return un Comparator que ordena por apellido ascendentemente.
     */
    public static Comparator<Contacto> ordenPorApellido() {
        return new Comparator<Contacto>() {
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.apellido.compareTo(o2.apellido);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por fecha de nacimiento.
     *
     * @return un Comparator que ordena por fecha de nacimiento ascendentemente.
     */
    public static Comparator<Contacto> ordenPorFechaNacimiento() {
        return new Comparator<Contacto>() {
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.fechaNacimiento.compareTo(o2.fechaNacimiento);
            }
        };
    }

    /**
     * Crea un comparador que ordena contactos por fecha de último contacto.
     *
     * @return un Comparator que ordena por fecha de último contacto ascendentemente.
     */
    public static Comparator<Contacto> ordenPorFechaUltimoContacto() {
        return new Comparator<Contacto>() {
            @Override
            public int compare(Contacto o1, Contacto o2) {
                return o1.fechaUltimoContacto.compareTo(o2.fechaUltimoContacto);
            }
        };
    }

    /**
     * Fábrica para propósitos de pruebas.
     *
     * @return un contacto con datos aleatorios.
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
     * Formatea los datos del contacto según una plantilla especificada.
     *
     * @param formato La plantilla con placeholders (ej: "{nombre}").
     *
     * @return La cadena formateada.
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
     * @param otro El contacto a comparar.
     *
     * @return Un entero negativo, cero o positivo según el orden lexicográfico.
     */
    @Override
    public int compareTo(Contacto otro) {
        return this.email.compareTo(otro.email);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int cantidadTotal() {
        return 1;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean contiene(Contacto contacto) {
        return this.equals(contacto);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String obtenerNombre() {
        return this.nombre + " " + this.apellido;
    }

    /**
     * Acepta la visita de un objeto para realizar operaciones externas.
     *
     * @param visitor el objeto que visita este contacto.
     */
    public void aceptar(AgendaVisitor visitor) {
        visitor.visitarContacto(this);
    }
}
