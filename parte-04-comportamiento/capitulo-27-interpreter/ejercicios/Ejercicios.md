# 📝 Ejercicios propuestos

## Ejercicio 1 - Operador XOR

Implementa:

```java
ExpresionXor
```

Comprueba:

```text
true XOR false = true
```

```text
true XOR true = false
```

---

## Ejercicio 2 - Expresiones compuestas

Construye:

```text
ACTIVO AND NOT BLOQUEADO
```

Utilizando:

```java
ExpresionAnd
ExpresionNot
Variable
```

---

## Ejercicio 3 - Reutilizar expresiones

Construye una expresión una sola vez.

Evalúala mediante diferentes contextos.

Comprueba que el resultado cambia sin modificar el árbol.

---

## Ejercicio 4 - Operadores matemáticos

Diseña un intérprete para:

```text
SUMA
RESTA
MULTIPLICACION
```

Por ejemplo:

```text
(10 + 20) * 3
```

Resultado esperado:

```text
90
```

---

## Ejercicio 5 - Gramática

Define una gramática sencilla para:

```text
SUMAR 10 20
```

```text
RESTAR 30 5
```

```text
MULTIPLICAR 4 6
```

Identifica:

```text
terminales
no terminales
operadores
```

---

## Ejercicio 6 - Parser sencillo

Implementa un parser que transforme:

```text
ACTIVO AND PREMIUM
```

en:

```java
new ExpresionAnd(
    new Variable("ACTIVO"),
    new Variable("PREMIUM")
);
```

Empieza admitiendo únicamente expresiones sin paréntesis.

---

## Ejercicio 7 - Paréntesis y precedencia

Amplía el parser para interpretar:

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

Respeta:

```text
NOT
AND
OR
```

según la precedencia definida.

---

## Ejercicio 8 - Variables desconocidas

Evalúa:

```text
VARIABLE_INEXISTENTE
```

sin definirla en el contexto.

Comprueba qué excepción se produce.

Propón una estrategia de gestión de errores.

---

## Ejercicio 9 - Interpreter vs. Strategy

Analiza:

### Caso A

Queremos cambiar entre distintos algoritmos de compresión.

### Caso B

Queremos evaluar reglas lógicas combinables.

### Caso C

Queremos elegir entre diferentes sistemas de pago.

### Caso D

Queremos interpretar un pequeño lenguaje matemático.

Decide entre:

```text
Strategy
Interpreter
```

y justifica.

---

## Ejercicio 10 - Interpreter + Visitor

Utiliza un árbol de expresiones.

Diseña un visitante que genere una representación textual:

```text
(ACTIVO AND PREMIUM)
```

Y otro que cuente:

```text
número de variables
número de operadores
```

Reflexiona sobre cómo pueden colaborar ambos patrones.