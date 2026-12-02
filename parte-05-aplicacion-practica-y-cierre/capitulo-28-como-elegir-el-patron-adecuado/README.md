# 📚 Patrones de Diseño desde Cero

> **Aprende a diseñar software mantenible con ejemplos reales.**

# 📖 Capítulo 28 - ¿Cómo elegir el patrón adecuado?

> **📚 Patrones de Diseño desde Cero**  
> **🚀 Parte V - Aplicación práctica y cierre**

---

## 🧠 Introducción

Durante los capítulos anteriores hemos recorrido los **23 patrones de diseño clásicos del catálogo GoF (Gang of Four)**.

Hemos aprendido diferentes formas de resolver problemas relacionados con:

- La creación de objetos.
- La organización de clases y objetos.
- La comunicación entre componentes.
- La distribución de responsabilidades.
- La evolución del comportamiento.
- La reutilización del código.
- La extensibilidad y mantenibilidad del software.

Hemos estudiado tres grandes familias:

```text
PATRONES DE DISEÑO GoF
        │
        ├── Creacionales (5)
        │
        ├── Estructurales (7)
        │
        └── Comportamiento (11)

TOTAL: 23 patrones
```

Sin embargo, conocer todos estos patrones no significa necesariamente saber diseñar buen software.

Imaginemos que comenzamos un nuevo proyecto.

Podríamos pensar:

```text
Aquí utilizaré Singleton.

Aquí utilizaré Factory Method.

Aquí utilizaré Strategy.

Aquí utilizaré Observer.

Aquí utilizaré Builder.
```

Pero estaremos cometiendo un error si todavía no hemos analizado los problemas que debemos resolver.

Estamos seleccionando soluciones antes de conocer los problemas.

Y esto nos lleva a una de las preguntas más importantes de toda la serie:

> **¿Cómo podemos elegir el patrón de diseño adecuado para cada situación?**

También debemos plantearnos otra pregunta igualmente importante:

> **¿Realmente necesitamos aplicar algún patrón de diseño?**

Durante toda esta serie hemos insistido en una metodología:

```text
 PROBLEMA
    ↓
 CONTEXTO
    ↓
ALTERNATIVAS
    ↓
  PATRÓN
```

Nunca al revés.

En este capítulo aprenderemos a aplicar esa metodología de forma práctica.

---

# 🎯 Objetivos de aprendizaje

Al finalizar este capítulo deberías ser capaz de:

- Identificar problemas reales de diseño.
- Diferenciar síntomas de problemas estructurales.
- Analizar el contexto antes de seleccionar una solución.
- Identificar qué partes de un sistema pueden cambiar.
- Diferenciar problemas de creación, estructura y comportamiento.
- Seleccionar patrones según su intención.
- Comparar patrones que presentan estructuras similares.
- Analizar las ventajas y consecuencias de cada patrón.
- Utilizar los principios SOLID como apoyo en la toma de decisiones.
- Aplicar los principios KISS y YAGNI.
- Reconocer situaciones donde no necesitamos ningún patrón.
- Evitar el sobrediseño y la abstracción prematura.
- Evaluar el coste de introducir un patrón.
- Refactorizar código Java hacia un diseño basado en patrones.
- Justificar técnicamente las decisiones de diseño.
- Comprender que diferentes soluciones pueden ser igualmente válidas según el contexto.

---

# ❌ El problema

Imaginemos que estamos desarrollando una aplicación de comercio electrónico.

Nuestro sistema necesita gestionar:

```text
Usuarios
Productos
Pedidos
Pagos
Descuentos
Inventario
Envíos
Notificaciones
Facturas
```

Como conocemos los patrones de diseño, podríamos comenzar a asignarlos directamente:

```text
Usuarios       → Singleton
Productos      → Builder
Pedidos        → State
Pagos          → Strategy
Inventario     → Proxy
Notificaciones → Observer
Facturas       → Factory Method
```

Pero ¿están justificadas estas decisiones?

¿Sabemos realmente qué problemas existen?

¿Necesitamos todos esos patrones?

¿Estamos resolviendo problemas reales o intentando aplicar todo lo que hemos aprendido?

Un posible resultado sería:

```text
Muchas clases
    +
Muchas interfaces
    +
Muchas abstracciones
    +
Muchas dependencias
    =
Complejidad innecesaria
```

El problema no está en los patrones.

El problema está en aplicarlos sin una necesidad que los justifique.

---

# ⚠️ Conocer patrones no significa diseñar mejor

Podemos encontrar dos desarrolladores.

## Desarrollador A

Conoce los 23 patrones GoF.

Intenta utilizar el mayor número posible de patrones en cada proyecto.

```text
Singleton
Factory Method
Builder
Strategy
Observer
Mediator
Decorator
...
```

## Desarrollador B

También conoce los patrones.

Sin embargo, primero analiza:

```text
Requisitos
Responsabilidades
Dependencias
Cambios esperados
Complejidad
Costes
```

Y utiliza únicamente aquellos patrones que aportan valor.

La diferencia fundamental no es cuántos patrones conocen.

Es:

> **El criterio que utilizan para decidir cuándo aplicarlos.**

Un buen diseño no se mide por el número de patrones empleados.

Se mide por su capacidad para resolver los problemas del sistema de forma comprensible, mantenible y adecuada a su contexto.

---

# 🧩 Los patrones son herramientas, no objetivos

Podemos imaginar los patrones como una caja de herramientas.

```text
CAJA DE HERRAMIENTAS
        │
        ├── Singleton
        ├── Factory Method
        ├── Adapter
        ├── Decorator
        ├── Strategy
        ├── Observer
        ├── State
        └── ...
```

Un profesional no utiliza todas sus herramientas para resolver un problema.

Selecciona la que necesita.

En ocasiones necesita varias.

En otras ocasiones, ninguna herramienta especializada.

Con los patrones de diseño sucede exactamente lo mismo.

> **El objetivo no es aplicar patrones de diseño. El objetivo es construir software que resuelva adecuadamente un problema.**

---

# 💡 Motivación

Queremos desarrollar un proceso de razonamiento que nos permita responder preguntas como:

```text
¿Qué problema tengo?

¿Por qué aparece?

¿Qué parte del sistema cambia?

¿Qué responsabilidades están mezcladas?

¿Qué dependencias generan dificultades?

¿Qué soluciones existen?

¿Qué coste tiene cada solución?

¿Necesito realmente un patrón?
```

Una vez contestadas estas preguntas, podremos seleccionar una solución con mayor criterio.

---

# 🚀 La solución: una metodología de selección

No existe un algoritmo universal capaz de seleccionar automáticamente el mejor patrón para cualquier problema.

Sin embargo, podemos establecer una metodología que nos ayude a tomar decisiones.

Propondremos siete pasos:

```text
1. Identificar el problema
            ↓
2. Analizar el contexto
            ↓
3. Identificar qué cambia
            ↓
4. Clasificar el problema
            ↓
5. Comparar alternativas
            ↓
6. Evaluar costes y beneficios
            ↓
7. Implementar, probar y revisar
```

Esta metodología no pretende sustituir la experiencia del desarrollador.

Pretende ayudarle a organizar su razonamiento.

---

# 1️⃣ Identificar el problema real

Antes de seleccionar un patrón debemos identificar qué problema estamos intentando resolver.

Por ejemplo, encontramos:

```java
if (tipo.equals("A")) {
    // ...
} else if (tipo.equals("B")) {
    // ...
} else if (tipo.equals("C")) {
    // ...
}
```

Podríamos pensar inmediatamente:

```text
Muchos condicionales
        ↓
     Strategy
```

Pero esto sería demasiado precipitado.

Los condicionales podrían estar relacionados con:

- La creación de objetos.
- El estado interno de un objeto.
- La selección de algoritmos.
- La validación de peticiones.
- La aplicación de reglas de negocio.
- La interpretación de expresiones.

Dependiendo del problema, podríamos necesitar:

```text
Factory Method
Strategy
State
Chain of Responsibility
Interpreter
```

O posiblemente ninguno.

La primera regla será:

> **No debemos seleccionar un patrón únicamente por el aspecto que tiene nuestro código.**

Debemos comprender por qué existe ese código y qué dificultad está generando.

---

# 🔍 Síntoma vs. problema

Un síntoma es algo que podemos observar.

El problema es la causa que debemos resolver.

| Síntoma | Posible problema |
|---|---|
| Muchos `if/else` | Comportamientos variables |
| Muchos constructores | Creación compleja de objetos |
| Código duplicado | Algoritmos con estructura común |
| Muchas dependencias | Acoplamiento excesivo |
| Clases demasiado grandes | Responsabilidades mezcladas |
| Cambios frecuentes en varias clases | Abstracciones inadecuadas |
| Muchas referencias entre objetos | Coordinación distribuida |
| Dificultad para realizar pruebas | Dependencias difíciles de sustituir |
| Exceso de objetos similares | Consumo innecesario de memoria |
| Dificultad para restaurar estados | Ausencia de mecanismos de recuperación |

