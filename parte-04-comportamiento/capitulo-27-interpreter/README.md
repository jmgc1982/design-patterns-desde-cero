# 📚 Patrones de Diseño desde Cero

> **Aprende a diseñar software mantenible con ejemplos reales.**

# 📖 Capítulo 27 - Interpreter

> **📚 Patrones de Diseño desde Cero**  
> **🔄 Parte IV - Patrones de Comportamiento**

---

## 🧠 Introducción

Continuamos nuestro recorrido por los **patrones de comportamiento**.

Hasta ahora hemos estudiado:

### 🎯 Strategy

> ¿Cómo podemos intercambiar algoritmos o comportamientos sin modificar el contexto que los utiliza?

### 👀 Observer

> ¿Cómo podemos notificar automáticamente a varios objetos cuando cambia el estado de otro?

### 🎮 Command

> ¿Cómo podemos encapsular una operación dentro de un objeto?

### 🔁 State

> ¿Cómo podemos cambiar el comportamiento de un objeto según su estado interno?

### 🧩 Template Method

> ¿Cómo podemos definir la estructura de un algoritmo y personalizar algunos pasos?

### ⛓️ Chain of Responsibility

> ¿Cómo podemos pasar una petición por una cadena de manejadores?

### 🤝 Mediator

> ¿Cómo podemos centralizar la comunicación entre varios objetos?

### 💾 Memento

> ¿Cómo podemos guardar y restaurar el estado interno de un objeto sin romper su encapsulación?

### 🔄 Iterator

> ¿Cómo podemos recorrer una colección sin conocer cómo están almacenados sus elementos?

### 🧳 Visitor

> ¿Cómo podemos añadir nuevas operaciones sobre una estructura de objetos sin modificar continuamente las clases que la forman?

Ahora nos encontramos con un problema diferente.

Imaginemos que estamos desarrollando una aplicación donde necesitamos definir reglas de acceso.

Por ejemplo:

```text
Un usuario puede acceder si:

- Su cuenta está activa.
- Y tiene una suscripción PREMIUM.
- O dispone de permisos de ADMINISTRADOR.
```

Podríamos representar estas condiciones mediante expresiones lógicas.

Por ejemplo:

```text
ACTIVO AND PREMIUM
```

O una regla algo más compleja:

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

También podríamos querer evaluar:

```text
NOT BLOQUEADO
```

o:

```text
ACTIVO AND NOT BLOQUEADO
```

Una primera solución podría consistir en escribir numerosos condicionales dentro de nuestra aplicación.

Pero ¿qué ocurre cuando necesitamos añadir nuevas reglas?

¿Y si queremos combinar expresiones?

¿Y si las reglas cambian frecuentemente?

¿Y si queremos representar esas expresiones mediante una estructura de objetos?

La pregunta será:

> **¿Cómo podemos representar e interpretar las reglas de un pequeño lenguaje utilizando objetos?**

Aquí aparece:

# 🗣️ Interpreter

Interpreter permite representar las reglas de un lenguaje mediante una estructura de clases y proporciona un mecanismo para evaluar las expresiones construidas a partir de ellas.

Es especialmente útil cuando trabajamos con:

```text
Lenguajes sencillos
Reglas de negocio
Expresiones lógicas
Expresiones matemáticas
Filtros
Consultas simples
```

Pero también es un patrón que debemos utilizar con criterio.

No todos los problemas necesitan que construyamos nuestro propio intérprete.

---

# 🎯 Objetivos de aprendizaje

Al finalizar este capítulo deberías ser capaz de:

- Comprender qué problema intenta resolver Interpreter.
- Identificar cuándo un problema puede expresarse mediante un pequeño lenguaje.
- Comprender qué es una gramática.
- Diferenciar símbolos terminales y reglas no terminales.
- Identificar los participantes `AbstractExpression`, `TerminalExpression`, `NonterminalExpression`, `Context` y `Client`.
- Implementar Interpreter en Java.
- Representar expresiones mediante objetos.
- Construir árboles de expresiones.
- Comprender cómo funciona la interpretación recursiva.
- Implementar operadores lógicos como `AND`, `OR` y `NOT`.
- Comprender la función del contexto de evaluación.
- Distinguir entre analizar una expresión y evaluarla.
- Reconocer las limitaciones de Interpreter.
- Diferenciar Interpreter de Strategy.
- Diferenciar Interpreter de Visitor.
- Comprender la relación entre Interpreter y Composite.
- Saber cuándo utilizar una biblioteca de parsing en lugar de crear un intérprete propio.

---

# ❌ El problema

Imaginemos una aplicación que necesita comprobar diferentes condiciones.

Una primera solución podría ser:

```java
public class ControlAcceso {

    public boolean permitirAcceso(
            boolean activo,
            boolean premium,
            boolean administrador) {

        return activo && (premium || administrador);
    }
}
```

Funciona perfectamente.

Pero ahora necesitamos diferentes reglas.

Por ejemplo:

```text
REGLA 1

ACTIVO AND PREMIUM
```

```text
REGLA 2

ACTIVO AND ADMIN
```

```text
REGLA 3

ACTIVO AND (PREMIUM OR ADMIN)
```

```text
REGLA 4

ACTIVO AND NOT BLOQUEADO
```

Podríamos añadir más métodos.

También podríamos añadir condicionales.

