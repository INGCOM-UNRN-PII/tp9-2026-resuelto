# Guía de Construcción de Builders de Filtrado Específicos

Para mantener un encapsulamiento sólido y una API fluida, el proyecto utiliza Builders internos para la construcción de criterios de filtrado (`Filtrator`).

## Mecánica de Implementación

Al implementar un builder para una clase de dominio (ej. `Contacto`), se deben seguir estos pasos:

### 1. Clase Interna Estática
El builder debe ser una `static class` dentro de la clase a filtrar. Esto le otorga privilegios de acceso a los campos `private` de la clase contenedora.

### 2. Estado del Builder
Debe mantener una referencia al `Filtrator` que se está construyendo:
```java
private Filtrator<ClaseDominio> actual;
```

### 3. Métodos de Dominio
Cada método debe representar una condición de negocio y retornar el builder (`this`). Deben acceder directamente a los campos, evitando `getters`.

```java
public FiltroBuilder nombreIgual(String nombre) {
    return and(c -> c.nombre.equals(nombre)); // Acceso directo al campo privado
}
```

### 4. Composición Lógica
El builder debe gestionar la acumulación de criterios. Por defecto, los métodos de dominio suelen usar una operación `AND`.

```java
private FiltroBuilder and(Filtrator<ClaseDominio> nuevo) {
    if (actual == null) {
        actual = nuevo;
    } else {
        actual = new AndFiltrator<>(actual, nuevo);
    }
    return this;
}
```

### 5. Finalización
El método `build()` debe garantizar que siempre se retorne un objeto válido, incluso si no se agregaron criterios (usando la identidad `true`).

```java
public Filtrator<ClaseDominio> build() {
    return actual != null ? actual : c -> true;
}
```

## Ventajas del Patrón
*   **Encapsulamiento:** No se requiere exponer la estructura interna mediante `getters`.
*   **Legibilidad:** El código resultante se lee como una oración: `Contacto.nuevoFiltro().nombreIgual("Juan").build()`.
*   **Seguridad:** La lógica de filtrado queda confinada a la clase que es dueña de los datos.