La presencia de un síntoma no implica necesariamente que necesitemos un patrón.

Por ejemplo, una clase grande podría necesitar simplemente dividirse en varias clases más cohesionadas.

---

# 2️⃣ Analizar el contexto

El mismo problema puede tener soluciones diferentes dependiendo del contexto.

Imaginemos que necesitamos seleccionar un método de pago.

## Contexto A - Aplicación sencilla

```text
2 métodos de pago
Pocos requisitos
Cambios poco frecuentes
```

Una solución directa podría resultar suficiente.

## Contexto B - Aplicación empresarial

```text
10 métodos de pago
Proveedores externos
Cambios frecuentes
Reglas diferentes
Pruebas independientes
```

En este caso, separar los algoritmos mediante Strategy podría aportar mucho valor.

El problema aparentemente es el mismo.

Pero el contexto cambia.

---

# 🧠 Factores que debemos analizar

Antes de seleccionar un patrón conviene estudiar:

| Factor | Pregunta |
|---|---|
| Requisitos | ¿Qué debe hacer realmente el sistema? |
| Variabilidad | ¿Qué partes cambian con frecuencia? |
| Complejidad | ¿Cuánto esfuerzo requiere comprender el código? |
| Extensibilidad | ¿Qué nuevas funcionalidades esperamos? |
| Acoplamiento | ¿Qué componentes dependen de otros? |
| Cohesión | ¿Las responsabilidades de cada clase están relacionadas? |
| Rendimiento | ¿La solución introduce costes relevantes? |
| Memoria | ¿Se crean demasiados objetos o copias? |
| Pruebas | ¿Podemos comprobar cada comportamiento independientemente? |
| Equipo | ¿El diseño será comprensible para otros desarrolladores? |
| Mantenimiento | ¿Qué coste tendrán los futuros cambios? |

Un patrón puede resultar excelente en un contexto y completamente innecesario en otro.

---

# 3️⃣ Identificar qué cambia

Uno de los principios fundamentales del diseño orientado a objetos es:

> **Identificar aquello que varía y encapsularlo.**

Muchos patrones de diseño existen precisamente para separar las partes variables de las partes que permanecen relativamente estables.

Por ejemplo:

```text
¿Qué cambia?
    │
    ├── El algoritmo          → Strategy
    ├── El estado             → State
    ├── El tipo de objeto     → Factory Method
    ├── La familia de objetos → Abstract Factory
    ├── La construcción       → Builder
    ├── La interfaz externa   → Adapter
    ├── Las operaciones       → Visitor
    ├── La coordinación       → Mediator
    └── El recorrido          → Iterator
```

Esta pregunta nos ayuda a encontrar la dimensión del diseño que necesitamos aislar.

---

# 📦 Ejemplo: qué permanece estable y qué cambia

Imaginemos un sistema de pagos.

Podemos identificar:

## Parte estable

```text
Existe un importe.
Se solicita un pago.
Se obtiene un resultado.
```

## Parte variable

```text
Pago mediante tarjeta.
Pago mediante PayPal.
Pago mediante Bizum.
Pago mediante transferencia.
```

Podemos representar esta separación mediante:

```text
   ProcesadorPago
          │
          ▼
   EstrategiaPago
          ▲
          │
    ┌─────┼───────┐
    │     │       │
Tarjeta PayPal  Bizum
```

El contexto permanece relativamente estable.

Los algoritmos de pago pueden evolucionar independientemente.

Esto nos orienta hacia Strategy.

---

# 4️⃣ Clasificar el problema

Una vez comprendido el problema, podemos identificar a qué familia pertenece.

Recordemos las tres categorías clásicas.

```text
                PROBLEMA
                    │
       ┌────────────┼────────────┐
       │            │            │
   CREACIÓN     ESTRUCTURA   COMPORTAMIENTO
       │            │            │
       ▼            ▼            ▼
 Creacionales  Estructurales  Comportamiento
```

Esta clasificación reduce el número de alternativas que necesitamos analizar.

No debemos considerarla una regla absoluta, porque un problema puede afectar a varias dimensiones.

Pero constituye un excelente punto de partida.

---

# 🏭 ¿Tengo un problema de creación?

Los patrones creacionales nos ayudan a gestionar cómo se crean los objetos.

Preguntas habituales:

```text
¿Cómo creo este objeto?

¿Qué implementación debo instanciar?

¿Cómo construyo un objeto complejo?

¿Cómo creo objetos relacionados?

¿Cómo reutilizo una instancia existente?
```

Si nuestro problema está relacionado principalmente con estas preguntas, debemos analizar los patrones creacionales.

---

# 📚 Guía de selección: patrones creacionales

| Patrón | Problema principal | Ejemplo |
|---|---|---|
| Singleton | Garantizar una única instancia dentro de un ámbito definido | Gestor de configuración |
| Factory Method | Delegar la creación de un producto concreto | Creación de notificaciones |
| Abstract Factory | Crear familias de objetos relacionados | Componentes gráficos Windows y Linux |
| Builder | Construir objetos complejos paso a paso | Construcción de informes |
| Prototype | Crear objetos a partir de otros existentes | Plantillas de documentos |

---

# 🏭 ¿Cuándo elegir Singleton?

## Pregunta principal

> ¿Necesitamos garantizar realmente una única instancia y proporcionar acceso a ella?

Por ejemplo:

```text
ConfiguracionAplicacion
```

Pero debemos valorar alternativas como:

```text
Inyección de dependencias
Gestión del ciclo de vida
Contenedores de objetos
```

No debemos utilizar Singleton únicamente porque varias clases necesiten acceder al mismo servicio.

---

# 🏭 ¿Cuándo elegir Factory Method?

## Pregunta principal

> ¿Queremos delegar en las subclases la decisión de qué objeto concreto crear?

Por ejemplo:

```text
NotificacionCreator
        │
        ├── EmailCreator
        └── SMSCreator
```

El patrón resulta útil cuando existe un proceso común que necesita crear productos cuya implementación concreta puede variar.

---

# 🏭 ¿Cuándo elegir Abstract Factory?

## Pregunta principal

> ¿Necesitamos crear familias completas de objetos relacionados y compatibles entre sí?

Por ejemplo:

```text
WindowsFactory
    ├── WindowsButton
    └── WindowsCheckbox

LinuxFactory
    ├── LinuxButton
    └── LinuxCheckbox
```

---

# 🏭 ¿Cuándo elegir Builder?

## Pregunta principal

> ¿Necesitamos construir un objeto complejo mediante diferentes pasos o configuraciones?

Por ejemplo:

```java
Informe informe = new InformeBuilder()
    .titulo("Informe anual")
    .autor("Departamento IT")
    .incluirGraficos(true)
    .incluirResumen(true)
    .build();
```

---

# 🏭 ¿Cuándo elegir Prototype?

## Pregunta principal

> ¿Resulta más conveniente crear un objeto copiando otro previamente configurado?

Por ejemplo:

```java
Documento copia = plantilla.clonar();
```

Debemos comprender qué estado puede compartirse y qué estado necesita copiarse de forma independiente.

---

# 🧱 ¿Tengo un problema de estructura?

Los patrones estructurales se centran en cómo organizamos y relacionamos clases y objetos.

Preguntas habituales:

```text
¿Cómo integro componentes incompatibles?

¿Cómo organizo objetos jerárquicamente?

¿Cómo añado funcionalidades?

¿Cómo simplifico un subsistema?

¿Cómo controlo el acceso a un objeto?

¿Cómo reduzco el consumo de memoria?
```

---

# 📚 Guía de selección: patrones estructurales

| Patrón | Problema principal | Ejemplo |
|---|---|---|
| Adapter | Integrar interfaces incompatibles | Integración de una API externa |
| Bridge | Separar abstracción e implementación | Dispositivos y controles remotos |
| Composite | Representar objetos y composiciones uniformemente | Sistema de archivos |
| Decorator | Añadir responsabilidades dinámicamente | Cafés con ingredientes adicionales |
| Facade | Simplificar el acceso a un subsistema complejo | Proceso de compra online |
| Flyweight | Compartir estado común entre numerosos objetos | Árboles de un videojuego |
| Proxy | Controlar el acceso a otro objeto | Carga diferida de imágenes |

---

# 🧱 ¿Cuándo elegir Adapter?

Cuando tenemos:

```text
Interfaz esperada
        ≠
Interfaz disponible
```

Y queremos reutilizar un componente existente sin modificarlo.

```text
 Cliente
    ↓
 Adapter
    ↓
Componente externo
```

---

# 🧱 ¿Cuándo elegir Bridge?

Cuando existen dos dimensiones que necesitan evolucionar independientemente.

Por ejemplo:

```text
Abstracción
    ├── Control básico
    └── Control avanzado

Implementación
    ├── Televisión
    └── Radio
```

Queremos evitar crear una clase para cada combinación posible.

---