Pero nuestra clase empezaría a concentrar todas las combinaciones posibles.

---

# 📈 El problema crece

Imaginemos que necesitamos trabajar con:

```text
ACTIVO
PREMIUM
ADMIN
BLOQUEADO
VERIFICADO
```

Y queremos combinarlos mediante:

```text
AND
OR
NOT
```

Podemos construir expresiones como:

```text
ACTIVO AND PREMIUM
```

```text
ADMIN OR PREMIUM
```

```text
NOT BLOQUEADO
```

```text
ACTIVO AND VERIFICADO AND NOT BLOQUEADO
```

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

Ya no estamos trabajando únicamente con una condición fija.

Estamos trabajando con:

> **Un conjunto de reglas que pueden combinarse para formar expresiones más complejas.**

Esto empieza a parecerse a un pequeño lenguaje.

---

# ⚠️ ¿Qué problemas aparecen?

Si implementamos cada combinación mediante código específico, podemos encontrarnos con:

- Numerosos condicionales.
- Reglas duplicadas.
- Dificultad para añadir operadores.
- Expresiones difíciles de reutilizar.
- Mayor complejidad de mantenimiento.
- Acoplamiento entre las reglas y su evaluación.

El problema principal es:

> **Necesitamos representar reglas que pueden combinarse siguiendo una gramática definida.**

---

# 💡 Motivación

Queremos representar las expresiones como objetos.

Por ejemplo:

```text
ACTIVO
```

será una expresión.

También:

```text
PREMIUM
```

Y podremos combinarlas:

```text
ACTIVO AND PREMIUM
```

mediante otro objeto que representa el operador `AND`.

Conceptualmente:

```text
          AND
         /   \
        /     \
     ACTIVO  PREMIUM
```

Este árbol puede evaluarse recursivamente.

Cada elemento sabe cómo interpretar su parte de la expresión.

---

# 🗣️ La solución

Interpreter representa cada regla de la gramática mediante una estructura de clases.

Tendremos:

```text
Expresion
    │
    ├── Variable
    ├── ExpresionAnd
    ├── ExpresionOr
    └── ExpresionNot
```

Cada expresión implementará una operación común:

```java
boolean interpretar(Contexto contexto);
```

Las expresiones simples obtendrán sus valores del contexto.

Las expresiones compuestas interpretarán sus expresiones internas.

Conceptualmente:

```text
Expresión
    │
    ├── Terminal
    │       ↓
    │    Variable
    │
    └── No terminal
            ↓
         AND / OR / NOT
```

---

# 📖 ¿Qué es una gramática?

Antes de implementar Interpreter debemos comprender qué es una gramática.

Una gramática define:

> **Las reglas que permiten construir expresiones válidas dentro de un lenguaje.**

Por ejemplo, podemos definir un lenguaje lógico sencillo.

Sus elementos serán:

```text
Variables
AND
OR
NOT
Paréntesis
```

Una expresión válida podría ser:

```text
ACTIVO AND PREMIUM
```

Otra:

```text
NOT BLOQUEADO
```

Y otra:

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

---

# 🧩 Una gramática sencilla

Podemos expresar una versión simplificada de nuestra gramática mediante EBNF:

```ebnf
expresion   = terminoOR ;

terminoOR   = terminoAND,
              { "OR", terminoAND } ;

terminoAND  = terminoNOT,
              { "AND", terminoNOT } ;

terminoNOT  = [ "NOT" ], primario ;

primario    = identificador
            | "(", expresion, ")" ;
```

Para nuestro ejemplo didáctico consideraremos que `NOT` puede aplicarse recursivamente, por lo que una formulación más completa sería:

```ebnf
expresion   = terminoOR ;

terminoOR   = terminoAND,
              { "OR", terminoAND } ;

terminoAND  = terminoNOT,
              { "AND", terminoNOT } ;

terminoNOT  = "NOT", terminoNOT
            | primario ;

primario    = identificador
            | "(", expresion, ")" ;
```

Esto establece una precedencia:

```text
NOT
 ↓
AND
 ↓
OR
```

Los paréntesis permiten agrupar expresiones.

**Importante:** definir una gramática no significa que nuestro código Java ya sepa leer automáticamente una cadena de texto. Primero construiremos el árbol manualmente para comprender Interpreter. Más adelante explicaremos qué necesitaríamos para interpretar expresiones textuales.

---

# 🧱 Participantes del patrón

Interpreter suele incluir cinco participantes principales.

## 1️⃣ AbstractExpression

Define la operación común de interpretación.

En nuestro ejemplo:

```java
Expresion
```

---

## 2️⃣ TerminalExpression

Representa los elementos más simples de la gramática.

Por ejemplo:

```text
ACTIVO
PREMIUM
ADMIN
BLOQUEADO
```

En nuestra implementación utilizaremos:

```java
Variable
```

---

## 3️⃣ NonterminalExpression

Representa reglas que combinan otras expresiones.

Por ejemplo:

```text
AND
OR
NOT
```

En Java:

```text
ExpresionAnd
ExpresionOr
ExpresionNot
```

---

## 4️⃣ Context

Contiene la información necesaria para evaluar las expresiones.

Por ejemplo:

```text
ACTIVO = true
PREMIUM = false
ADMIN = true
BLOQUEADO = false
```

En nuestra implementación:

```java
Contexto
```

---

## 5️⃣ Client

Construye las expresiones y solicita su interpretación.

En nuestro ejemplo:

```java
Main
```

---

# ☕ Implementación en Java

Vamos a desarrollar un motor sencillo de expresiones lógicas.

Nuestra estructura será:

```text
Expresion.java
Contexto.java
Variable.java
ExpresionAnd.java
ExpresionOr.java
ExpresionNot.java
Main.java
```

Utilizaremos Java y programación orientada a objetos, manteniendo una implementación sencilla para comprender correctamente el patrón.

---

# 🧩 AbstractExpression - Expresion.java

```java
public interface Expresion {

    boolean interpretar(Contexto contexto);
}
```

Esta interfaz define el contrato común.

Cualquier expresión deberá implementar:

```java
interpretar(...)
```

Y devolver un resultado booleano.

---

# 📦 Context - Contexto.java

El contexto almacenará los valores de las variables.

```java
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

public class Contexto {

    private final Map<String, Boolean> variables = new HashMap<>();

    public void establecer(String nombre, boolean valor) {

        variables.put(Objects.requireNonNull(nombre), valor);
    }

    public boolean obtener(String nombre) {

        Boolean valor = variables.get(nombre);

        if (valor == null) {

            throw new NoSuchElementException("Variable no definida: " + nombre);
        }

        return valor;
    }
}
```

Nuestro contexto permite establecer:

```java
contexto.establecer("ACTIVO", true);
```

Y consultar:

```java
contexto.obtener("ACTIVO");
```

---

# 🔤 TerminalExpression - Variable.java

Una variable representa una expresión terminal.

```java
import java.util.Objects;

public class Variable implements Expresion {

    private final String nombre;

    public Variable(String nombre) {

        this.nombre = Objects.requireNonNull(nombre);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        return contexto.obtener(nombre);
    }
}
```

Esta expresión no contiene otras expresiones.

Simplemente obtiene su valor del contexto.

Por ejemplo:

```java
Expresion activo = new Variable("ACTIVO");
```

Si:

```java
contexto.establecer("ACTIVO", true);
```

entonces:

```java
activo.interpretar(contexto);
```

devolverá:

```text
true
```

---

# 🔗 NonterminalExpression - ExpresionAnd.java

Ahora implementaremos el operador lógico:

```text
AND
```

Este operador necesita dos expresiones.

```java
import java.util.Objects;

public class ExpresionAnd implements Expresion {

    private final Expresion izquierda;
    private final Expresion derecha;

    public ExpresionAnd(Expresion izquierda, Expresion derecha) {

        this.izquierda = Objects.requireNonNull(izquierda);
        this.derecha = Objects.requireNonNull(derecha);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        return izquierda.interpretar(contexto) && derecha.interpretar(contexto);
    }
}
```

Observa:

```java
izquierda.interpretar(contexto)
```

y:

```java
derecha.interpretar(contexto)
```

El operador no necesita conocer qué clases concretas representan las expresiones internas.

Solo depende de:

```java
Expresion
```

Además, el operador `&&` utiliza evaluación de cortocircuito: si la expresión izquierda es falsa, la derecha no necesita evaluarse.

---

# 🔀 NonterminalExpression - ExpresionOr.java

Ahora implementaremos:

```text
OR
```

```java
import java.util.Objects;

public class ExpresionOr implements Expresion {

    private final Expresion izquierda;
    private final Expresion derecha;

    public ExpresionOr(Expresion izquierda, Expresion derecha) {

        this.izquierda = Objects.requireNonNull(izquierda);
        this.derecha = Objects.requireNonNull(derecha);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        return izquierda.interpretar(contexto) || derecha.interpretar(contexto);
    }
}
```

Esta expresión devuelve:

```text
true
```

si al menos una de las expresiones es verdadera.

El operador `||` también utiliza evaluación de cortocircuito.

---

# 🚫 NonterminalExpression - ExpresionNot.java

Finalmente implementaremos:

```text
NOT
```

A diferencia de `AND` y `OR`, este operador solamente necesita una expresión.

```java
import java.util.Objects;

public class ExpresionNot implements Expresion {

    private final Expresion expresion;

    public ExpresionNot(Expresion expresion) {

        this.expresion = Objects.requireNonNull(expresion);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        return !expresion.interpretar(contexto);
    }
}
```

Si:

```text
BLOQUEADO = false
```

entonces:

```text
NOT BLOQUEADO = true
```

---

# ▶️ Cliente - Main.java

Vamos a construir una expresión lógica.

Nuestra regla será:

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

