# Guía de Construcción de Builders de Filtrado Específicos

Para mantener un encapsulamiento sólido y una API fluida, el proyecto utiliza Builders internos basados en el patrón **Template Method** y **Orientación a Objetos Clásica** (sin programación funcional).

## Mecánica de Implementación

Al implementar un builder para una clase de dominio (ej. `Contacto`), se deben seguir estos pasos:

### 1. Herencia y Clase Interna Estática
El builder debe ser una `static class` interna dentro de la clase a filtrar y debe **extender** de `FiltratorBuilder<ClaseDominio>`. Al ser una clase interna, tiene privilegios de acceso a los campos `private` de la clase contenedora, y al heredar, reutiliza la lógica de composición (`and`, `or`, `not`).

```java
public static class FiltroBuilder extends FiltratorBuilder<ClaseDominio> {
    private FiltroBuilder() {
        super();
    }
}
```

### 2. Acceso Directo y Clases Anónimas (OO Clásica)
Cada método debe representar una condición de negocio. No se deben usar lambdas ni exponer `getters`. Las comparaciones se encapsulan instanciando clases anónimas de `Filtrator` que acceden directamente a los campos.

```java
public FiltroBuilder nombreIgual(final String nombre) {
    return and(new Filtrator<ClaseDominio>() {
        @Override
        public boolean cumple(ClaseDominio c) {
            return c.nombre.equals(nombre); // Acceso directo al campo privado
        }
    });
}
```

### 3. Delegación en Tipos Comparables
Para operaciones sobre atributos que implementan `Comparable` (como `String`, `LocalDate`, `Integer`), se debe delegar la comparación en los Factory Methods de la clase `ComparableFiltrator` (`igualA`, `mayorQue`, `menorQue`).

```java
public FiltroBuilder nacidoAntesDe(final LocalDate fecha) {
    final Filtrator<LocalDate> validador = ComparableFiltrator.menorQue(fecha);
    return and(new Filtrator<ClaseDominio>() {
        @Override
        public boolean cumple(ClaseDominio c) {
            return validador.cumple(c.fechaNacimiento);
        }
    });
}
```

### 4. Covarianza en el Retorno (Chaining)
Para mantener la fluidez de la API y permitir el encadenamiento de métodos específicos de dominio, **es obligatorio sobrescribir** los métodos de composición lógica heredados (`and`, `or`, `not`) para que retornen el tipo específico de la subclase.

```java
@Override
public FiltroBuilder and(Filtrator<ClaseDominio> otro) {
    super.and(otro);
    return this; // Covarianza: retorna FiltroBuilder en lugar de FiltratorBuilder
}
```

### 5. Finalización
El builder hereda el método `build()` de `FiltratorBuilder`, el cual garantiza que siempre se retorne un objeto válido, incluso si no se agregaron criterios (usando una identidad que siempre evalúa a `true`).

## Ventajas del Patrón
*   **Template Method:** La superclase sabe *cómo* combinar filtros; la subclase sabe *qué* filtrar.
*   **Encapsulamiento:** No se requiere exponer la estructura interna mediante `getters`.
*   **OO Clásica:** Diseño basado en polimorfismo y clases anónimas, cumpliendo las restricciones del proyecto (sin uso de programación funcional ni lambdas).
*   **Legibilidad:** El código resultante se lee como una oración: `Contacto.nuevoFiltro().apellidoIgual("Perez").not().build()`.