# 🧱 ¿Cuándo elegir Composite?

Cuando necesitamos representar:

```text
Objetos individuales
        +
Grupos de objetos
```

mediante un contrato común.

Por ejemplo:

```text
Directorio
    ├── Archivo
    ├── Archivo
    └── Directorio
          ├── Archivo
          └── Archivo
```

---

# 🧱 ¿Cuándo elegir Decorator?

Cuando necesitamos añadir responsabilidades a objetos mediante composición.

Por ejemplo:

```text
Café
  ↓
Leche
  ↓
Chocolate
  ↓
 Nata
```

Cada decorador añade comportamiento sin modificar la clase original.

---

# 🧱 ¿Cuándo elegir Facade?

Cuando tenemos un subsistema complejo y queremos ofrecer una interfaz más sencilla.

```text
 Cliente
    ↓
TiendaFacade
    │
    ├── Inventario
    ├── Pagos
    ├── Envíos
    └── Notificaciones
```

---

# 🧱 ¿Cuándo elegir Flyweight?

Cuando existen numerosos objetos que comparten parte de su estado.

Por ejemplo:

```text
100.000 árboles
```

que comparten:

```text
Textura
Modelo
Tipo de árbol
```

No debemos aplicarlo sin comprobar que el ahorro de recursos justifica su complejidad.

---

# 🧱 ¿Cuándo elegir Proxy?

Cuando queremos controlar el acceso a un objeto.

Por ejemplo:

```text
Carga diferida
Control de permisos
Acceso remoto
Caché
```

El Proxy proporciona normalmente el mismo contrato que el objeto representado.

---

# 🔄 ¿Tengo un problema de comportamiento?

Los patrones de comportamiento se centran en la comunicación, distribución de responsabilidades y colaboración entre objetos.

Preguntas habituales:

```text
¿Cómo intercambio algoritmos?

¿Cómo notifico cambios?

¿Cómo encapsulo acciones?

¿Cómo gestiono estados?

¿Cómo coordino objetos?

¿Cómo recorro colecciones?

¿Cómo interpreto expresiones?
```

---

# 📚 Guía de selección: patrones de comportamiento

| Patrón | Problema principal | Ejemplo |
|---|---|---|
| Strategy | Intercambiar algoritmos o comportamientos | Métodos de pago |
| Observer | Notificar cambios a varios interesados | Avisos de disponibilidad |
| Command | Encapsular peticiones como objetos | Acciones de un control remoto |
| State | Cambiar comportamiento según el estado interno | Ciclo de vida de un pedido |
| Template Method | Definir un algoritmo con pasos personalizables | Procesamiento de documentos |
| Chain of Responsibility | Pasar peticiones por una cadena de manejadores | Validación de solicitudes |
| Mediator | Centralizar la coordinación entre objetos | Aplicación de chat |
| Memento | Guardar y restaurar estados | Historial de un editor |
| Iterator | Recorrer elementos sin exponer su estructura | Biblioteca digital |
| Visitor | Añadir operaciones sobre tipos de elementos estables | Exportación de documentos |
| Interpreter | Representar y evaluar expresiones de un lenguaje | Motor de reglas lógicas |

---

# 🔄 ¿Cuándo elegir Strategy?

Cuando necesitamos intercambiar diferentes algoritmos para resolver una misma tarea.

```text
Misma necesidad
       ↓
Diferentes formas de resolverla
```

---

# 🔄 ¿Cuándo elegir Observer?

Cuando un cambio debe comunicarse automáticamente a varios objetos interesados.

```text
Cambio de estado
       ↓
Notificar a los interesados
```

---

# 🔄 ¿Cuándo elegir Command?

Cuando necesitamos representar una acción como un objeto independiente.

```text
Ejecutar
Encolar
Registrar
Programar
Deshacer
```

---

# 🔄 ¿Cuándo elegir State?

Cuando el comportamiento de un objeto depende significativamente de su estado interno.

```text
 CREADO
    ↓
 PAGADO
    ↓
 ENVIADO
    ↓
ENTREGADO
```

---

# 🔄 ¿Cuándo elegir Template Method?

Cuando varios algoritmos comparten una estructura común, pero algunos pasos deben personalizarse.

```text
 Cargar
    ↓
 Validar
    ↓
Procesar ← variable
    ↓
 Guardar
```

---

# 🔄 ¿Cuándo elegir Chain of Responsibility?

Cuando una petición puede pasar por diferentes manejadores que deciden procesarla, rechazarla o continuar.

```text
Petición
    ↓
Handler A
    ↓
Handler B
    ↓
Handler C
```

---

# 🔄 ¿Cuándo elegir Mediator?

Cuando varios objetos necesitan coordinarse y sus dependencias directas están complicando el diseño.

```text
A ─┐
B ─┤
C ─┼── Mediator
D ─┘
```

---

# 🔄 ¿Cuándo elegir Memento?

Cuando necesitamos capturar y restaurar estados anteriores sin exponer innecesariamente la representación interna del objeto.

```text
Guardar estado
      ↓
  Modificar
      ↓
  Restaurar
```

---

# 🔄 ¿Cuándo elegir Iterator?

Cuando necesitamos recorrer una colección sin conocer su representación interna.

```java
while (iterator.hasNext()) {
    iterator.next();
}
```

En Java debemos considerar primero las implementaciones existentes de `Iterator` e `Iterable`.

---

# 🔄 ¿Cuándo elegir Visitor?

Cuando necesitamos añadir nuevas operaciones sobre una estructura cuyos tipos permanecen relativamente estables.

```text
Elementos estables
       +
Operaciones variables
```

---

# 🔄 ¿Cuándo elegir Interpreter?

Cuando necesitamos representar y evaluar expresiones de un pequeño lenguaje con una gramática definida.

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

---

# 5️⃣ Comparar alternativas

Identificar una familia de patrones no significa que ya hayamos encontrado la solución definitiva.

Muchos patrones pueden presentar estructuras similares.

Incluso pueden utilizar conceptos comunes como:

```text
Interfaces
Composición
Herencia
Delegación
Polimorfismo
```

La diferencia fundamental se encuentra en:

> **La intención del patrón.**

Por eso debemos comparar qué problema intenta resolver cada alternativa.

---

# 🆚 Strategy vs. State

Ambos pueden presentar una estructura muy similar.

```text
Context
   │
   ▼
Interfaz
   ▲
   │
Implementaciones concretas
```

Sin embargo, su intención es diferente.

| Strategy | State |
|---|---|
| Intercambia algoritmos | Cambia comportamiento según estado |
| Representa alternativas | Representa etapas de un ciclo de vida |
| El cliente o contexto selecciona la estrategia | El contexto mantiene el estado actual |
| No necesita transiciones | Puede gestionar transiciones |

## Ejemplo

Si queremos pagar mediante:

```text
Tarjeta
PayPal
Bizum
```

podríamos utilizar Strategy.

Si queremos gestionar:

```text
Creado
Pagado
Enviado
Cancelado
```

podríamos utilizar State.

```text
STRATEGY → ¿Cómo quiero hacerlo?

STATE → ¿Cómo debo comportarme ahora?
```

---

# 🆚 Strategy vs. Template Method

| Strategy | Template Method |
|---|---|
| Composición | Herencia |
| Intercambia algoritmos | Personaliza pasos |
| Puede cambiar en ejecución | Mantiene el esqueleto del algoritmo |
| Favorece flexibilidad | Favorece reutilización de un flujo común |

Pregunta fundamental:

```text
¿Cambia el algoritmo completo?
        ↓
     Strategy
```

```text
¿Se mantiene el proceso general
pero cambian algunos pasos?
        ↓
  Template Method
```

---

# 🆚 Factory Method vs. Abstract Factory vs. Builder

| Patrón | Intención |
|---|---|
| Factory Method | Delegar la creación de un producto |
| Abstract Factory | Crear familias de productos relacionados |
| Builder | Construir objetos complejos mediante pasos |

Podemos recordarlo:

```text
FACTORY METHOD
    ↓
¿Qué objeto concreto debo crear?
```

```text
ABSTRACT FACTORY
    ↓
¿Qué familia de objetos debo crear?
```

```text
BUILDER
    ↓
¿Cómo construyo este objeto complejo?
```

---

# 🆚 Builder vs. Prototype

| Builder | Prototype |
|---|---|
| Construye un objeto | Copia un objeto |
| Configuración mediante pasos | Parte de una instancia existente |
| Útil para objetos complejos | Útil para configuraciones reutilizables |
| Controla el proceso de construcción | Controla la semántica de copia |

Pregunta fundamental:

> ¿Queremos construir un objeto desde cero o reutilizar una configuración existente?

---

# 🆚 Adapter vs. Decorator vs. Proxy

Estos tres patrones pueden utilizar un objeto que envuelve a otro.

```text
 Cliente
    ↓
 Wrapper
    ↓
 Objeto
```

Pero persiguen objetivos diferentes.

