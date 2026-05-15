[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/d3pYFx9m)
# TP9 - Agenda con Patrones

En esta práctica la `Agenda` pasa a ser un sistema flexible y extensible.

## Forma de entrega

- No olviden completar la plantilla con sus datos y agregar la descripción de cada función.
- Siempre que sea posible, los mensajes de commit deben ser descriptivos.
- Implementen un `main` que permita usar la solución desarrollada.
- La entrada y salida debe estar separada de la lógica del dominio, salvo que la consigna pida otra cosa.
- No olviden la utilización de auto-formato.
- Puede ser necesario completar, cambiar y ajustar la documentación de las funciones pedidas.
- Si cambian firmas o decisiones importantes del diseño, documenten la razón explícitamente.
- No olviden crear Tests.

Para que el trabajo práctico sea considerado aprobado, deben implementarse obligatoriamente:

- El núcleo de `Contacto` y `Agenda`.
- **1 patrón del Nivel A**.
- **1 patrón del Nivel B**.
- **1 implementación opcional** resuelta también con patrones o reutilizando uno de los ya incorporados.

La solución debe mostrar colaboraciones entre objetos. No se acepta resolver todo con una única clase `Agenda`
sobrecargada de condicionales y estructuras concretas.

## Requisitos técnicos

- Utilicen el paquete base `ar.unrn.agenda`.
- No está permitido el uso de métodos `getter` / `setter`.
- Recuerden no utilizar programación funcional (`->`, `::`).
- Reutilicen, siempre que sea posible, las abstracciones y estructuras del TP8. En particular:
    - `ArregloDinamico<T>` o el motor equivalente que ya hayan validado.
    - Interfaces de comportamiento ya definidas en la práctica anterior.
    - Jerarquía de excepciones propias, evitando `Exception` y `RuntimeException`.
    - Contratos documentados con `@contract.pre` y `@contract.post`.
- Si traen código del TP8, deben conservar sus invariantes y demostrarlo con tests.
- La `Agenda` no debe depender directamente de una estructura concreta si esto impide reutilizar o intercambiar la
  implementación.

## Organización sugerida

Cada parte puede vivir en su propio paquete dentro de `src/main/java/ar/unrn/agenda`.

Ejemplos:

- `ar.unrn.agenda.modelo`
- `ar.unrn.agenda.patrones`
- `ar.unrn.agenda.grupos`
- `ar.unrn.agenda.persistencia`
- `ar.unrn.agenda.excepciones`

## [1] Núcleo

### `Contacto`

Representa un contacto inmutable e individual en la agenda, con nombre, apellido, dirección de email, fecha de
nacimiento y fecha de último contacto.

Comportamiento mínimo:

- Constructor parametrizado o método(s) de fábrica si la construcción se vuelve compleja.
- Igualdad y `hashCode`.
- Override de `toString` y una sobrecarga o variante con opciones de formato.
- `Comparable` con un criterio base de ordenamiento.
- Un `Comparator` por cada atributo relevante.
- Un método estático para crear un `Contacto` aleatorio o de prueba.

### `Agenda`

Gestiona la colección de `Contacto` y su propietario.

Comportamiento mínimo:

- `public Agenda()`
- `public void agregarContacto(Contacto contacto)`
- `public boolean eliminarContacto(String email)`
- `public Indexable<Contacto> buscarContactoPorNombre(String nombre)`
- `public Contacto buscarContactoPorEmail(String email)`
- Sin alterar el orden interno, o duplicar:
    - `public Indexable<Contacto> listarContactosOrdenadosPorNombreApellido()`
    - `public Indexable<Contacto> listarContactosOrdenadosPorApellidoNombre()`
    - `public Indexable<Contacto> listarContactosOrdenadosPorFechaDeNacimiento()`
- `public int cantidadTotalDeContactos()`
- `public boolean verificarExistenciaDeContacto(String email)`
- `public void limpiarAgenda()`

