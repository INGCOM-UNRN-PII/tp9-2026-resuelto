package ar.unrn.secuencias.memento;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.base.decorator.FiltrableDecorador;
import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Filtrable;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.interfaces.Ordenable;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/**
 * Arreglo genérico que puede guardar y restaurar su estado mediante patrón Memento.
 *
 * <p>La persistencia depende del {@link MementoStorage} inyectado, por lo que puede
 * usarse en memoria, disco o cualquier otro medio implementando el contrato.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public class ArregloPersistente<T> implements
        Expandable<T>,
        Buscable<T>,
        Filtrable<T>,
        Ordenable<T> {

    private final MementoStorage storage;
    private final StateSerializer<Snapshot<T>> serializer;
    private final ArregloDinamico<T> motor;

    /**
     * Crea un arreglo persistente con serialización explícita para el tipo de elemento.
     *
     * @param storage almacenamiento de snapshots.
     * @param codec   codec para serializar y deserializar elementos.
     */
    public ArregloPersistente(MementoStorage storage, ElementoCodec<T> codec) {
        this(storage, new SnapshotSerializer<>(codec));
    }

    /**
     * Crea un arreglo persistente con almacenamiento y serializador configurables.
     *
     * @param storage    almacenamiento de snapshots.
     * @param serializer serializador del estado.
     */
    public ArregloPersistente(MementoStorage storage,
                              StateSerializer<Snapshot<T>> serializer) {
        this.storage = Objects.requireNonNull(storage, "El storage no puede ser null.");
        this.serializer = Objects.requireNonNull(serializer, "El serializer no puede " +
                "ser null.");
        this.motor = new ArregloDinamico<>();
    }

    /**
     * Agrega un elemento al final.
     *
     * @param valor elemento a agregar.
     */
    @Override
    public void agregar(T valor) {
        motor.agregar(valor);
    }

    /**
     * Remueve y retorna un elemento por índice.
     *
     * @param indice posición a remover.
     *
     * @return elemento removido.
     */
    @Override
    public T remover(int indice) {
        return motor.remover(indice);
    }

    /**
     * Obtiene un elemento por índice.
     *
     * @param indice posición a consultar.
     *
     * @return elemento en esa posición.
     */
    @Override
    public T obtener(int indice) {
        return motor.obtener(indice);
    }

    /**
     * Modifica un elemento en una posición válida.
     *
     * @param indice índice a modificar.
     * @param valor  nuevo valor.
     */
    @Override
    public void modificar(int indice, T valor) {
        motor.modificar(indice, valor);
    }

    /**
     * Devuelve el tamaño lógico actual.
     *
     * @return cantidad de elementos.
     */
    @Override
    public int largo() {
        return motor.largo();
    }

    /**
     * Guarda un snapshot actual del arreglo bajo una clave.
     *
     * @param clave identificador del snapshot.
     */
    public void guardarSnapshot(String clave) {
        storage.guardar(clave, serializer.serializar(new Snapshot<>(motor)));
    }

    /**
     * Restaura el arreglo al estado guardado en la clave.
     *
     * @param clave identificador del snapshot.
     */
    public void restaurarSnapshot(String clave) {
        Snapshot<T> restaurado = serializer.deserializar(storage.recuperar(clave));
        while (motor.largo() > 0) {
            motor.remover(0);
        }
        for (T elemento : restaurado.elementos()) {
            motor.agregar(elemento);
        }
    }

    /**
     * Indica si existe un snapshot para la clave indicada.
     *
     * @param clave identificador del snapshot.
     *
     * @return true si existe.
     */
    public boolean existeSnapshot(String clave) {
        return storage.existe(clave);
    }

    /**
     * Elimina un snapshot.
     *
     * @param clave identificador del snapshot.
     */
    public void eliminarSnapshot(String clave) {
        storage.eliminar(clave);
    }

    /**
     * Devuelve copia inmutable lógica del estado actual.
     *
     * @return lista con elementos actuales.
     */
    public List<T> comoLista() {
        List<T> copia = new LinkedList<>();
        for (T elemento : motor) {
            copia.add(elemento);
        }
        return copia;
    }

    @Override
    public boolean contiene(T elemento) {
        return motor.contiene(elemento);
    }

    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return motor.contiene(criterio);
    }

    @Override
    public int indiceDe(T elemento) {
        return motor.indiceDe(elemento);
    }

    @Override
    public int indiceDe(Filtrator<T> criterio) {
        return motor.indiceDe(criterio);
    }

    @Override
    public int ultimoIndiceDe(T elemento) {
        return motor.ultimoIndiceDe(elemento);
    }

    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        return motor.ultimoIndiceDe(criterio);
    }

    @Override
    public int cuantosCoinciden(Filtrator<T> criterio) {
        return motor.cuantosCoinciden(criterio);
    }

    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        return motor.coincidencias(criterio);
    }

    @Override
    public Iterable<T> filtrar(Filtrator<T> criterio) {
        return new FiltrableDecorador<>(this).filtrar(criterio);
    }

    @Override
    public Iterable<T> ordenadoPor(Comparator<T> comparador) {
        return new OrdenableDecorator<>(this).ordenadoPor(comparador);
    }

    @Override
    public Iterator<T> iterator() {
        return motor.iterator();
    }

    /**
     * Estado serializable del arreglo en un momento del tiempo.
     *
     * @param <T> tipo de elemento.
     */
    public static final class Snapshot<T> implements EstadoMemento {
        private final ArregloDinamico<T> elementos;

        /**
         * Crea un snapshot vacío.
         */
        public Snapshot() {
            this.elementos = new ArregloDinamico<>();
        }

        /**
         * Construye el snapshot copiando defensivamente los elementos.
         *
         * @param elementos elementos del snapshot.
         */
        public Snapshot(List<T> elementos) {
            this((Iterable<T>) Objects.requireNonNull(elementos, "Los elementos del " +
                    "snapshot no pueden ser null."));
        }

        /**
         * Construye snapshot copiando desde un origen iterable.
         *
         * @param elementos origen de elementos.
         */
        public Snapshot(Iterable<T> elementos) {
            this();
            Objects.requireNonNull(elementos, "Los elementos del snapshot no pueden " +
                    "ser null.");
            for (T elemento : elementos) {
                this.elementos.agregar(elemento);
            }
        }

        /**
         * Agrega un elemento al snapshot.
         *
         * @param valor elemento a agregar.
         */
        public void agregar(T valor) {
            this.elementos.agregar(valor);
        }

        /**
         * Devuelve la cantidad de elementos del snapshot.
         *
         * @return largo del snapshot.
         */
        public int largo() {
            return this.elementos.largo();
        }

        /**
         * Devuelve una copia de los elementos contenidos en el snapshot.
         *
         * @return elementos persistidos en el estado.
         */
        public ArregloDinamico<T> elementos() {
            return new ArregloDinamico<>(elementos);
        }
    }
}