| Patrón | Intención |
|---|---|
| Adapter | Adaptar una interfaz |
| Decorator | Añadir comportamiento |
| Proxy | Controlar el acceso |

Podemos resumirlo:

```text
ADAPTER   → Compatibilidad

DECORATOR → Extensión

PROXY     → Control de acceso
```

La similitud estructural no significa que sean intercambiables.

---

# 🆚 Adapter vs. Facade

| Adapter | Facade |
|---|---|
| Adapta una interfaz existente | Simplifica un subsistema |
| Resuelve incompatibilidad | Reduce complejidad visible |
| Trabaja normalmente con un componente | Puede coordinar múltiples componentes |
| Traduce operaciones | Proporciona operaciones de alto nivel |

```text
ADAPTER → Hablar el mismo idioma.

FACADE → Ofrecer una puerta de entrada sencilla.
```

---

# 🆚 Bridge vs. Strategy

Ambos pueden utilizar composición para separar responsabilidades.

| Bridge | Strategy |
|---|---|
| Separa abstracción e implementación | Encapsula algoritmos intercambiables |
| Patrón estructural | Patrón de comportamiento |
| Permite evolucionar dos dimensiones | Permite variar una forma de actuar |
| Busca evitar combinaciones de jerarquías | Busca intercambiar algoritmos |

La diferencia se encuentra en el problema que estamos intentando resolver.

---

# 🆚 Observer vs. Mediator

| Observer | Mediator |
|---|---|
| Notifica cambios | Coordina interacciones |
| Comunicación uno-a-muchos | Coordinación entre múltiples participantes |
| Los observadores reaccionan | El mediador aplica reglas de coordinación |
| Distribuye notificaciones | Centraliza interacciones |

```text
OBSERVER
    ↓
¿Quién debe enterarse de lo ocurrido?
```

```text
MEDIATOR
    ↓
¿Cómo deben coordinarse estos objetos?
```

---

# 🆚 Facade vs. Mediator

Ambos pueden actuar como un punto central.

Pero no buscan lo mismo.

```text
FACADE
    ↓
Simplifica el acceso desde fuera.
```

```text
MEDIATOR
    ↓
Coordina las interacciones internas.
```

Una fachada normalmente ofrece operaciones sencillas al cliente.

Un mediador regula la colaboración entre participantes que conocen su contrato.

---

# 🆚 Command vs. Memento

Ambos pueden colaborar para implementar Undo.

| Command | Memento |
|---|---|
| Encapsula una acción | Captura un estado |
| Puede ejecutar una operación inversa | Restaura una instantánea |
| Representa qué hicimos | Representa cómo estaba un objeto |

```text
COMMAND → ¿Qué operación ejecuté?

MEMENTO → ¿Cómo estaba antes?
```

Podemos utilizar uno, el otro o ambos según el problema.

---

# 🆚 Iterator vs. Visitor

| Iterator | Visitor |
|---|---|
| Recorre elementos | Realiza operaciones sobre elementos |
| Controla el avance | Encapsula operaciones |
| Oculta la estructura de almacenamiento | Trabaja con diferentes tipos de elementos |

```text
ITERATOR → ¿Cómo recorro?

VISITOR → ¿Qué hago con cada elemento?
```

---

# 🆚 Composite vs. Interpreter

| Composite | Interpreter |
|---|---|
| Organiza objetos jerárquicamente | Representa reglas de un lenguaje |
| Permite tratar hojas y grupos uniformemente | Evalúa expresiones |
| Patrón estructural | Patrón de comportamiento |

Interpreter utiliza frecuentemente estructuras similares a Composite para representar árboles de expresiones.

Sin embargo, su intención principal es interpretar su significado.

---

# 🆚 Chain of Responsibility vs. Decorator

| Chain of Responsibility | Decorator |
|---|---|
| Encadena posibles manejadores | Envuelve componentes |
| Puede detener el procesamiento | Normalmente delega en el componente |
| Distribuye responsabilidades de procesamiento | Añade responsabilidades al componente |

```text
CHAIN → ¿Quién procesa la petición?

DECORATOR → ¿Qué comportamiento adicional incorporo?
```

---

# 6️⃣ Evaluar costes y beneficios

Todo patrón de diseño tiene consecuencias.

Introducir un patrón puede proporcionarnos:

```text
Flexibilidad
Extensibilidad
Reutilización
Bajo acoplamiento
Separación de responsabilidades
```

Pero también puede introducir:

```text
Más clases
Más interfaces
Más objetos
Más niveles de indirección
Más complejidad
Más esfuerzo inicial
```

Por tanto, debemos analizar si los beneficios compensan los costes.

---

# ⚖️ Coste de aplicar un patrón

Podemos evaluar diferentes dimensiones.

| Dimensión | Pregunta |
|---|---|
| Complejidad inicial | ¿Cuánto código adicional necesitamos? |
| Mantenibilidad | ¿Facilitará los cambios futuros? |
| Extensibilidad | ¿Podremos incorporar nuevas funcionalidades? |
| Legibilidad | ¿Será más fácil comprender el sistema? |
| Rendimiento | ¿Introducirá costes relevantes de ejecución? |
| Memoria | ¿Necesitará objetos o estructuras adicionales? |
| Pruebas | ¿Facilitará las pruebas automatizadas? |
| Aprendizaje | ¿El equipo conoce y comprende la solución? |

La decisión no debería basarse únicamente en si un patrón es conocido o popular.

---

# 📊 Matriz de decisión

Podemos construir una matriz sencilla para comparar alternativas.

Imaginemos un sistema de pagos en el que esperamos incorporar frecuentemente nuevos proveedores.

Tenemos tres alternativas:

```text
A. Condicionales

B. Strategy

C. Framework especializado de pagos
```

Asignaremos una valoración ilustrativa entre 1 y 5, donde 5 representa la opción más favorable respecto a cada criterio.

| Criterio | Peso | Condicionales | Strategy | Framework |
|---|---:|---:|---:|---:|
| Simplicidad inicial | 20 % | 5 | 4 | 2 |
| Extensibilidad | 25 % | 2 | 5 | 5 |
| Mantenibilidad | 25 % | 2 | 5 | 4 |
| Facilidad de pruebas | 15 % | 3 | 5 | 4 |
| Coste de implementación | 15 % | 5 | 4 | 2 |
| **Resultado ponderado** | **100 %** | **3,20** | **4,65** | **3,55** |

En este escenario, Strategy podría ser una opción adecuada.

Sin embargo, si nuestro proyecto fuera pequeño y no esperásemos cambios, la valoración podría ser completamente diferente.

**Importante:** estas puntuaciones son hipotéticas y sirven como ejemplo didáctico. No representan mediciones reales ni resultados de rendimiento.

> Una matriz de decisión nos ayuda a explicitar nuestros criterios, pero no sustituye el razonamiento técnico.

---

# 7️⃣ Implementar, probar y revisar

Una vez seleccionada la solución, debemos comprobar que realmente resuelve el problema.

```text
Diseñar
    ↓
Implementar
    ↓
Probar
    ↓
Evaluar
    ↓
Refactorizar
```

No basta con que el resultado tenga la estructura de un patrón.

Debemos comprobar:

- Que el comportamiento sigue siendo correcto.
- Que las responsabilidades están mejor distribuidas.
- Que los cambios esperados son más fáciles de implementar.
- Que no hemos introducido dependencias innecesarias.
- Que las pruebas resultan más sencillas.
- Que la complejidad adicional está justificada.

Si el patrón no aporta los beneficios esperados, debemos reconsiderar nuestra decisión.

Los patrones no son compromisos irreversibles.

---

# 📊 Diagrama de decisión mediante UML

Podemos representar nuestra metodología mediante un diagrama de actividad de PlantUML.

![Diagrama UML](./imagenes/UML.png)

Este diagrama representa una guía orientativa.

No todos los problemas pertenecen exclusivamente a una categoría.

Además, algunos problemas pueden requerir soluciones que no forman parte del catálogo GoF.

---

# ☕ Caso práctico en Java - Sistema de pagos

Vamos a aplicar nuestra metodología a un ejemplo realista.

Imaginemos que estamos desarrollando una tienda online.

Inicialmente solo aceptamos:

```text
Tarjeta bancaria
```

Posteriormente incorporamos:

```text
PayPal
Bizum
Transferencia bancaria
```

Cada método de pago puede tener un proceso diferente.

---

# ❌ Primera solución - Código directo

Podríamos implementar:

```java
import java.math.BigDecimal;

public class ProcesadorPago {

    public void pagar(String metodo, BigDecimal cantidad) {

        switch (metodo) {

            case "TARJETA":
                System.out.println("Pago con tarjeta: " + cantidad + " €");
                break;

            case "PAYPAL":
                System.out.println("Pago con PayPal: " + cantidad + " €");
                break;

            case "BIZUM":
                System.out.println("Pago con Bizum: " + cantidad + " €");
                break;

            default:
                throw new IllegalArgumentException("Método de pago no soportado");
        }
    }
}
```