```java
public class Main {

    public static void main(String[] args) {

        Contexto contexto = new Contexto();

        contexto.establecer("ACTIVO", true);
        contexto.establecer("PREMIUM", false);
        contexto.establecer("ADMIN", true);
        contexto.establecer("BLOQUEADO", false);

        // Expresiones terminales

        Expresion activo = new Variable("ACTIVO");

        Expresion premium = new Variable("PREMIUM");

        Expresion admin = new Variable("ADMIN");

        Expresion bloqueado = new Variable("BLOQUEADO");

        // PREMIUM OR ADMIN

        Expresion premiumOAdmin = new ExpresionOr(premium, admin);

        // ACTIVO AND (PREMIUM OR ADMIN)

        Expresion reglaAcceso = new ExpresionAnd(activo, premiumOAdmin);

        System.out.println("Regla: ACTIVO AND (PREMIUM OR ADMIN)");

        System.out.println("Resultado: " + reglaAcceso.interpretar(contexto));

        // ACTIVO AND NOT BLOQUEADO

        Expresion reglaSeguridad = new ExpresionAnd( activo, new ExpresionNot(bloqueado));

        System.out.println();

        System.out.println("Regla: ACTIVO AND NOT BLOQUEADO");

        System.out.println("Resultado: " + reglaSeguridad.interpretar(contexto));

        // Modificamos el contexto

        contexto.establecer("ADMIN", false);

        System.out.println();

        System.out.println("Después de cambiar ADMIN a false:");

        System.out.println("Resultado acceso: " + reglaAcceso.interpretar(contexto));
    }
}
```

---

# 📤 Salida esperada

```text
Regla: ACTIVO AND (PREMIUM OR ADMIN)
Resultado: true

Regla: ACTIVO AND NOT BLOQUEADO
Resultado: true

Después de cambiar ADMIN a false:
Resultado acceso: false
```

Hemos conseguido evaluar diferentes expresiones utilizando los mismos objetos de expresión y un contexto que puede cambiar.

El árbol de expresiones permanece igual.

Lo que cambia son los valores consultados durante la interpretación.

---

# 🔎 Explicación paso a paso

## 1️⃣ Definimos la gramática

Nuestro lenguaje tiene:

```text
Variables
AND
OR
NOT
```

---

## 2️⃣ Creamos el contexto

```java
Contexto contexto = new Contexto();
```

---

## 3️⃣ Establecemos valores

```java
contexto.establecer("ACTIVO", true);
```

---

## 4️⃣ Creamos expresiones terminales

```java
new Variable("ACTIVO");
```

---

## 5️⃣ Combinamos expresiones

```java
new ExpresionOr(premium, admin);
```

---

## 6️⃣ Construimos el árbol

```java
new ExpresionAnd(activo, premiumOAdmin);
```

---

## 7️⃣ Solicitamos su interpretación

```java
reglaAcceso.interpretar(contexto);
```

---

## 8️⃣ Las expresiones se evalúan recursivamente

Cada expresión compuesta interpreta sus expresiones internas.

Finalmente obtenemos:

```text
true
```

o:

```text
false
```

---

# 🌳 Árbol de expresiones

Nuestra regla:

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

puede representarse mediante el siguiente árbol:

```text
             AND
            /   \
           /     \
       ACTIVO     OR
                 /  \
                /    \
           PREMIUM   ADMIN
```

Este árbol es una representación de la estructura de la expresión.

También podemos denominarlo:

> **Árbol de sintaxis abstracta (AST).**

En este ejemplo, las clases representan nodos de ese árbol.

---

# 🔄 ¿Cómo se interpreta el árbol?

Imaginemos estos valores:

```text
ACTIVO = true

PREMIUM = false

ADMIN = true
```

Primero evaluamos:

```text
PREMIUM OR ADMIN
```

Es decir:

```text
false OR true
```

Resultado:

```text
true
```

Después:

```text
ACTIVO AND true
```

Es decir:

```text
true AND true
```

Resultado:

```text
true
```

Conceptualmente:

```text
             AND
            /   \
         true    OR
                /  \
             false true
                 ↓
                true

             ↓

            true
```

---

# 📊 UML

Podemos representar el patrón mediante PlantUML.

![Diagrama UML](./imagenes/UML.png)

Conceptualmente:

```text
              Expresion
                  ▲
                  │
       ┌──────────┼─────────────┐
       │          │             │
    Variable   ExpresionAnd   ExpresionOr
       │          │             │
       │          └──────┬──────┘
       │                 │
       │              Expresion
       │
       └──── consulta Contexto

              ExpresionNot
                   │
                   ▼
                Expresion
```

---

# 🔑 La idea clave

Interpreter separa:

```text
GRAMÁTICA DEL LENGUAJE
```

de:

```text
EVALUACIÓN DE EXPRESIONES
```

Cada clase representa un concepto de la gramática.

Por ejemplo:

```text
Variable
AND
OR
NOT
```

Y todos comparten una operación:

```java
interpretar(...)
```

Las expresiones compuestas combinan otras expresiones.

---

# 🧠 Terminales y no terminales

Esta distinción es fundamental.

## 🔹 Expresiones terminales

Representan los elementos básicos del lenguaje.

En nuestro ejemplo:

```text
ACTIVO
PREMIUM
ADMIN
BLOQUEADO
```

La clase:

```java
Variable
```

es una expresión terminal.

No contiene otras expresiones.

---

## 🔹 Expresiones no terminales

Representan reglas que combinan otras expresiones.

Por ejemplo:

```text
AND
OR
NOT
```

En Java:

```java
ExpresionAnd
ExpresionOr
ExpresionNot
```

Estas expresiones pueden contener:

```text
terminales
```

o:

```text
otras expresiones no terminales
```

Esto permite construir árboles de complejidad creciente.

---

# 🧩 ¿Por qué utilizamos recursividad?

Imaginemos:

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

La expresión principal contiene otra expresión.

```text
AND
 ├── Variable
 └── OR
      ├── Variable
      └── Variable
```

Cuando llamamos a:

