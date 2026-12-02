# 📝 Ejercicios propuestos

El objetivo de estos ejercicios no es únicamente identificar patrones.

Debemos justificar cada decisión.

Para cada problema intenta responder:

```text
¿Cuál es el problema?

¿Qué cambia?

¿Qué permanece estable?

¿Qué alternativas existen?

¿Qué patrón podría utilizar?

¿Qué consecuencias tendría?

¿Realmente es necesario?
```

---

## Ejercicio 1 - Identificar patrones

Determina qué patrón considerarías en cada situación.

### Caso A

Una aplicación permite seleccionar entre varios algoritmos de compresión.

### Caso B

Cuando cambia el precio de un producto, varios componentes deben actualizarse.

### Caso C

Necesitamos integrar una biblioteca externa cuya interfaz es incompatible con la nuestra.

### Caso D

Un documento debe poder restaurar versiones anteriores.

### Caso E

Un sistema necesita crear familias de componentes gráficos para diferentes sistemas operativos.

### Caso F

Una petición debe superar varias comprobaciones antes de procesarse.

Justifica cada selección mediante la intención del patrón.

---

## Ejercicio 2 - Strategy o State

Analiza los siguientes escenarios.

### Escenario A

Un usuario selecciona entre diferentes sistemas de pago.

### Escenario B

Un pedido cambia entre:

```text
CREADO
PAGADO
ENVIADO
ENTREGADO
```

### Escenario C

Un reproductor multimedia cambia su comportamiento dependiendo de si está detenido, reproduciendo o pausado.

Selecciona el patrón adecuado y explica por qué el otro no resolvería directamente el mismo problema.

---

## Ejercicio 3 - Adapter, Decorator o Proxy

Tenemos tres requisitos.

### Requisito A

Integrar un servicio externo con una interfaz diferente.

### Requisito B

Añadir un sistema de cifrado a un componente de escritura, manteniendo su contrato.

### Requisito C

Evitar cargar una imagen pesada hasta que realmente sea necesaria.

Identifica:

```text
Adapter
Decorator
Proxy
```

y justifica las diferencias.

---

## Ejercicio 4 - Factory Method, Abstract Factory o Builder

Analiza:

### Caso A

Una clase base debe delegar en sus subclases la creación de una notificación.

### Caso B

Una aplicación crea familias de componentes compatibles.

### Caso C

Debemos construir un informe con numerosas configuraciones opcionales.

Selecciona el patrón correspondiente y realiza un pequeño diagrama UML para cada escenario.

---

## Ejercicio 5 - Detectar sobrediseño

Tenemos:

```java
public class Calculadora {

    public int sumar(int a, int b) {

        return a + b;
    }
}
```

Un desarrollador propone crear:

```text
OperacionStrategy
SumaStrategy
OperacionFactory
CalculadoraManager
AbstractCalculadora
```

Analiza:

- ¿Existe un problema real?
- ¿Qué responsabilidades necesitamos separar?
- ¿Se esperan cambios que justifiquen estas abstracciones?
- ¿Aportan valor las nuevas clases?

Propón una solución razonada.

---

## Ejercicio 6 - Refactorización

Partimos de:

```java
public class GeneradorInforme {

    public void generar(String formato) {

        switch (formato) {

            case "PDF":
                // Generar PDF
                break;

            case "HTML":
                // Generar HTML
                break;

            case "TXT":
                // Generar TXT
                break;
        }
    }
}
```

Analiza si utilizarías:

```text
Strategy
Template Method
Factory Method
```

Debes considerar dos posibles escenarios:

1. Cada formato utiliza un algoritmo completamente diferente.
2. Todos los formatos siguen un mismo proceso y solo cambian algunos pasos.

¿Cambiaría tu decisión?

---

## Ejercicio 7 - Matriz de decisión

Imagina un sistema de notificaciones que admite:

```text
Email
SMS
Push
```

Construye una matriz para comparar:

```text
Condicionales
Strategy
Factory Method
```

Define los criterios, sus pesos y las puntuaciones.

No olvides explicar qué problema concreto estás evaluando.

Factory Method podría ser adecuado para la creación de notificaciones, mientras que Strategy podría serlo para variar su comportamiento de envío.

---

## Ejercicio 8 - Documentar un ADR

Selecciona un patrón para resolver un problema de tu propio proyecto.

Documenta:

```text
Contexto
Problema
Alternativas
Decisión
Justificación
Consecuencias
```

Explica por qué has descartado otras soluciones.

---

## Ejercicio 9 - Analizar la evolución de un sistema

Tenemos una aplicación que inicialmente utiliza:

```text
Un proveedor de pago.
```

Después incorpora:

```text
Dos proveedores.
```

Y finalmente:

```text
Diez proveedores.
Configuraciones diferentes.
Validaciones específicas.
Servicios externos.
```

Describe en qué momento considerarías introducir Strategy.

Justifica por qué no existe un número universal de implementaciones a partir del cual resulte obligatorio utilizarlo.

---

## Ejercicio 10 - Diseñar una tienda online

Imagina que debes desarrollar:

```text
Usuarios
Catálogo
Carrito
Pedidos
Pagos
Inventario
Envíos
Notificaciones
Facturas
```

Identifica cinco problemas potenciales de diseño.

Para cada uno indica:

| Problema | Alternativas | Patrón candidato | Justificación |
|---|---|---|---|
| ... | ... | ... | ... |

No es obligatorio seleccionar un patrón en todos los casos.

---

## Ejercicio 11 - Seleccionar varios patrones

Analiza los siguientes requisitos:

```text
El usuario puede elegir un método de pago.

El proveedor de pago utiliza una API incompatible.

El pedido cambia de estado.

Cuando el pedido cambia de estado,
varios componentes reciben una notificación.
```

Identifica qué patrón podría resolver cada problema.

No implementes todavía la arquitectura completa.

Este ejercicio servirá como preparación para el siguiente capítulo.

---

## Ejercicio 12 - Sin patrones

Selecciona tres problemas sencillos de programación.

Para cada uno explica:

- Cómo lo resolverías directamente.
- Qué patrón podría considerarse.
- Por qué no resulta necesario.
- Qué cambio futuro podría justificar su incorporación.

El objetivo es aprender a descartar patrones con argumentos técnicos.