Esta implementación funciona.

Y para un ejemplo pequeño podría ser perfectamente razonable.

No debemos afirmar que utilizar un `switch` constituye automáticamente un mal diseño.

---

# 📈 El problema comienza a crecer

Ahora imaginemos que cada método necesita incorporar:

```text
Validaciones propias
Configuraciones diferentes
Servicios externos
Tratamiento de errores
Reglas de procesamiento
Pruebas específicas
```

Nuestra clase podría evolucionar hacia:

```text
ProcesadorPago
    │
    ├── validarTarjeta()
    ├── procesarTarjeta()
    ├── configurarPayPal()
    ├── procesarPayPal()
    ├── validarBizum()
    ├── procesarBizum()
    └── ...
```

Cada nuevo método de pago puede obligarnos a modificar la misma clase.

Ahora sí tenemos una dificultad de diseño que merece ser analizada.

---

# 🔍 Aplicamos nuestra metodología

## Paso 1 — Identificar el problema

La lógica de diferentes métodos de pago está concentrada en una sola clase.

## Paso 2 — Analizar el contexto

Esperamos incorporar nuevos proveedores de pago.

Cada proveedor tendrá sus propias reglas.

## Paso 3 — Identificar qué cambia

Cambia:

```text
El algoritmo de pago
```

Permanece relativamente estable:

```text
La solicitud de realizar un pago
```

## Paso 4 — Clasificar el problema

Estamos ante un problema de:

```text
COMPORTAMIENTO
```

## Paso 5 — Comparar alternativas

Podríamos considerar:

| Alternativa | Evaluación |
|---|---|
| `switch` | Sencillo, pero concentra las variantes |
| Factory Method | Resuelve principalmente la creación |
| State | No estamos modelando un ciclo de vida |
| Command | No necesitamos almacenar peticiones ejecutables |
| Strategy | Permite encapsular algoritmos intercambiables |

## Paso 6 — Evaluar costes y beneficios

Strategy introduce nuevas clases e interfaces.

Pero nos permite separar los comportamientos que esperamos que evolucionen independientemente.

## Paso 7 — Implementar y comprobar

Seleccionaremos:

```text
STRATEGY
```

---

# ✅ Implementación seleccionada - Strategy

## EstrategiaPago.java

```java
import java.math.BigDecimal;

public interface EstrategiaPago {

    void pagar(BigDecimal cantidad);
}
```

Definimos un contrato común para los métodos de pago.

---

# 💳 PagoTarjeta.java

```java
import java.math.BigDecimal;

public class PagoTarjeta implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago con tarjeta: " + cantidad + " €");
    }
}
```

---

# 💻 PagoPayPal.java

```java
import java.math.BigDecimal;

public class PagoPayPal implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago con PayPal: " + cantidad + " €");
    }
}
```

---

# 📱 PagoBizum.java

```java
import java.math.BigDecimal;

public class PagoBizum implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago con Bizum: " + cantidad + " €");
    }
}
```

---

# ⚙️ ProcesadorPago.java

```java
import java.math.BigDecimal;
import java.util.Objects;

public class ProcesadorPago {

    private EstrategiaPago estrategia;

    public ProcesadorPago(EstrategiaPago estrategia) {
        setEstrategia(estrategia);
    }

    public void setEstrategia(EstrategiaPago estrategia) {
        this.estrategia = Objects.requireNonNull(estrategia);
    }

    public void procesar(BigDecimal cantidad) {

        Objects.requireNonNull(cantidad);

        if (cantidad.signum() <= 0) {
            throw new IllegalArgumentException("El importe debe ser positivo");
        }

        estrategia.pagar(cantidad);
    }
}
```

Observa que `ProcesadorPago` ya no necesita conocer:

```text
Tarjeta
PayPal
Bizum
```

Depende únicamente de:

```java
EstrategiaPago
```

Además, mantiene la responsabilidad de validar las condiciones generales de la operación.

Cada estrategia se encarga de su comportamiento específico.

---

# ▶️ Main.java

```java
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        ProcesadorPago procesador = new ProcesadorPago(new PagoTarjeta());

        procesador.procesar(new BigDecimal("100.00"));

        procesador.setEstrategia(new PagoPayPal());

        procesador.procesar(new BigDecimal("150.00"));

        procesador.setEstrategia(new PagoBizum());

        procesador.procesar(new BigDecimal("75.00"));
    }
}
```

---

# 📤 Salida esperada

```text
Pago con tarjeta: 100.00 €
Pago con PayPal: 150.00 €
Pago con Bizum: 75.00 €
```

Hemos conseguido separar los algoritmos de pago del contexto que los utiliza.

**Nota:** este ejemplo es exclusivamente didáctico. Simula el procesamiento de pagos mediante mensajes por consola. No realiza transacciones reales. Un sistema de producción necesitaría, entre otros aspectos, integración segura con proveedores, gestión de resultados, errores, moneda, idempotencia y confirmación de operaciones.

Utilizamos `BigDecimal` en lugar de `double` para representar importes decimales de forma más adecuada.

---

# 📊 Diagrama UML de la solución

![Diagrama UML 2](./imagenes/UML2.png)

---

# 🔄 Antes y después

## ❌ Antes

```text
ProcesadorPago
    │
    ├── switch
    │     ├── TARJETA
    │     ├── PAYPAL
    │     └── BIZUM
    │
    └── Lógica de todos los pagos
```

Características:

- Una clase concentra las diferentes variantes.
- Incorporar un método implica modificar el procesador.
- Los comportamientos pueden crecer dentro de la misma clase.

## ✅ Después

```text
ProcesadorPago
       │
       ▼
EstrategiaPago
       ▲
       │
 ┌─────┼─────────┐
 │     │         │
Tarjeta PayPal  Bizum
```

Características:

- Cada algoritmo tiene su propia clase.
- El procesador depende de una abstracción.
- Podemos probar los algoritmos independientemente.
- Podemos añadir nuevas estrategias sin modificar el procesador.

Sin embargo, ahora tenemos más clases.

El patrón está justificado si esta separación facilita la evolución del sistema.

---

# 🧪 Comprobación de la solución

No debemos limitarnos a comprobar que el código funciona.

También debemos verificar que el diseño responde mejor a los cambios.

Supongamos que necesitamos añadir:

```text
Transferencia bancaria
```

Creamos una nueva estrategia.

## PagoTransferencia.java

```java
import java.math.BigDecimal;

public class PagoTransferencia implements EstrategiaPago {

    @Override
    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago mediante transferencia: " + cantidad + " €");
    }
}
```

Podemos utilizarla:

```java
procesador.setEstrategia(new PagoTransferencia());

procesador.procesar(new BigDecimal("200.00"));
```

No necesitamos modificar:

```text
ProcesadorPago
EstrategiaPago
PagoTarjeta
PagoPayPal
PagoBizum
```

Únicamente incorporamos una nueva implementación y configuramos su utilización.

Esto demuestra una de las ventajas que buscábamos:

> **Añadir nuevos comportamientos sin modificar el contexto que los ejecuta.**

---

# 🧪 Prueba automatizada del contexto

También podemos comprobar el comportamiento del procesador utilizando una estrategia de prueba.

```java
import java.math.BigDecimal;

public class PruebaProcesadorPago {

    private static class PagoPrueba implements EstrategiaPago {

        private BigDecimal importeRecibido;

        @Override
        public void pagar(BigDecimal cantidad) {

            importeRecibido = cantidad;
        }
    }

    public static void main(String[] args) {

        PagoPrueba estrategia = new PagoPrueba();

        ProcesadorPago procesador = new ProcesadorPago(estrategia);

        BigDecimal importe = new BigDecimal("100.00");

        procesador.procesar(importe);

        if (!importe.equals(estrategia.importeRecibido)) {

            throw new AssertionError("El importe no se ha delegado correctamente");
        }

        try {

            procesador.procesar(new BigDecimal("-10.00"));

            throw new AssertionError("No se ha rechazado el importe negativo");

        } catch (IllegalArgumentException esperada) {

            // Comportamiento correcto.
        }

        System.out.println("Todas las comprobaciones superadas");
    }
}
```

Esta prueba no necesita conectarse a ningún proveedor de pagos.

Podemos sustituir la implementación concreta por una estrategia de prueba.

En un proyecto real podríamos realizar estas comprobaciones mediante JUnit.

---

# ⚠️ ¿Y si no necesitamos Strategy?

Imaginemos ahora que nuestra aplicación únicamente permite:

```text
Pago con tarjeta
```

Y sabemos que no existen requisitos para incorporar otros proveedores.

Podríamos escribir:

```java
import java.math.BigDecimal;

public class ProcesadorPago {

    public void pagar(BigDecimal cantidad) {

        System.out.println("Pago con tarjeta: " + cantidad + " €");
    }
}
```

Esta solución puede resultar suficiente.

Crear:

