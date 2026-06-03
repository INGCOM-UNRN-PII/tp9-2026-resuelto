package ar.unrn.secuencias.base.decorator;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Filtrator;

import java.util.Iterator;
import java.util.Objects;

public class BuscableDecorable<T> implements Buscable<T> {

    private Buscable<T> decorado;

    public BuscableDecorable(Buscable<T> elementos) {
        Objects.requireNonNull(elementos, "elementos no puede ser nulo.");
    }

    @Override
    public void modificar(int indice, T valor) {
        this.decorado.modificar(indice, valor);
    }

    @Override
    public T obtener(int indice) {
        return this.decorado.obtener(indice);
    }

    @Override
    public int largo() {
        return this.decorado.largo();
    }

    @Override
    public boolean contiene(T elemento) {
        return this.decorado.contiene(elemento);
    }

    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return this.decorado.contiene(criterio);
    }

    @Override
    public int indiceDe(T elemento) {
        return this.decorado.indiceDe(elemento);
    }

    @Override
    public int indiceDe(Filtrator<T> criterio) {
        return this.decorado.indiceDe( criterio);
    }


    @Override
    public int ultimoIndiceDe(T elemento) {
        return this.decorado.ultimoIndiceDe(elemento);
    }

    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        return this.decorado.ultimoIndiceDe(criterio);
    }

    @Override
    public int coincidencias(Filtrator<T> criterio) {
        return this.decorado.coincidencias(criterio);
    }

    @Override
    public Iterator<T> iterator() {
        return this.decorado.iterator();
    }
}
