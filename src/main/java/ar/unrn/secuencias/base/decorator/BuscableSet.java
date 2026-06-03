package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Buscable;

public class BuscableSet<T> extends BuscableDecorable<T> {

    public BuscableSet(Buscable<T> elementos) {
        super(elementos);
    }

    @Override
    public void modificar(int indice, T valor) {
        if (this.contiene(valor)) {
            throw new IllegalArgumentException("Elemento duplicado");
        }
        super.modificar(indice, valor);
    }
}