```text
EstrategiaPago
AbstractEstrategiaPago
PagoTarjeta
PagoFactory
PagoManager
PagoProvider
```

sin una necesidad real podría añadir complejidad innecesaria.

No debemos interpretar esta situación como una prohibición de utilizar abstracciones.

Puede haber otros motivos legítimos para introducirlas, como aislar una API externa o facilitar las pruebas.

Pero siempre debemos poder justificar la decisión.

---

# 🧠 El mejor patrón puede ser no aplicar ninguno

Esta es una de las conclusiones más importantes del capítulo.

Imaginemos:

```java
public boolean esMayorEdad(int edad) {

    return edad >= 18;
}
```

No necesitamos automáticamente:

```text
MayorEdadStrategy
ValidacionEdadFactory
EdadExpression
EdadValidationHandler
```

La solución directa es:

```text
Clara
Comprensible
Fácil de probar
Fácil de mantener
```

Por tanto, no necesitamos añadir un patrón especializado.

> **No introducir una abstracción innecesaria también es una decisión de diseño.**

---

# 🏗️ Caso de uso global - Comercio electrónico

Vamos a ampliar nuestro ejemplo.

Imaginemos que aparecen diferentes problemas dentro de la misma aplicación.

Cada uno debe analizarse independientemente.

---

## Problema 1 - Diferentes métodos de pago

```text
Tarjeta
PayPal
Bizum
Transferencia
```

¿Qué cambia?

```text
El algoritmo de pago.
```

Posible patrón:

**Strategy**

---

## Problema 2 - Integrar una API bancaria externa

Nuestro sistema espera:

```java
pagar(cantidad);
```

Pero una biblioteca externa proporciona:

```java
executeTransaction(...);
```

¿Qué problema tenemos?

```text
Interfaces incompatibles.
```

Posible patrón:

**Adapter**

---

## Problema 3 - Gestionar el ciclo de vida de un pedido

```text
CREADO
PAGADO
ENVIADO
ENTREGADO
CANCELADO
```

¿Qué cambia?

```text
El comportamiento permitido
según el estado.
```

Posible patrón:

**State**

---

## Problema 4 - Notificar cambios de stock

Cuando un producto vuelve a estar disponible queremos:

```text
Enviar emails
Actualizar estadísticas
Enviar notificaciones push
```

¿Qué necesitamos?

```text
Notificar a varios interesados.
```

Posible patrón:

**Observer**

---

## Problema 5 - Simplificar el proceso de compra

Realizar un pedido requiere coordinar:

```text
Inventario
Pago
Envío
Notificaciones
```

¿Qué problema tenemos?

```text
Un subsistema complejo
que queremos simplificar.
```

Posible patrón:

**Facade**

---

## Problema 6 - Validar una solicitud

Una petición debe pasar por:

```text
Autenticación
Autorización
Validación
Control antifraude
```

¿Qué necesitamos?

```text
Una cadena de manejadores.
```

Posible patrón:

**Chain of Responsibility**

---

## Problema 7 - Construir informes complejos

Un informe puede incluir:

```text
Título
Autor
Tablas
Gráficos
Resumen
Anexos
```

¿Qué problema tenemos?

```text
Construcción de objetos
con diferentes configuraciones.
```

Posible patrón:

**Builder**

---

## Problema 8 - Aplicar servicios adicionales

Un envío puede incorporar:

```text
Envío urgente
Seguro
Embalaje especial
```

Si necesitamos combinar estos servicios dinámicamente alrededor de un contrato común, podríamos utilizar:

**Decorator**

Pero si únicamente debemos sumar unos pocos importes adicionales, quizá sea suficiente una estructura de datos con un cálculo directo.

---

# 📊 Resumen del caso práctico

| Problema | Intención | Patrón candidato |
|---|---|---|
| Diferentes métodos de pago | Intercambiar algoritmos | Strategy |
| API bancaria incompatible | Adaptar interfaces | Adapter |
| Ciclo de vida del pedido | Comportamiento por estado | State |
| Cambios de stock | Notificar interesados | Observer |
| Proceso de compra complejo | Simplificar acceso | Facade |
| Validaciones encadenadas | Distribuir procesamiento | Chain of Responsibility |
| Construcción de informes | Construir objetos complejos | Builder |
| Servicios adicionales combinables | Añadir responsabilidades | Decorator |

Observa que no hemos comenzado diciendo:

```text
Quiero utilizar ocho patrones.
```

Hemos comenzado identificando:

```text
Ocho problemas diferentes.
```

Y para cada problema hemos considerado una posible solución.

Estos patrones son candidatos independientes. Todavía no hemos decidido que todos deban coexistir dentro de la arquitectura final.

Cómo combinarlos será el objetivo del próximo capítulo.

---

# 🧠 Principios antes que patrones

En el Capítulo 3 estudiamos la importancia de los principios de diseño.

Los patrones no sustituyen estos principios.

Al contrario, muchos patrones nos ayudan a aplicarlos.

Recordemos algunos de los más importantes.

---

# 🧱 SOLID

## S - Single Responsibility Principle

Una clase debería tener una responsabilidad cohesionada y una razón principal para cambiar.

Podemos preguntarnos:

> ¿Esta clase está acumulando responsabilidades que deberían evolucionar independientemente?

Patrones como Strategy, Visitor o Chain of Responsibility pueden ayudarnos a distribuir determinadas responsabilidades.

---

## O - Open/Closed Principle

Queremos favorecer la extensión sin modificar continuamente código estable.

Podemos preguntarnos:

> ¿Cada nueva funcionalidad nos obliga a modificar las mismas clases?

Strategy, Decorator y Factory Method pueden ayudar en determinados escenarios.

Sin embargo, ningún patrón garantiza por sí solo el cumplimiento de este principio en todas las dimensiones del sistema.

---

## L - Liskov Substitution Principle

Las implementaciones de una abstracción deben poder sustituirse respetando su contrato de comportamiento.

Podemos preguntarnos:

> ¿Todas las implementaciones cumplen realmente las expectativas del cliente?

Por ejemplo, todas las implementaciones de `EstrategiaPago` deberían respetar el contrato acordado para realizar un pago.

No basta con implementar los mismos métodos.

---

## I - Interface Segregation Principle

Es preferible utilizar interfaces ajustadas a las necesidades de sus clientes.

Podemos preguntarnos:

> ¿Estamos obligando a una clase a implementar operaciones que no necesita?

Introducir un patrón no justifica crear interfaces gigantescas.

---

## D - Dependency Inversion Principle

Las políticas de alto nivel no deberían quedar innecesariamente acopladas a detalles concretos de implementación.

En nuestro ejemplo:

```java
private EstrategiaPago estrategia;
```

en lugar de:

```java
private PagoTarjeta pagoTarjeta;
```

Esto facilita sustituir la implementación del comportamiento.

Pero también debemos cuidar la dirección de las dependencias y el diseño de las abstracciones.

---

# 🎯 KISS - Keep It Simple

Este principio nos recuerda que debemos evitar complejidad innecesaria.

```text
Solución sencilla
        +
Requisitos satisfechos
        =
Buena candidata
```

No debemos añadir un patrón cuando una solución directa resulta más clara y suficiente.

---

# 🚫 YAGNI - You Aren't Gonna Need It

No debemos implementar funcionalidades o mecanismos de extensión únicamente porque imaginamos que podrían resultar útiles algún día.

Por ejemplo:

```text
Hoy tenemos un método de pago.

Quizá dentro de diez años
tengamos cincuenta.
```

Esta posibilidad, por sí sola, no justifica diseñar una arquitectura excesivamente compleja.

Debemos distinguir entre:

```text
Cambios razonablemente previstos
```

y:

```text
Cambios puramente hipotéticos
```

---

# ♻️ DRY - Don't Repeat Yourself

La duplicación de conocimiento y reglas puede dificultar el mantenimiento.

Patrones como Template Method pueden ayudarnos a centralizar procesos comunes.

Pero debemos tener cuidado.

Dos fragmentos de código similares no representan necesariamente la misma responsabilidad.

Una abstracción incorrecta puede ser más difícil de mantener que cierta duplicación temporal.

---

# 🔗 Bajo acoplamiento y alta cohesión

Un diseño mantenible intenta conseguir:

```text
BAJO ACOPLAMIENTO
        +
ALTA COHESIÓN
```

## Bajo acoplamiento

Reducir dependencias innecesarias entre componentes.

## Alta cohesión

Agrupar responsabilidades que están realmente relacionadas.

Los patrones pueden ayudarnos a conseguir ambos objetivos.

Pero también pueden empeorarlos si se aplican incorrectamente.

Por ejemplo, un Mediator gigantesco puede reducir algunas dependencias directas mientras concentra demasiadas responsabilidades en una sola clase.

---

# ⚠️ Abstracción prematura

Imaginemos que tenemos:

```text
Una única implementación.
```

Y decidimos crear:

```text
Interfaz
Clase abstracta
Factory
Builder
Provider
Manager
```