```java
interpretar(contexto);
```

la expresión principal delega en sus hijos.

Cada hijo puede volver a delegar en otros.

Esto es una forma de:

> **Evaluación recursiva de un árbol de expresiones.**

---

# 🏗️ Construcción manual vs. parsing

Existe una diferencia muy importante.

En nuestro ejemplo hacemos:

```java
Expresion regla =
        new ExpresionAnd(
            new Variable("ACTIVO"),
            new ExpresionOr(
                new Variable("PREMIUM"),
                new Variable("ADMIN")
            )
        );
```

Esto construye directamente el árbol de expresiones.

Pero no estamos convirtiendo automáticamente:

```text
"ACTIVO AND (PREMIUM OR ADMIN)"
```

en objetos.

Para conseguirlo necesitaríamos un mecanismo adicional.

---

# 🔤 ¿Qué es un parser?

Un parser o analizador sintáctico permite transformar una representación textual en una estructura que podemos interpretar.

Conceptualmente:

```text
Texto
  │
  ▼
Análisis léxico
  │
  ▼
Tokens
  │
  ▼
Análisis sintáctico
  │
  ▼
Árbol de expresiones
  │
  ▼
Interpreter
  │
  ▼
Resultado
```

Por ejemplo:

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

podría convertirse en:

```text
AND(
    ACTIVO,
    OR(
        PREMIUM,
        ADMIN
    )
)
```

Y después evaluarse mediante:

```java
interpretar(contexto);
```

---

# 🧠 Lexer y Parser

Aunque frecuentemente se utilizan juntos, tienen responsabilidades diferentes.

## Lexer

Convierte texto en tokens.

Por ejemplo:

```text
ACTIVO AND PREMIUM
```

puede convertirse en:

```text
IDENTIFICADOR(ACTIVO)
AND
IDENTIFICADOR(PREMIUM)
```

---

## Parser

Analiza los tokens según las reglas de la gramática.

Después construye:

```text
Árbol de expresiones
```

---

## Interpreter

Evalúa la estructura resultante.

Por tanto:

```text
LEXER
↓
Reconoce símbolos

PARSER
↓
Construye estructura

INTERPRETER
↓
Evalúa significado
```

En un sistema real, estas responsabilidades pueden estar separadas o integradas según su complejidad.

---

# ➕ Añadir nuevos operadores

Imaginemos que queremos incorporar:

```text
XOR
```

Podemos crear:

```java
import java.util.Objects;

public class ExpresionXor implements Expresion {

    private final Expresion izquierda;
    private final Expresion derecha;

    public ExpresionXor(Expresion izquierda, Expresion derecha) {

        this.izquierda = Objects.requireNonNull(izquierda);
        this.derecha = Objects.requireNonNull(derecha);
    }

    @Override
    public boolean interpretar(Contexto contexto) {

        boolean a = izquierda.interpretar(contexto);
        boolean b = derecha.interpretar(contexto);
        return a ^ b;
    }
}
```

Ahora podemos construir:

```java
Expresion regla =
        new ExpresionXor(
            new Variable("PREMIUM"),
            new Variable("ADMIN")
        );
```

Y evaluarla.

No necesitamos modificar las implementaciones existentes de `AND`, `OR` o `NOT`.

Sin embargo, si admitimos expresiones textuales, también tendremos que ampliar la gramática y su parser.

---

# 🔄 Antes y después

## ❌ Antes - Reglas mediante condicionales

```text
ControlAcceso
    │
    ├── if ACTIVO...
    ├── if PREMIUM...
    ├── if ADMIN...
    ├── if BLOQUEADO...
    └── if combinación...
```

La lógica de las reglas puede quedar concentrada en una clase.

---

## ✅ Después - Con Interpreter

```text
ControlAcceso
      │
      ▼
   Expresion
      │
      ├── Variable
      ├── ExpresionAnd
      ├── ExpresionOr
      └── ExpresionNot
```

Las reglas pueden componerse mediante objetos.

---

# ⚠️ Interpreter no significa interpretar cualquier lenguaje

Es importante comprender sus límites.

Interpreter resulta apropiado para:

```text
lenguajes pequeños
+
gramáticas relativamente sencillas
```

Pero no necesariamente para:

```text
lenguajes de programación completos
gramáticas muy complejas
analizadores industriales
```

A medida que el lenguaje crece, también aumenta:

```text
número de reglas
número de clases
complejidad sintáctica
gestión de errores
```

Por eso debemos valorar cuándo utilizar herramientas especializadas.

---

# 🏗️ Caso de uso: reglas de negocio

Imaginemos una aplicación con condiciones como:

```text
CLIENTE_PREMIUM AND CUENTA_ACTIVA
```

o:

```text
DESCUENTO_ESPECIAL OR CLIENTE_VIP
```

Podemos representar esas reglas mediante expresiones reutilizables.

**Importante:** en sistemas reales de autorización, las condiciones deben proceder de datos confiables y la decisión debe integrarse con mecanismos de seguridad apropiados. Nuestro ejemplo muestra la interpretación lógica, no un sistema completo de seguridad.

---

# 🔍 Caso de uso: filtros de búsqueda

Podemos definir expresiones como:

```text
CATEGORIA_LIBROS AND DISPONIBLE
```

O:

```text
OFERTA OR DESTACADO
```

