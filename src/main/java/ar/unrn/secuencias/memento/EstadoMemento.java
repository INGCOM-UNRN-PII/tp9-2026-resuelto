package ar.unrn.secuencias.memento;

import java.io.Serializable;

/**
 * Marca un estado apto para persistencia con patrón Memento.
 *
 * <p>Se usa como contrato propio del módulo en lugar de exponer
 * {@link Serializable} en las APIs públicas.</p>
 */
public interface EstadoMemento extends Serializable {
}
