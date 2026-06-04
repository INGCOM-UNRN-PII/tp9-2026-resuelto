package ar.unrn.secuencias.base;

import ar.unrn.secuencias.excepciones.ConfiguracionInvalidaException;
import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;
import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.interfaces.Indexable;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/**
 * Implementación base de secuencia dinámica para TP8.
 *
 * <p>Se usa como motor porque encapsula dos responsabilidades claves del trabajo:
 * acceso posicional seguro y mutación estructural atómica. Al centralizar estas
 * reglas se evita que cada patrón tenga que reimplementar validaciones de índice,
 * expansión y compactación.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public class ArregloDinamico<T> implements
        Expandable<T>,
        Buscable<T> {

    /**
     * Capacidad inicial por defecto.
     */
    private static final int CAPACIDAD_INICIAL = 8;

    /**
     * Almacenamiento físico de elementos.
     */
    private T[] elementos;

    /**
     * Tamaño lógico actual de la secuencia.
     */
    private int largo;

    /**
     * Crea una secuencia vacía con capacidad inicial por defecto.
     *
     * @contract.post largo() == 0
     */
    public ArregloDinamico() {
        this(CAPACIDAD_INICIAL);
    }

    /**
     * Crea una secuencia vacía con la capacidad inicial indicada.
     *
     * @param capacidadInicial capacidad física inicial.
     *
     * @throws ConfiguracionInvalidaException si la capacidad es menor a 1.
     * @contract.pre capacidadInicial > 0
     * @contract.post largo() == 0
     */
    @SuppressWarnings("unchecked")
    public ArregloDinamico(int capacidadInicial) {
        if (capacidadInicial < 1) {
            throw new ConfiguracionInvalidaException("La capacidad inicial debe ser mayor a cero.");
        }
        this.elementos = (T[]) new Object[capacidadInicial];
        this.largo = 0;
    }

    /**
     * Constructor de copia desde otra instancia del mismo motor.
     *
     * @param origen secuencia fuente.
     *
     * @throws ConfiguracionInvalidaException si origen es null.
     * @contract.pre origen != null
     * @contract.post largo() == origen.largo()
     */
    public ArregloDinamico(ArregloDinamico<T> origen) {
        this((Indexable<T>) origen);
    }

    /**
     * Crea una secuencia a partir de un arreglo existente.
     *
     * <p>Se realiza una copia defensiva de los elementos para asegurar
     * la integridad de la secuencia frente a cambios externos en el arreglo.</p>
     *
     * @param elementos arreglo de elementos iniciales.
     *
     * @throws NullPointerException si elementos es null.
     * @contract.post largo() == elementos.length
     */
    public ArregloDinamico(T[] elementos) {
        Objects.requireNonNull(elementos, "El elementos no puede ser nulo.");
        this.elementos = Arrays.copyOf(elementos, elementos.length);
        this.largo = elementos.length;
    }

    /**
     * Constructor de copia desde un contrato de acceso posicional.
     *
     * @param origen secuencia fuente.
     *
     * @throws ConfiguracionInvalidaException si origen es null.
     * @contract.pre origen != null
     * @contract.post largo() == origen.largo()
     */
    @SuppressWarnings("unchecked")
    public ArregloDinamico(Indexable<T> origen) {
        if (origen == null) {
            throw new ConfiguracionInvalidaException("La secuencia origen no puede ser null.");
        }
        this.elementos = (T[]) new Object[Math.max(CAPACIDAD_INICIAL, origen.largo())];
        this.largo = 0;
        copiar(origen);
    }

    /**
     * Constructor de copia desde un contrato mutable.
     *
     * @param origen secuencia fuente.
     *
     * @throws ConfiguracionInvalidaException si origen es null.
     * @contract.pre origen != null
     * @contract.post largo() == origen.largo()
     */
    public ArregloDinamico(Expandable<T> origen) {
        this((Indexable<T>) origen);
    }

    /**
     * Reemplaza el valor en una posición válida.
     *
     * @param indice índice a modificar.
     * @param valor  valor nuevo.
     *
     * @throws IndiceFueraDeRangoException si el índice es inválido.
     * @throws ElementoNuloException       si el valor es null.
     * @contract.pre indice >= 0 && indice < largo() && valor != null
     * @contract.post obtener(indice) == valor
     */
    @Override
    public void modificar(int indice, T valor) {
        validarIndice(indice);
        validarNoNulo(valor);
        elementos[indice] = valor;
    }

    /**
     * Obtiene el elemento ubicado en el índice indicado.
     *
     * @param indice índice base cero.
     *
     * @return elemento almacenado.
     * @throws IndiceFueraDeRangoException si el índice es inválido.
     * @contract.pre indice >= 0 && indice < largo()
     */
    @Override
    public T obtener(int indice) {
        validarIndice(indice);
        return elementos[indice];
    }

    /**
     * Inserta al final preservando no-null y consistencia de tamaño.
     *
     * @param valor elemento a agregar.
     *
     * @throws ElementoNuloException si valor es null.
     * @contract.pre valor != null
     * @contract.post largo() == old.largo() + 1
     */
    @Override
    public void agregar(T valor) {
        validarNoNulo(valor);
        asegurarCapacidad(largo + 1);
        elementos[largo] = valor;
        largo++;
    }

    /**
     * Remueve un elemento en posición válida y compacta la secuencia.
     *
     * @param indice índice del elemento a remover.
     *
     * @return elemento removido.
     * @throws IndiceFueraDeRangoException si el índice es inválido.
     * @contract.pre indice >= 0 && indice < largo()
     * @contract.post largo() == old.largo() - 1
     */
    @Override
    public T remover(int indice) {
        validarIndice(indice);
        T valor = obtener(indice);
        if (indice < largo - 1) {
            System.arraycopy(elementos, indice + 1, elementos, indice, largo - indice - 1);
        }
        largo--;
        elementos[largo] = null;
        return valor;
    }

    /**
     * Indica la cantidad de elementos actualmente almacenados.
     *
     * @return tamaño lógico.
     */
    @Override
    public int largo() {
        return largo;
    }

    /**
     * Indica si existe al menos una ocurrencia del elemento.
     *
     * @param elemento valor a buscar.
     *
     * @return true si existe.
     * @throws ElementoNuloException si elemento es null.
     */
    @Override
    public boolean contiene(T elemento) {
        validarNoNulo(elemento);
        return indiceDe(elemento) >= 0;
    }

    /**
     * Indica si existe al menos un elemento que cumpla el criterio.
     *
     * @param criterio predicado de evaluación.
     *
     * @return true cuando hay al menos una coincidencia; false en caso contrario.
     * @throws NullPointerException si el criterio es null.
     */
    @Override
    public boolean contiene(Filtrator<T> criterio) {
        if (indiceDe(criterio) == -1) {
            return false;
        }
        return true;
    }

    /**
     * Devuelve el primer índice del elemento.
     *
     * @param elemento valor a buscar.
     *
     * @return índice o -1 si no existe.
     * @throws ElementoNuloException si elemento es null.
     */
    @Override
    public int indiceDe(T elemento) {
        validarNoNulo(elemento);
        for (int indice = 0; indice < largo; indice++) {
            if (Objects.equals(elementos[indice], elemento)) {
                return indice;
            }
        }
        return -1;
    }

    /**
     * Devuelve el primer índice cuyo elemento cumple el criterio recibido.
     *
     * @param criterio predicado de evaluación.
     *
     * @return primer índice que cumple el criterio o -1 si no existe.
     * @throws NullPointerException si el criterio es null.
     */
    @Override
    public int indiceDe(Filtrator<T> criterio) {
        for (int indice = 0; indice < largo; indice++) {
            if (criterio.cumple(elementos[indice])) {
                return indice;
            }
        }
        return -1;
    }

    /**
     * Devuelve el último índice del elemento.
     *
     * @param elemento valor a buscar.
     *
     * @return índice o -1 si no existe.
     * @throws ElementoNuloException si elemento es null.
     */
    @Override
    public int ultimoIndiceDe(T elemento) {
        validarNoNulo(elemento);
        for (int indice = largo - 1; indice >= 0; indice--) {
            if (Objects.equals(elementos[indice], elemento)) {
                return indice;
            }
        }
        return -1;
    }

    /**
     * Devuelve el último índice cuyo elemento cumple el criterio recibido.
     *
     * @param criterio predicado de evaluación.
     *
     * @return último índice que cumple el criterio o -1 si no existe.
     * @throws NullPointerException si el criterio es null.
     */
    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        for (int indice = largo - 1; indice >= 0; indice--) {
            if (criterio.cumple(elementos[indice])) {
                return indice;
            }
        }
        return -1;
    }

    /**
     * Devuelve una vista iterable con los elementos que cumplen el criterio.
     *
     * <p>El iterable evalúa de forma perezosa, calculando la próxima coincidencia
     * en cada llamada a {@code next()}.</p>
     *
     * @param criterio predicado de evaluación.
     *
     * @return iterable de coincidencias en orden de aparición.
     * @throws NullPointerException si el criterio es null.
     */
    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        return new Iterable<T>() {
            /**
             * Crea un iterador sobre las coincidencias del criterio.
             *
             * @return iterador de elementos coincidentes.
             */
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    /**
                     * Próxima posición de búsqueda para el recorrido perezoso.
                     */
                    private int indice = 0;

                    /**
                     * Índice actual listo para devolver o null si no quedan coincidencias.
                     */
                    private Integer proximoIndiceValido = buscarProximo(0);

                    /**
                     * Busca el próximo índice válido desde una posición dada.
                     *
                     * @param desde posición inicial de búsqueda.
                     *
                     * @return índice válido o null cuando no hay más coincidencias.
                     */
                    @javax.annotation.Nullable
                    private Integer buscarProximo(int desde) {
                        Integer resultado = null;
                        for (int i = desde; i < largo; i++) {
                            if (criterio.cumple(elementos[i])) {
                                resultado = i;
                                break;
                            }
                        }
                        return resultado;
                    }

                    /**
                     * Informa si existe una coincidencia pendiente de devolver.
                     *
                     * @return true si existe un próximo elemento; false en caso contrario.
                     */
                    @Override
                    public boolean hasNext() {
                        return proximoIndiceValido != null;
                    }

                    /**
                     * Retorna la próxima coincidencia y avanza el cursor interno.
                     *
                     * @return siguiente elemento que cumple el criterio.
                     * @throws java.util.NoSuchElementException cuando no hay más coincidencias.
                     */
                    @Override
                    public T next() {
                        if (!hasNext()) {
                            throw new java.util.NoSuchElementException();
                        }
                        T valor = elementos[proximoIndiceValido];
                        indice = proximoIndiceValido + 1;
                        proximoIndiceValido = buscarProximo(indice);
                        return valor;
                    }
                };
            }
        };
    }

    /**
     * Cuenta cuántos elementos cumplen el criterio dado.
     *
     * @param criterio predicado de evaluación.
     *
     * @return cantidad de elementos coincidentes.
     * @throws NullPointerException si el criterio es null.
     */
    @Override
    public int cuantosCoinciden(Filtrator<T> criterio) {
        int veces = 0;
        for (int indice = largo - 1; indice >= 0; indice--) {
            if (criterio.cumple(elementos[indice])) {
                veces = veces + 1;
            }
        }
        return veces;
    }

    /**
     * Copia elementos desde un origen indexable.
     *
     * @param origen secuencia origen.
     */
    private void copiar(Indexable<T> origen) {
        for (int indice = 0; indice < origen.largo(); indice++) {
            T valor = origen.obtener(indice);
            agregar(valor);
        }
    }

    /**
     * Verifica que un índice pertenezca a [0, largo).
     *
     * @param indice posición a validar.
     *
     * @throws IndiceFueraDeRangoException si no pertenece al rango.
     */
    private void validarIndice(int indice) {
        if (indice < 0 || indice >= largo) {
            throw new IndiceFueraDeRangoException(indice, largo);
        }
    }

    /**
     * Verifica política no-null del motor base.
     *
     * @param valor elemento a validar.
     *
     * @throws ElementoNuloException si valor es null.
     */
    private void validarNoNulo(T valor) {
        if (valor == null) {
            throw new ElementoNuloException();
        }
    }

    /**
     * Expande el arreglo físico usando duplicación exponencial.
     *
     * @param minimaCapacidad tamaño requerido.
     */
    @SuppressWarnings("unchecked")
    private void asegurarCapacidad(int minimaCapacidad) {
        if (minimaCapacidad <= elementos.length) {
            return;
        }
        int nuevaCapacidad = elementos.length * 2;
        while (nuevaCapacidad < minimaCapacidad) {
            nuevaCapacidad = nuevaCapacidad * 2;
        }
        T[] nuevoBuffer = (T[]) new Object[nuevaCapacidad];
        System.arraycopy(elementos, 0, nuevoBuffer, 0, largo);
        elementos = nuevoBuffer;
    }

    /**
     * Proporciona un iterador para recorrer secuencialmente los elementos almacenados.
     *
     * <p>El iterador retornado itera desde el primer elemento (índice 0) hasta
     * el último elemento (índice largo() - 1) en orden secuencial.</p>
     *
     * @return un iterador sobre los elementos de la secuencia.
     * @contract.post el iterador comienza en la primera posición lógica.
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            /**
             * Posición lógica actual del recorrido secuencial.
             */
            private int indice = 0;

            /**
             * Verifica si existen más elementos por recorrer.
             *
             * @return true si hay al menos un elemento más; false en caso contrario.
             */
            @Override
            public boolean hasNext() {
                return indice < largo;
            }

            /**
             * Obtiene el siguiente elemento en la secuencia y avanza la posición.
             *
             * @return el elemento en la posición actual antes de avanzar.
             * @throws java.util.NoSuchElementException si no hay más elementos.
             */
            @Override
            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException("No hay más elementos");
                }
                return elementos[indice++];
            }
        };
    }

}