Después evaluarlas contra información del dominio.

---

# 🧮 Caso de uso: expresiones matemáticas

Podemos representar:

```text
10 + 20
```

mediante:

```text
       SUMA
       /  \
      10  20
```

Y expresiones más complejas:

```text
(10 + 20) * 3
```

mediante:

```text
       MULTIPLICAR
          /   \
         /     \
       SUMA     3
      /    \
     10    20
```

Cada nodo puede implementar:

```java
int interpretar();
```

El resultado se calcula recursivamente.

---

# 📝 Caso de uso: lenguajes de configuración

Imaginemos reglas como:

```text
ENVIAR_EMAIL
```

o:

```text
NOTIFICAR SI STOCK_BAJO
```

Podríamos desarrollar un lenguaje sencillo para representar determinadas configuraciones.

Pero debemos evitar que un sistema de configuración se convierta innecesariamente en un lenguaje de programación completo.

---

# 🧪 Caso de uso: validaciones

Podemos expresar:

```text
EMAIL_VALIDO AND MAYOR_EDAD
```

o:

```text
DOCUMENTO_VALIDO AND NOT BLOQUEADO
```

El motor de expresiones permite combinar condiciones.

---

# 🎮 Caso de uso: videojuegos

Un sistema de reglas podría evaluar:

```text
TIENE_LLAVE AND PUERTA_CERRADA
```

o:

```text
VIDA_BAJA OR SIN_MUNICION
```

Y decidir qué acciones están disponibles.

---

# 🎯 ¿Cuándo utilizar Interpreter?

Interpreter puede resultar adecuado cuando:

- Tenemos un lenguaje pequeño.
- Las reglas pueden representarse mediante una gramática sencilla.
- Necesitamos combinar expresiones.
- Queremos construir árboles de expresiones.
- Los operadores tienen un comportamiento bien definido.
- Necesitamos evaluar expresiones repetidamente.
- Queremos encapsular cada regla.
- Esperamos añadir algunos operadores nuevos.
- El coste de construir y mantener el intérprete es razonable.

---

# 🚫 ¿Cuándo evitarlo?

Probablemente no necesitamos Interpreter cuando:

- Solo existe una condición sencilla.
- Un `if` resulta más claro.
- No necesitamos una gramática.
- El lenguaje tiene demasiadas reglas.
- La gramática cambia constantemente.
- Necesitamos análisis sintáctico avanzado.
- Existen bibliotecas consolidadas que ya resuelven el problema.
- El rendimiento es extremadamente crítico.
- La complejidad del intérprete supera los beneficios.

---

# ✅ Ventajas

## 🔹 Expresa reglas mediante objetos

Podemos representar cada concepto del lenguaje como una clase.

---

## 🔹 Facilita la composición

Podemos combinar expresiones simples para construir otras más complejas.

---

## 🔹 Favorece extensión

Podemos incorporar nuevos operadores creando nuevas clases.

---

## 🔹 Separa responsabilidades

Cada expresión implementa una regla concreta.

---

## 🔹 Facilita pruebas

Podemos comprobar cada operador de manera independiente.

---

## 🔹 Permite reutilizar expresiones

Podemos construir una expresión y evaluarla con diferentes contextos.

---

# ❌ Desventajas

## 🔸 Aumenta el número de clases

Cada regla puede necesitar una implementación.

---

## 🔸 Puede resultar complejo

Especialmente cuando la gramática crece.

---

## 🔸 El parsing puede requerir mucho trabajo

Interpretar cadenas textuales es un problema adicional.

---

## 🔸 Puede tener costes de rendimiento

Los árboles grandes requieren múltiples llamadas de interpretación.

---

## 🔸 Puede complicar la depuración

Los errores pueden aparecer en diferentes niveles del árbol.

---

## 🔸 Puede ser excesivo

Para unas pocas condiciones sencillas quizá baste con código directo.

---

# ⚠️ Interpreter no sustituye automáticamente a un parser

Nuestro método:

```java
interpretar(contexto);
```

evalúa expresiones ya construidas.

No analiza automáticamente cualquier cadena.

Por ejemplo:

```text
ACTIVO AND PREMIUM
```

necesita convertirse previamente en una estructura válida.

Esta distinción es esencial.

---

# ⚠️ Cuidado con los lenguajes demasiado complejos

Si añadimos:

```text
variables
funciones
precedencia
paréntesis
operadores matemáticos
operadores lógicos
tipos
conversiones
errores
```

la complejidad puede crecer rápidamente.

En esos casos podría ser más apropiado utilizar:

```text
un parser especializado
```

o:

```text
un motor de reglas
```

en lugar de ampliar indefinidamente una implementación manual.

---

# ⚠️ No confundas el contexto con la expresión

El contexto contiene:

```text
valores
información de evaluación
```

La expresión contiene:

```text
estructura
operadores
reglas
```

Por ejemplo:

```java
Contexto contexto;
```

representa los valores.

Mientras que:

```java
Expresion regla;
```

representa qué queremos evaluar.

---

# 🚨 Errores frecuentes

## ❌ Crear Interpreter para condiciones triviales

Puede añadir complejidad innecesaria.

---

## ❌ Mezclar parsing e interpretación

Conviene distinguir ambas responsabilidades.

---

## ❌ No definir una gramática clara

