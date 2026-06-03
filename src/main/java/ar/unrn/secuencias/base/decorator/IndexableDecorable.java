package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Indexable;

import java.util.Iterator;
import java.util.Objects;

public class IndexableDecorable<T> implements Indexable<T> {

    protected Indexable<T> decorado;

    public IndexableDecorable(Indexable<T> aDecorar) {
        Objects.requireNonNull(aDecorar, "elementos no puede ser nulo.");
        this.decorado = aDecorar;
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
    public Iterator<T> iterator() {
        return this.decorado.iterator();
    }
}
