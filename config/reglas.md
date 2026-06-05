# Guía de Construcción de Builders de Filtrado Específicos

Para mantener un encapsulamiento sólido y una API fluida, el proyecto utiliza Builders internos basados en el patrón **Template Method** y **Orientación a Objetos Clásica** (sin programación funcional).

## Mecánica de Implementación

Al implementar un builder para una clase de dominio (ej. `Contacto`), se deben seguir estos pasos:

### 1. Herencia y Extensión
El builder debe ser una `static class` interna que extienda de `FiltratorBuilder<T>`. Esto permite reutilizar la "maquinaria" de composición lógica (`and`, `or`, `not`).

### 2. Acceso Directo y Clases Anónimas
Debido a que el builder es una clase interna, puede acceder directamente a los campos `private` de la clase contenedora. Se deben usar clases anónimas de `Extractor` para realizar las comparaciones sin exponer `getters`.

```java
public FiltroBuilder nombreIgual(final String nombre) {
    this.igual(new Extractor<Contacto, String>() {
        @Override
        public String extraer(Contacto c) {
            return c.nombre; // Acceso directo al campo privado
        }
    }, nombre);
    return this;
}
```

### 3. Especialización de Métodos de Dominio
Cada método debe representar una condición de negocio. Para filtros que no sean de igualdad/comparación simple, se debe usar el método `and()` de la superclase inyectando un `Filtrator` mediante una clase anónima.

```java
public FiltroBuilder nombreContiene(final String cadena) {
    this.and(new Filtrator<Contacto>() {
        @Override
        public boolean cumple(Contacto c) {
            return c.nombre.contains(cadena);
        }
    });
    return this;
}
```

### 4. Covarianza en el Retorno (Chaining)
Para mantener la fluidez de la API, se deben sobrescribir los métodos lógicos de la superclase para que retornen el tipo específico del builder.

```java
@Override
public FiltroBuilder and(Filtrator<Contacto> otro) {
    super.and(otro);
    return this;
}
```

### 5. Construcción Robusta
El builder hereda el método `build()`, el cual garantiza el retorno de un predicado neutro (`true`) si no se definieron criterios, asegurando la robustez del sistema.

## Ventajas del Patrón
*   **Template Method:** La superclase sabe *cómo* combinar filtros; la subclase sabe *qué* filtrar.
*   **Encapsulamiento:** No se requiere exponer la estructura interna mediante `getters`.
*   **OO Clásica:** Diseño basado en polimorfismo y clases anónimas, evitando dependencias de programación funcional.
*   **Seguridad:** La lógica de filtrado queda confinada a la clase dueña de los datos.