Puede provocar expresiones ambiguas.

---

## ❌ Ignorar la precedencia de operadores

Por ejemplo:

```text
A OR B AND C
```

puede tener un significado diferente de:

```text
(A OR B) AND C
```

---

## ❌ Crear árboles excesivamente profundos

Puede afectar al rendimiento y aumentar el riesgo de desbordamiento de pila.

---

## ❌ Ignorar errores de evaluación

Por ejemplo:

```text
VARIABLE_NO_EXISTE
```

debe tener un comportamiento definido.

---

## ❌ Crear demasiadas clases sin necesidad

No todas las expresiones requieren un intérprete orientado a objetos.

---

## ❌ Evaluar entradas no confiables sin controles

Un intérprete de producción debe limitar los recursos consumidos y validar las expresiones admitidas.

---

# 🧠 Buenas prácticas

## 1️⃣ Define primero la gramática

Antes de programar, identifica:

```text
terminales
operadores
precedencia
reglas
```

---

## 2️⃣ Mantén pequeñas las expresiones

Cada expresión debería implementar una responsabilidad concreta.

---

## 3️⃣ Trabaja mediante abstracciones

Utiliza:

```java
Expresion
```

en lugar de depender continuamente de implementaciones concretas.

---

## 4️⃣ Haz las expresiones inmutables cuando sea posible

Por ejemplo:

```java
private final Expresion izquierda;
```

Esto facilita reutilizarlas.

---

## 5️⃣ Separa contexto y gramática

Evita mezclar los datos de evaluación con la estructura de las expresiones.

---

## 6️⃣ Gestiona los errores

Define qué ocurre cuando:

```text
falta una variable
una expresión es inválida
un operador no existe
```

---

## 7️⃣ Controla la complejidad

En sistemas reales considera límites de:

```text
profundidad
longitud de expresión
número de nodos
tiempo de evaluación
```

---

## 8️⃣ Utiliza herramientas existentes cuando convenga

No debemos construir un intérprete completo si una biblioteca consolidada proporciona exactamente lo que necesitamos.

---

# 🆚 Interpreter vs. Strategy

Ambos encapsulan comportamiento.

Pero su intención es diferente.

| Interpreter | Strategy |
|---|---|
| Representa reglas de un lenguaje | Encapsula algoritmos |
| Utiliza una gramática | Utiliza una interfaz de estrategias |
| Combina expresiones | Intercambia comportamientos |
| Puede construir árboles | Normalmente selecciona un algoritmo |
| Evalúa expresiones | Ejecuta una estrategia |

Podemos resumir:

```text
STRATEGY
↓
¿QUÉ ALGORITMO UTILIZO?
```

```text
INTERPRETER
↓
¿QUÉ SIGNIFICA ESTA EXPRESIÓN?
```

---

# 🆚 Interpreter vs. Visitor

Ambos pueden trabajar con árboles de expresiones.

Pero su intención es diferente.

| Interpreter | Visitor |
|---|---|
| Representa y evalúa reglas | Añade operaciones sobre objetos |
| Cada expresión puede evaluarse | Cada elemento acepta visitantes |
| Gramática orientada a objetos | Operaciones separadas de elementos |
| Utiliza `interpretar()` | Utiliza `aceptar()` y `visitar()` |
| Se centra en el significado | Se centra en las operaciones |

En una aplicación real ambos pueden colaborar.

Por ejemplo, podemos construir un árbol de expresiones y utilizar visitantes para:

```text
evaluarlo
mostrarlo
validarlo
optimizarlo
```

En ese diseño, la evaluación puede trasladarse a visitantes en lugar de implementarse mediante `interpretar()` en cada nodo.

---

# 🆚 Interpreter vs. Composite

Esta relación es especialmente interesante.

Composite permite construir:

```text
estructuras jerárquicas
```

Interpreter utiliza frecuentemente:

```text
árboles de expresiones
```

Conceptualmente:

```text
COMPOSITE
↓
CÓMO ORGANIZAMOS LOS OBJETOS
```

```text
INTERPRETER
↓
CÓMO INTERPRETAMOS SU SIGNIFICADO
```

Nuestro árbol:

```text
AND
├── Variable
└── OR
    ├── Variable
    └── Variable
```

tiene una estructura muy próxima a Composite.

---

# 🆚 Interpreter vs. Chain of Responsibility

| Interpreter | Chain of Responsibility |
|---|---|
| Evalúa expresiones | Procesa peticiones |
| Utiliza reglas gramaticales | Utiliza manejadores |
| Puede construir árboles | Construye cadenas |
| Se centra en significado | Se centra en procesamiento |
| Los nodos combinan resultados | Los handlers deciden continuar |

---

# 🆚 Interpreter vs. Template Method

| Interpreter | Template Method |
|---|---|
| Representa reglas de un lenguaje | Define un algoritmo general |
| Utiliza expresiones | Utiliza pasos |
| La estructura puede ser recursiva | El flujo suele ser fijo |
| Interpreta un árbol | Personaliza etapas |
| Suele utilizar composición | Se basa en herencia |

---

# 🧠 Principios relacionados

Interpreter conecta con varios principios importantes.

## 🧩 Encapsular lo que cambia

Las reglas pueden representarse mediante objetos especializados.

---

## 🎯 Responsabilidad única

Cada expresión implementa una operación concreta.