sin conocer todavía qué variaciones necesitaremos.

Estamos intentando anticipar una evolución que quizá nunca ocurra.

El riesgo es introducir:

```text
Abstracciones incorrectas
Complejidad innecesaria
Dependencias artificiales
Más esfuerzo de mantenimiento
```

Debemos encontrar un equilibrio.

No se trata de evitar toda abstracción.

Se trata de introducir abstracciones que representen necesidades reales o previsiones razonablemente fundamentadas.

---

# ⚠️ Deuda técnica y sobrediseño

La deuda técnica puede aparecer cuando elegimos soluciones que facilitan el trabajo inmediato, pero dificultan cambios posteriores.

Por ejemplo:

```text
Añadir otro if.
Duplicar otra validación.
Incorporar otra dependencia.
```

Sin embargo, el sobrediseño también puede generar costes futuros.

```text
Demasiadas interfaces.
Demasiadas capas.
Demasiadas abstracciones.
Jerarquías innecesarias.
```

Conceptualmente:

```text
DISEÑO INSUFICIENTE

Poca estructura
Mucho acoplamiento
Cambios difíciles
```

```text
DISEÑO EQUILIBRADO

Responsabilidades claras
Abstracciones justificadas
Complejidad controlada
```

```text
SOBREDISEÑO

Demasiada estructura
Indirección innecesaria
Cambios difíciles
```

Nuestro objetivo debe ser encontrar un diseño equilibrado.

---

# 🔄 Refactorizar hacia patrones

No siempre tenemos que aplicar un patrón desde el principio.

Podemos empezar con una solución sencilla.

Cuando aparece una dificultad real, podemos evolucionarla.

```text
Solución sencilla
        ↓
Aparecen nuevos requisitos
        ↓
Detectamos un problema de diseño
        ↓
Analizamos alternativas
        ↓
Refactorizamos
        ↓
Aplicamos un patrón si aporta valor
```

Por ejemplo:

```text
Un método de pago
        ↓
Varios métodos de pago
        ↓
Condicionales crecientes
        ↓
Comportamientos independientes
        ↓
Strategy
```

La refactorización nos permite mejorar la estructura interna preservando el comportamiento observable.

Si el cambio también introduce nuevas funcionalidades, conviene distinguir ese trabajo de la propia refactorización y proteger el comportamiento existente mediante pruebas.

No debemos introducir patrones únicamente porque conocemos su nombre.

---

# 📝 Documentar decisiones de diseño

En proyectos profesionales no siempre basta con implementar una solución.

También es importante explicar por qué se ha elegido.

Podemos utilizar un documento ligero de decisión arquitectónica:

**ADR - Architecture Decision Record**

Por ejemplo:

## ADR-001 - Selección de Strategy para los métodos de pago

### Estado

```text
Aceptada
```

### Contexto

El sistema debe gestionar diferentes proveedores de pago, cuyas implementaciones y reglas pueden evolucionar independientemente.

### Problema

La clase encargada del procesamiento concentra la lógica de todos los métodos de pago.

### Alternativas consideradas

```text
A. Mantener switch.

B. Separar algoritmos mediante Strategy.

C. Adoptar un framework especializado.
```

### Decisión

Utilizar Strategy para encapsular el comportamiento de cada método de pago.

### Justificación

Facilita incorporar nuevos métodos, aislar sus responsabilidades y realizar pruebas independientes.

### Consecuencias positivas

- Menor acoplamiento del procesador.
- Mayor extensibilidad.
- Separación de algoritmos.
- Facilidad para realizar pruebas.

### Consecuencias negativas

- Mayor número de clases.
- Necesidad de seleccionar o configurar la estrategia.
- Una abstracción adicional.

### Criterio de revisión

Revisar la decisión si las necesidades de integración, seguridad o procesamiento de pagos requieren un modelo diferente o un framework especializado.

---

# ✅ Ventajas de una selección razonada

## 🔹 Evita aplicar patrones innecesarios

Seleccionamos soluciones según necesidades reales.

## 🔹 Mejora la mantenibilidad

Podemos orientar el diseño hacia los cambios esperados.

## 🔹 Reduce el sobrediseño

Evitamos introducir abstracciones sin justificación.

## 🔹 Facilita la comunicación

El equipo comprende por qué se utiliza un patrón.

## 🔹 Permite comparar alternativas

No asumimos que una solución es automáticamente la mejor.

## 🔹 Favorece decisiones documentadas

Podemos registrar motivaciones y consecuencias.

## 🔹 Facilita la evolución

Las decisiones pueden revisarse cuando cambia el contexto.

---

# ❌ Limitaciones del proceso de selección

## 🔸 No existe una respuesta universal

Dos equipos pueden seleccionar soluciones diferentes y razonables.

## 🔸 Requiere conocer el contexto

No podemos elegir correctamente si desconocemos los requisitos.

## 🔸 La evolución futura es incierta

No siempre podemos anticipar los cambios.

## 🔸 Requiere experiencia

Identificar correctamente un problema de diseño puede resultar difícil.

## 🔸 Las comparaciones pueden ser subjetivas

Los criterios y sus prioridades dependen del proyecto.

## 🔸 Una metodología demasiado rígida puede resultar contraproducente

No necesitamos realizar un análisis formal exhaustivo para cada pequeña decisión de programación.

El esfuerzo debe ser proporcional a la importancia de la decisión.

---

# 🚨 Errores frecuentes

## ❌ Elegir primero el patrón

```text
Quiero utilizar Strategy.

Buscaré dónde aplicarlo.
```

Debemos invertir el razonamiento:

```text
Tengo un problema.

Analizo si Strategy lo resuelve.
```

---

## ❌ Aplicar patrones porque aparecen muchos condicionales

Un condicional no es necesariamente un problema de diseño.

Debemos comprender qué representa.

---

## ❌ Confundir patrones con estructuras similares

Por ejemplo:

```text
Adapter
Decorator
Proxy
```

Pueden parecer similares.

Pero tienen intenciones diferentes.

---

## ❌ Aplicar patrones para demostrar conocimientos

El software no mejora por utilizar más patrones.

---

## ❌ Ignorar el coste de la solución

Las abstracciones introducen costes de diseño, comprensión y mantenimiento.

---

## ❌ Diseñar para requisitos inexistentes

Anticipar todos los escenarios posibles puede conducir al sobrediseño.

---

## ❌ Reinventar soluciones existentes

Por ejemplo, crear un Iterator personalizado cuando Java ya proporciona una implementación suficiente.

---

## ❌ Aplicar patrones sin pruebas

Debemos comprobar que la solución mantiene el comportamiento esperado y facilita realmente los cambios.

---

## ❌ Considerar los patrones como reglas obligatorias

Los patrones son soluciones contextualizadas, no mandatos universales.

---

## ❌ No revisar las decisiones

Una solución adecuada hoy podría dejar de serlo mañana.

---

# 🧠 Buenas prácticas

## 1️⃣ Comienza siempre por el problema

Antes de mencionar un patrón, explica qué dificultad necesitas resolver.

---

## 2️⃣ Identifica qué cambia

Separa las responsabilidades variables de las estables.

---

## 3️⃣ Estudia soluciones sencillas

Valora si basta con:

```text
Extraer un método.
Dividir una clase.
Utilizar composición.
Introducir una interfaz.
Eliminar duplicación.
```

No toda mejora necesita un patrón GoF.

---

## 4️⃣ Comprende la intención del patrón

No te centres únicamente en su diagrama UML.

---

## 5️⃣ Compara alternativas

Dos patrones pueden parecer adecuados inicialmente.

Analiza sus diferencias y consecuencias.

---

## 6️⃣ Aprovecha las herramientas del lenguaje

Java proporciona numerosas soluciones mediante:

```text
Colecciones
Interfaces funcionales
Lambdas
Streams
Clases abstractas
Records
Clases sealed
```

No debemos reproducir mecanismos existentes innecesariamente.

---

## 7️⃣ Evalúa los costes

Pregúntate si el beneficio compensa:

```text
Más clases.
Más dependencias.
Más indirección.
Más esfuerzo de mantenimiento.
```

---

## 8️⃣ Protege el comportamiento mediante pruebas

Antes y después de una refactorización, comprueba que el sistema sigue funcionando correctamente.

---

## 9️⃣ Documenta las decisiones importantes

Especialmente cuando afectan a varios componentes o condicionan la evolución futura.

---

## 🔟 Revisa el diseño periódicamente

El software evoluciona.

Las decisiones de diseño también pueden hacerlo.

---

# 📋 Checklist para seleccionar un patrón

Antes de incorporar un patrón de diseño, podemos utilizar esta lista de comprobación.

## Análisis del problema

- [ ] He identificado un problema real.
- [ ] Comprendo por qué aparece.
- [ ] He diferenciado síntomas y causas.
- [ ] Conozco los requisitos relevantes.
- [ ] He identificado las responsabilidades afectadas.

## Análisis del contexto