Restricciones del núcleo:

- No duplicar contactos.
- No exponer el estado interno de la agenda.
- La colección interna debe poder apoyarse en una implementación reutilizada del TP8 o en un adaptador sobre ella.

## [2] Patrones a implementar

Deben implementar **un patrón de cada nivel (A y B)**. La elección del patrón debe estar justificada por un problema
real de diseño en el dominio de la `Agenda`.

### Nivel A - Arquitectura y estructura

Este patrón debe integrarse en el núcleo, resolviendo un problema de acoplamiento o flexibilidad estructural.

**Opciones y requerimientos detallados:**

- **`Adapter` (Adaptador de Objetos)**:
    - **Problema**: Reutilizar el motor de almacenamiento del TP8 (ej. `ArregloDinamico`) sin que la `Agenda` dependa de
      su interfaz original.
    - **Requisito**: Definir una interfaz `Repositorio` o `Almacenamiento` en el dominio actual. El adaptador debe
      implementar esta interfaz y delegar al motor del TP8.
    - **Validación**: La `Agenda` solo debe interactuar con la interfaz del repositorio, permitiendo cambiar el motor
      por `Java Collections` sin modificar una sola línea de lógica de la `Agenda`.

- **`Factory Method` / `Abstract Factory`**:
    - **Problema**: Centralizar y desacoplar la creación de objetos complejos o variantes de la agenda (ej.
      `AgendaPersonal`, `AgendaLaboral`).
    - **Requisito**: Los clientes no deben usar `new` para instanciar las entidades principales. Se debe proveer un
      mecanismo de fabricación que permita extender la jerarquía de productos sin modificar el código cliente.
    - **Validación**: Probar la creación de diferentes variantes de `Contacto` o `Agenda` a través de la misma fábrica.

- **`Decorator`**:
    - **Problema**: Agregar responsabilidades (validaciones de seguridad, logs, filtros de visualización) a `Contacto` o
      `Agenda` de forma dinámica y transparente.
    - **Requisito**: El decorador debe implementar la misma interfaz que el objeto decorado. No se permite el uso de
      herencia para estas extensiones si el objetivo es la composición dinámica.
    - **Validación**: Demostrar cómo se pueden "apilar" decoradores (ej. un `Contacto` que es validado y luego
      logueado).

### Nivel B - Extensión y comportamiento

Este patrón debe permitir agregar funcionalidades "enchufables" sin modificar el código del núcleo (Open/Closed
Principle).

**Opciones y requerimientos detallados:**

- **`Observer`**:
    - **Problema**: Notificar a componentes externos (vistas, sistemas de log, servicios de backup) cuando ocurre un
      cambio en la `Agenda`.
    - **Requisito**: El `Sujeto` (Agenda) no debe conocer las implementaciones concretas de los `Observadores`. Debe
      proveer métodos para suscribir y desuscribir dinámicamente.
    - **Validación**: Al agregar un contacto, al menos dos observadores distintos deben reaccionar (ej. uno imprime en
      consola y otro guarda un log).

- **`Strategy`**:
    - **Problema**: Intercambiar algoritmos de búsqueda, ordenamiento o validación en tiempo de ejecución.
    - **Requisito**: Definir una interfaz para la estrategia. La `Agenda` debe delegar la operación a una instancia de
      esta interfaz que puede ser inyectada.
    - **Validación**: Cambiar el criterio de ordenamiento de la lista de contactos sin reiniciar la aplicación ni usar
      `switch/case` sobre tipos de ordenamiento.

- **`Visitor`**:
    - **Problema**: Realizar operaciones sobre la estructura de la `Agenda` (exportar a JSON, contar contactos por
      tipo (`Filtrator`), generar reportes) sin modificar las clases del modelo.
    - **Requisito**: Implementar el doble dispatch (`accept` / `visit`). El modelo debe ser "visitable".
    - **Validación**: Agregar una nueva operación de reporte (ej. "Exportar a HTML") creando un nuevo `Visitor` sin
      tocar la clase `Contacto` o `Agenda`.

