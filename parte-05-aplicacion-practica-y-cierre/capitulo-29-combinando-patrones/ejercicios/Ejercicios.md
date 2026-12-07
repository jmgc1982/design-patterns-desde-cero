# 📝 Ejercicios propuestos

El objetivo de estos ejercicios no es utilizar el mayor número posible de patrones.

El objetivo es comprender cómo diferentes patrones pueden colaborar para resolver problemas complementarios.

---

## Ejercicio 1 - Nuevo proveedor de pago

Imagina que tenemos una biblioteca externa:

```java
public class ServicioPagoExterno {

    public boolean cobrar(
            String moneda,
            long centimos) {

        return true;
    }
}
```

Implementa un Adapter que permita utilizarla mediante:

```java
EstrategiaPago
```

Comprueba que no necesitas modificar:

```text
Pedido

TiendaFacade

EstadoPedido
```

Identifica la función de Strategy y Adapter.

---

## Ejercicio 2 - Nueva notificación

Implementa:

```java
NotificadorPush
```

como un nuevo observador.

Haz que únicamente muestre una notificación cuando el pedido cambia a:

```text
ENVIADO

ENTREGADO
```

Comprueba que no necesitas modificar la clase `Pedido`.

---

## Ejercicio 3 - Estado DEVUELTO

Amplía el ciclo de vida del pedido.

```text
ENTREGADO
    ↓
DEVUELTO
```

Analiza:

- Qué operaciones están permitidas.
- Qué reglas deben modificarse.
- Qué ocurre con el pago.
- Qué notificaciones deben enviarse.
- Qué pruebas necesitas incorporar.

No implementes una devolución de dinero real.

Diseña una simulación que permita representar el proceso correctamente.

---

## Ejercicio 4 - Strategy + Decorator

Crea un decorador para las estrategias de pago:

```text
LoggingPagoDecorator
```

Debe registrar:

```text
Inicio del pago

Resultado del pago

Tiempo de ejecución
```

sin modificar las estrategias originales.

Conceptualmente:

```text
Pedido
    ↓
LoggingPagoDecorator
    ↓
PagoBancoAdapter
    ↓
PasarelaBancaria
```

Explica qué aporta cada patrón.

---

## Ejercicio 5 - Command + Memento

Diseña un editor de texto con las operaciones:

```text
Escribir

Eliminar

Reemplazar
```

Utiliza Command para encapsular las operaciones.

Utiliza Memento para guardar el estado anterior.

Implementa:

```text
Undo
```

Como ampliación, incorpora Redo.

---

## Ejercicio 6 - Composite + Iterator + Visitor

Diseña un sistema de archivos.

```text
Directorio
    │
    ├── Archivo A
    └── Directorio
           ├── Archivo B
           └── Archivo C
```

Utiliza:

```text
Composite
    └── Representar la jerarquía

Iterator
    └── Recorrer los elementos

Visitor
    └── Calcular el tamaño total
```

Añade un segundo visitante que genere un informe textual.

---

## Ejercicio 7 - Strategy + Factory Method

Diseña una jerarquía de creadores de estrategias de pago.

Por ejemplo:

```text
CreadorPago
    │
    ├── CreadorPayPal
    └── CreadorBanco
```

Cada creador debe proporcionar una implementación de:

```java
EstrategiaPago
```

Compara esta solución con la selección directa realizada en `Main`.

Justifica cuándo tendría sentido introducir Factory Method y cuándo resultaría innecesario.

---

## Ejercicio 8 - Simplificar nuestra tienda

Imagina que cambian los requisitos:

```text
Solo existe un método de pago.

No existen servicios externos.

Solo tenemos dos estados.

No necesitamos notificaciones.
```

Analiza nuestra implementación.

¿Qué patrones podrían dejar de ser necesarios?

Diseña una alternativa más sencilla.

El objetivo es aprender que también podemos eliminar patrones cuando dejan de aportar valor.

---

## Ejercicio 9 - Detectar sobrediseño

Analiza la siguiente propuesta:

```text
TiendaFacade
    ↓
TiendaMediator
    ↓
PedidoFactory
    ↓
PedidoBuilder
    ↓
PedidoProxy
    ↓
PedidoDecorator
    ↓
Pedido
```

No disponemos de requisitos adicionales que justifiquen estas clases.

Responde:

- ¿Qué problema resuelve cada patrón?
- ¿Existen responsabilidades duplicadas?
- ¿Qué componentes podrían eliminarse?
- ¿Qué información necesitarías antes de aceptar este diseño?

Propón una solución razonada.

---

## Ejercicio 10 - Ampliar la tienda online

Incorpora nuevos requisitos:

```text
Reserva de inventario

Validación de pedidos

Descuentos

Generación de facturas

Envío de productos
```

Considera los siguientes patrones:

```text
Chain of Responsibility

Strategy

Builder

Facade

Observer
```

Identifica qué problema podría resolver cada uno.

No es obligatorio utilizarlos todos.

Realiza un diagrama UML mediante PlantUML que represente tu propuesta.

---

## Ejercicio 11 - Pruebas de colaboración

Amplía `PruebasTienda` para comprobar:

- Un pedido cancelado no puede pagarse.
- Un pedido entregado no puede enviarse de nuevo.
- Un pago rechazado no genera un cambio de estado.
- Un observador eliminado no recibe eventos posteriores.
- Un fallo en un observador no impide intentar notificar a los restantes.
- Un Adapter rechaza una conversión monetaria que no puede realizarse de forma exacta.
- Un importe negativo no permite crear un pedido.

Identifica qué patrones intervienen en cada prueba.

---

## Ejercicio 12 - Diseñar tu propia combinación

Selecciona uno de los siguientes proyectos:

```text
Biblioteca digital

Sistema de reservas

Escuela online

Editor gráfico

Videojuego

Aplicación de gestión empresarial
```

Identifica al menos tres problemas de diseño independientes.

Para cada problema completa:

| Problema | Patrón candidato | Responsabilidad | Justificación |
|---|---|---|---|
| ... | ... | ... | ... |

Después:

1. Diseña la colaboración entre los componentes.
2. Realiza un diagrama de clases.
3. Realiza un diagrama de secuencia.
4. Implementa una versión simplificada en Java.
5. Comprueba su funcionamiento.
6. Analiza qué patrones podrían eliminarse si cambian los requisitos.

Este ejercicio servirá como preparación para el proyecto final de la serie.