---

## ➕ Open/Closed Principle

Podemos incorporar nuevos tipos de expresiones sin modificar necesariamente las existentes.

---

## 🧱 Programar hacia abstracciones

Trabajamos mediante:

```java
Expresion
```

---

## ♻️ Composición

Podemos construir expresiones complejas combinando expresiones más sencillas.

---

## 🔒 Encapsulación

Cada objeto controla su propia lógica de interpretación.

---

# 📌 Resumen

En este capítulo hemos aprendido que:

- Interpreter pertenece a los patrones de comportamiento.
- Permite representar reglas de un lenguaje mediante objetos.
- Utiliza una gramática.
- Distingue expresiones terminales y no terminales.
- `AbstractExpression` define el contrato común.
- `TerminalExpression` representa elementos básicos.
- `NonterminalExpression` combina otras expresiones.
- `Context` proporciona información de evaluación.
- El cliente construye y evalúa expresiones.
- Los árboles permiten representar expresiones complejas.
- La interpretación suele realizarse recursivamente.
- Podemos combinar operadores como `AND`, `OR` y `NOT`.
- Podemos reutilizar expresiones con diferentes contextos.
- Construir un árbol no es lo mismo que analizar texto.
- Lexer, Parser e Interpreter tienen responsabilidades diferentes.
- Interpreter resulta apropiado para lenguajes pequeños.
- Las gramáticas complejas pueden requerir herramientas especializadas.
- Interpreter y Composite están estrechamente relacionados.
- Visitor puede utilizarse para realizar operaciones adicionales sobre árboles de expresiones.
- No todo conjunto de condiciones necesita Interpreter.

La pregunta fundamental de Interpreter es:

> **¿Tenemos un pequeño lenguaje cuyas reglas queremos representar mediante objetos para poder construir y evaluar expresiones?**

---

# 🎓 Conclusiones

Interpreter introduce una idea especialmente interesante:

> **Las reglas de un lenguaje también pueden convertirse en objetos.**

Sin Interpreter podemos terminar con:

```text
ControlAcceso
    │
    ├── if ACTIVO
    ├── if PREMIUM
    ├── if ADMIN
    ├── if BLOQUEADO
    └── múltiples combinaciones
```

Con Interpreter:

```text
Expresion
    │
    ├── Variable
    ├── ExpresionAnd
    ├── ExpresionOr
    └── ExpresionNot
```

Y podemos construir:

```text
             AND
            /   \
         ACTIVO   OR
                 /  \
             PREMIUM ADMIN
```

Cada expresión sabe interpretar su propia responsabilidad.

Esto nos permite crear reglas:

```text
reutilizables
combinables
extensibles
```

Pero debemos recordar que esta flexibilidad tiene un coste.

Podemos necesitar:

```text
más clases
más objetos
análisis sintáctico
gestión de errores
```

Por eso seguimos aplicando nuestra metodología:

```text
PROBLEMA
   ↓
CONTEXTO
   ↓
¿TENEMOS UN LENGUAJE
CON REGLAS DEFINIDAS?
   ↓
¿NECESITAMOS COMBINAR
EXPRESIONES?
   ↓
¿LA GRAMÁTICA ES
SUFICIENTEMENTE SIMPLE?
   ↓
¿EXISTEN ALTERNATIVAS
MÁS SENCILLAS?
   ↓
¿INTERPRETER APORTA VALOR?
```

No utilizamos Interpreter simplemente porque tengamos varios condicionales.

Lo utilizamos cuando **existe un pequeño lenguaje cuyas expresiones necesitamos representar, combinar e interpretar mediante objetos**.

> **Interpreter convierte las reglas de un lenguaje en objetos capaces de comprender y evaluar su significado.**

---

# 🔄 PARTE IV — PATRONES DE COMPORTAMIENTO

Hasta ahora:

```text
17. Strategy
       ↓
Intercambiar algoritmos

18. Observer
       ↓
Notificar cambios

19. Command
       ↓
Encapsular operaciones

20. State
       ↓
Cambiar comportamiento según estado

21. Template Method
       ↓
Definir estructura y personalizar pasos

22. Chain of Responsibility
       ↓
Encadenar manejadores

23. Mediator
       ↓
Centralizar comunicación

24. Memento
       ↓
Guardar y restaurar estado

25. Iterator
       ↓
Recorrer colecciones

26. Visitor
       ↓
Separar operaciones de elementos

27. Interpreter
       ↓
Representar e interpretar expresiones
```

Con este capítulo hemos estudiado once patrones de comportamiento del catálogo GoF.

En conjunto hemos aprendido diferentes formas de:

```text
intercambiar comportamientos
notificar cambios
encapsular operaciones
gestionar estados
definir algoritmos
encadenar responsabilidades
coordinar objetos
guardar estados
recorrer colecciones
separar operaciones
interpretar expresiones
```

Y, sobre todo, hemos reforzado una idea fundamental:

> **Los patrones de diseño no son soluciones que debamos aplicar automáticamente, sino herramientas para resolver problemas concretos de diseño.**

---

# 🖼️ Infografía

Aquí os dejo una infografía sobre este **capítulo 27**.

![Infografía](infografia/P4-C27.PNG)

---

**📚 Patrones de Diseño desde Cero**

*Aprende a diseñar software mantenible con ejemplos reales.*