- **`Command`**:
    - **Problema**: Encapsular solicitudes como objetos, permitiendo parametrizar clientes, encolar operaciones o
      soportar `undo/redo`.
    - **Requisito**: Cada operación de la agenda (agregar, borrar, limpiar) debe ser un objeto `Command` con un método
      `ejecutar()`.
    - **Validación**: Implementar una pequeña "consola" que reciba comandos y los ejecute, permitiendo opcionalmente
      deshacer la última acción.

---

## Criterios de Evaluación para Patrones

Para que la implementación de un patrón sea considerada válida, se evaluará:

1. **Intención**: ¿El patrón resuelve un problema real o es "overengineering"?
2. **Desacoplamiento**: ¿Se utiliza la abstracción (Interfaces/Clases Abstractas) para interactuar con el patrón?
3. **Open/Closed**: ¿Es posible agregar una nueva variante del patrón (ej. una nueva estrategia) sin modificar el código
   que lo usa?
4. **Pureza**: ¿Se respetan los roles del patrón? (ej. en el Decorador, ¿el decorador tiene una instancia del
   decorado?).
5. **Tests**: ¿Existe al menos un test unitario que verifique la colaboración polimórfica del patrón?

## [3] Opcionales (completamente opcionales)

Implementen **al menos una** de las siguientes extensiones. No reemplazan los patrones de la sección anterior: deben
integrarse con ellos o incorporar uno nuevo de manera coherente.

### Clasificación de contactos

Representa categorías como "Personal", "Trabajo" o "Familia". La `Agenda` debe poder agrupar contactos por clasificación
sin duplicarlos.

- **Sugerencia de patrón**:
  - **Problema**: Un contacto puede pertenecer a múltiples categorías, y la agenda debe poder listar o filtrar por ellas
    sin mantener múltiples copias del objeto `Contacto` que puedan quedar desincronizadas.
  - **Requisito**:
      - Implementar una estructura que permita asociar una o más "etiquetas" o "categorías" a un contacto.
      - Si se usa **`Decorator`**, el decorado debe ser el `Contacto` base y los decoradores representan las categorías.
      - Si se usa **`Strategy`**, la agenda delega la clasificación a un objeto que conoce las reglas de agrupación.
      - No se permite el uso de un simple `String` o `Enum` si esto impide extender las categorías sin tocar el núcleo.
  - **Validación**: Demostrar que al actualizar un dato en un `Contacto` (ej. el email), el cambio se refleja
    correctamente al listar cualquiera de las categorías a las que pertenece.

### `GrupoContactos`

Representa una colección nombrada de contactos dentro de la agenda, por ejemplo "Amigos de la infancia" o "Equipo de
proyecto".

- **Sugerencia de patrón**:
  - **Problema**: Los grupos pueden contener tanto contactos individuales como otros sub-grupos, formando una estructura
    jerárquica que debe ser tratada de forma uniforme por el cliente (la `Agenda` o el `Main`).
  - **Requisito**:
      - Utilizar el patrón **`Composite`**. Definir un tipo común (ej. `ComponenteContacto`) que sea implementado por
        `Contacto` y `GrupoContactos`.
      - El método `cantidadTotal()` en un grupo debe ser recursivo (sumar sus contactos y los de sus sub-grupos).
      - El método `contiene(Contacto)` debe verificar la existencia en toda la profundidad de la rama.
      - Implementar un **`Iterator`** personalizado si se desea recorrer la estructura arbórea como si fuera una lista
        plana.
  - **Validación**: Crear un grupo "Facultad" que contenga el grupo "Compañeros" y el contacto "Profesor". Verificar que
    `Facultad.cantidadTotal()` devuelva la suma correcta y que `contiene` funcione para ambos niveles.