- [ ] Sé qué partes del sistema cambian.
- [ ] Conozco los cambios razonablemente previstos.
- [ ] He analizado las dependencias existentes.
- [ ] He considerado las restricciones de rendimiento y recursos.
- [ ] Conozco las necesidades de mantenimiento.

## Selección de alternativas

- [ ] He considerado una solución sencilla.
- [ ] He identificado la familia de patrones correspondiente.
- [ ] Comprendo la intención del patrón candidato.
- [ ] He comparado diferentes soluciones.
- [ ] He valorado si Java o alguna biblioteca ya proporciona una solución.

## Evaluación de la decisión

- [ ] Los beneficios justifican la complejidad.
- [ ] El diseño resulta comprensible.
- [ ] Las responsabilidades quedan mejor distribuidas.
- [ ] La solución facilita los cambios esperados.
- [ ] Puedo justificar técnicamente mi decisión.

## Implementación

- [ ] He realizado las pruebas necesarias.
- [ ] He comprobado el comportamiento esperado.
- [ ] He evitado abstracciones innecesarias.
- [ ] He documentado las decisiones importantes.
- [ ] Estoy dispuesto a revisar la solución si el contexto cambia.

---

# 🗺️ Mapa mental de los 23 patrones GoF

```text
PATRONES DE DISEÑO DESDE CERO
│
├── PATRONES CREACIONALES
│   │
│   ├── Singleton
│   │   └── Garantizar una única instancia
│   │
│   ├── Factory Method
│   │   └── Delegar la creación
│   │
│   ├── Abstract Factory
│   │   └── Crear familias de objetos
│   │
│   ├── Builder
│   │   └── Construir objetos complejos
│   │
│   └── Prototype
│       └── Crear objetos mediante copia
│
├── PATRONES ESTRUCTURALES
│   │
│   ├── Adapter
│   │   └── Adaptar interfaces incompatibles
│   │
│   ├── Bridge
│   │   └── Separar abstracción e implementación
│   │
│   ├── Composite
│   │   └── Organizar objetos jerárquicamente
│   │
│   ├── Decorator
│   │   └── Añadir responsabilidades
│   │
│   ├── Facade
│   │   └── Simplificar subsistemas
│   │
│   ├── Flyweight
│   │   └── Compartir estado común
│   │
│   └── Proxy
│       └── Controlar el acceso
│
└── PATRONES DE COMPORTAMIENTO
    │
    ├── Strategy
    │   └── Intercambiar algoritmos
    │
    ├── Observer
    │   └── Notificar cambios
    │
    ├── Command
    │   └── Encapsular acciones
    │
    ├── State
    │   └── Comportamiento según estado
    │
    ├── Template Method
    │   └── Personalizar pasos de un algoritmo
    │
    ├── Chain of Responsibility
    │   └── Encadenar manejadores
    │
    ├── Mediator
    │   └── Coordinar objetos
    │
    ├── Memento
    │   └── Guardar y restaurar estados
    │
    ├── Iterator
    │   └── Recorrer colecciones
    │
    ├── Visitor
    │   └── Separar operaciones de elementos
    │
    └── Interpreter
        └── Interpretar expresiones
```

---

# 🎯 Guía rápida de selección

Esta tabla puede servirnos como referencia durante el desarrollo de software.

| Si necesitas... | Considera... |
|---|---|
| Garantizar una única instancia | Singleton |
| Delegar la creación de un objeto | Factory Method |
| Crear familias de objetos compatibles | Abstract Factory |
| Construir objetos complejos paso a paso | Builder |
| Crear objetos copiando otros | Prototype |
| Integrar interfaces incompatibles | Adapter |
| Separar dos dimensiones de evolución | Bridge |
| Representar estructuras jerárquicas | Composite |
| Añadir responsabilidades dinámicamente | Decorator |
| Simplificar un subsistema | Facade |
| Reducir memoria compartiendo estado | Flyweight |
| Controlar el acceso a un objeto | Proxy |
| Intercambiar algoritmos | Strategy |
| Notificar cambios a interesados | Observer |
| Encapsular una acción | Command |
| Modificar comportamiento según estado | State |
| Personalizar pasos de un proceso común | Template Method |
| Encadenar manejadores | Chain of Responsibility |
| Coordinar componentes | Mediator |
| Guardar y restaurar estados | Memento |
| Recorrer colecciones | Iterator |
| Añadir operaciones sobre tipos estables | Visitor |
| Interpretar reglas de un lenguaje | Interpreter |
| Resolver un problema sencillo y estable | Una solución directa |

La última fila es tan importante como las anteriores.

---

# 📌 Resumen

En este capítulo hemos aprendido que:

- Conocer patrones no implica saber aplicarlos correctamente.
- Los patrones son herramientas para resolver problemas.
- Debemos identificar primero el problema real.
- Un síntoma de código no determina automáticamente un patrón.
- El contexto condiciona nuestras decisiones.
- Identificar qué cambia ayuda a encontrar la solución.
- Podemos clasificar inicialmente los problemas en creación, estructura y comportamiento.
- Los 23 patrones GoF tienen intenciones diferentes.
- Algunos patrones presentan estructuras similares, pero resuelven problemas distintos.
- Strategy y State no persiguen el mismo objetivo.
- Adapter, Decorator y Proxy tienen intenciones diferentes.
- Command y Memento pueden colaborar para implementar Undo.
- Debemos comparar alternativas antes de decidir.
- Todo patrón introduce costes.
- SOLID, KISS, YAGNI y DRY nos ayudan a orientar el diseño.
- El sobrediseño también puede generar problemas de mantenimiento.
- Una matriz de decisión puede ayudar a comparar soluciones.
- Las decisiones importantes pueden documentarse mediante ADR.
- La refactorización permite introducir patrones progresivamente.
- Las pruebas ayudan a validar las decisiones.
- No existe un patrón universalmente mejor.
- En algunas situaciones, la mejor solución consiste en no aplicar ningún patrón especializado.

La pregunta fundamental de este capítulo es:

> **¿Qué solución resuelve mejor nuestro problema, teniendo en cuenta el contexto, los cambios esperados y el coste de mantenerla?**

---

# 🎓 Conclusiones

Durante los primeros 27 capítulos hemos aprendido qué son los patrones, por qué aparecen, qué principios los fundamentan y cómo implementar los 23 patrones clásicos del catálogo GoF.

Pero aprender patrones representa únicamente una parte del proceso.

La verdadera dificultad aparece cuando tenemos que decidir cómo utilizarlos.

Un desarrollador puede conocer perfectamente la implementación de:

```text
Singleton
Factory Method
Builder
Adapter
Decorator
Strategy
Observer
State
Visitor
```

y aun así diseñar un sistema innecesariamente complejo.

Porque el conocimiento técnico debe ir acompañado de:

```text
Capacidad de análisis
Comprensión del contexto
Criterio profesional
Experiencia
Evaluación de alternativas
```

Los patrones no deberían convertirse en el objetivo del diseño.

Deberían ser una consecuencia del problema que necesitamos resolver.

Por eso debemos recordar siempre:

```text
NO:

PATRÓN
   ↓
BUSCAR UN PROBLEMA
```

Sino:

```text
SÍ:

PROBLEMA
   ↓
CONTEXTO
   ↓
IDENTIFICAR QUÉ CAMBIA
   ↓
ALTERNATIVAS
   ↓
EVALUAR CONSECUENCIAS
   ↓
SELECCIONAR UNA SOLUCIÓN
   ↓
IMPLEMENTAR
   ↓
COMPROBAR Y REVISAR
```

No debemos preguntarnos únicamente:

> ¿Qué patrón puedo utilizar?

Debemos preguntarnos:

> ¿Qué problema necesito resolver?

Y después:

> ¿Este patrón aporta suficiente valor como para justificar su incorporación?

En ocasiones necesitaremos Strategy.

En otras ocasiones necesitaremos Observer.

En otras necesitaremos combinar diferentes patrones.

Y en muchas ocasiones será suficiente una solución sencilla.

**El buen diseño no consiste en utilizar el mayor número posible de patrones, sino en utilizar las soluciones adecuadas en el momento adecuado.**

---

# 📚 Referencias bibliográficas

- Gamma, E., Helm, R., Johnson, R. y Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*. Addison-Wesley.
- Martin, R. C. (2002). *Agile Software Development: Principles, Patterns, and Practices*. Prentice Hall.
- Fowler, M. (2018). *Refactoring: Improving the Design of Existing Code* (2.ª edición). Addison-Wesley.
- Bloch, J. (2018). *Effective Java* (3.ª edición). Addison-Wesley.
- Freeman, E. y Robson, E. (2020). *Head First Design Patterns* (2.ª edición). O'Reilly Media.

---

# 🖼️ Infografía

Aquí os dejo una infografía sobre este **capítulo 28**.

![Infografía](infografia/P5-C28.PNG)

---

**📚 Patrones de Diseño desde Cero**

*Aprende a diseñar software mantenible con ejemplos reales.*