Esta parte del enunciado, es como la calculadora, que utilizo _**Composite**_, antes de que sepamos que exista.

### Almacenamiento persistente

Guarden la `Agenda` en disco para que la información pueda recuperarse al reiniciar el programa, sin usar getters,
setters ni persistencia automática de Java.

Este, como diría Charly Tevez, _it's very difficult, very emotional_.

- **Sugerencia de patrón**:
    - **Problema**: Se debe persistir y recuperar el estado completo de la `Agenda` (incluyendo sus contactos y
      estructuras
      de patrones) sin violar el encapsulamiento (sin usar getters/setters públicos) y permitiendo cambiar el formato de
      archivo (CSV, JSON, etc.) sin alterar la lógica de dominio.
    - **Requisito**:
        - Utilizar **`Memento`** para capturar el estado interno de la `Agenda` en un objeto opaco que solo ella sepa
          cómo
          restaurar.
        - Utilizar **`Strategy`** para la lógica de escritura/lectura en disco (ej. `EstrategiaCSV`, `EstrategiaJSON`).
            - El proceso de guardado no debe exponer la colección interna de la agenda.
            - Se prohíbe el uso de la serialización nativa de Java (`Serializable`).
    - **Validación**: Guardar una agenda con 10 contactos, cerrar la aplicación, volver a abrirla y verificar que la
      búsqueda por email recupere exactamente los mismos objetos (mismos datos) que se guardaron.

### Control de acceso y Seguridad (Proxy)

Implementar una capa de seguridad que controle quién puede realizar operaciones de escritura en la `Agenda`.

- **Problema**: Se requiere restringir el acceso a ciertos métodos (ej. `eliminarContacto`, `limpiarAgenda`) basándose en permisos de usuario, sin ensuciar la lógica de negocio de la `Agenda` con validaciones de seguridad.
- **Requisito**:
    - Utilizar el patrón **`Proxy`**. Crear un `AgendaProxy` que implemente la misma interfaz que la `Agenda`.
    - El proxy debe interceptar las llamadas a los métodos sensibles, verificar las credenciales del usuario actual y, solo si es válido, delegar la ejecución a la `Agenda` real.
    - La `Agenda` real no debe tener conocimiento del sistema de seguridad.
- **Validación**: Intentar eliminar un contacto con un usuario "Invitado" y verificar que se lanza una excepción de seguridad. Luego, realizar la misma operación con un usuario "Admin" y verificar que se ejecuta correctamente.

### Historial de cambios y Deshacer (Command + Observer)

Permitir que la aplicación mantenga un log detallado de todas las modificaciones y ofrezca la posibilidad de revertirlas.

- **Problema**: El sistema debe llevar un registro de "qué", "quién" y "cuándo" se modificó algo, además de permitir volver atrás una o más acciones (Undo).
- **Requisito**:
    - Utilizar **`Command`** para encapsular cada acción de modificación como un objeto que sepa cómo ejecutarse y cómo deshacerse.
    - Combinar con **`Observer`** para que un `Logger` sea notificado automáticamente cada vez que un comando se ejecuta con éxito.
    - Mantener una pila (Stack) de comandos ejecutados para permitir el "Undo".
- **Validación**: Agregar un contacto, borrar otro y luego invocar el método `deshacer()`. Verificar que el contacto borrado vuelve a aparecer en la agenda y que el log refleja todas estas operaciones cronológicamente.

## Validación y documentación técnica

- Agreguen tests específicos para los patrones elegidos y para la implementación opcional.
- Documenten precondiciones, postcondiciones y excepciones lanzadas.
- Cada situación excepcional debe tener su excepción específica.

## Regla de cierre

Una entrega que resuelva la agenda _solamente_ con `ArrayList`, comparadores sueltos y lógica centralizada en un único
objeto **no cumple la consigna**, aunque funcione. El objetivo del TP9 es demostrar reutilización y diseño con
patrones sobre un dominio concreto.
