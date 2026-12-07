# 📚 Patrones de Diseño desde Cero

> **Aprende a diseñar software mantenible con ejemplos reales.**

# 📖 Capítulo 29 - Combinando patrones

> **📚 Patrones de Diseño desde Cero**  
> **🚀 Parte V - Aplicación práctica y cierre**

---

## 🧠 Introducción

Durante los capítulos anteriores hemos estudiado los **23 patrones de diseño clásicos del catálogo GoF (Gang of Four)**.

Hemos aprendido a resolver diferentes problemas relacionados con:

- La creación de objetos.
- La organización de clases y objetos.
- La comunicación entre componentes.
- La distribución de responsabilidades.
- La evolución del comportamiento.
- La extensibilidad y mantenibilidad del software.

En el capítulo anterior, **¿Cómo elegir el patrón adecuado?**, aprendimos que conocer los patrones no significa necesariamente saber aplicarlos correctamente.

Recordamos una metodología fundamental:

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

Sin embargo, hasta ahora hemos estudiado la mayoría de los patrones de manera individual.

En los proyectos reales, la situación suele ser diferente.

Una aplicación puede tener múltiples problemas de diseño que necesitan soluciones distintas.

Imaginemos una tienda online:

```text
TIENDA ONLINE
    │
    ├── Usuarios
    ├── Productos
    ├── Carrito
    ├── Pedidos
    ├── Pagos
    ├── Inventario
    ├── Envíos
    ├── Notificaciones
    └── Facturación
```

Cada componente tiene sus propias responsabilidades.

Y cada problema puede necesitar una solución diferente.

Por ejemplo:

```text
Pagos          → Strategy

APIs externas  → Adapter

Pedidos        → State

Notificaciones → Observer

Compra         → Facade
```

Pero ahora aparece una nueva pregunta:

> **¿Cómo podemos hacer que todos estos patrones colaboren dentro de una misma aplicación sin convertir nuestro diseño en algo innecesariamente complejo?**

Este será el objetivo del capítulo.

---

# 🎯 Objetivos de aprendizaje

Al finalizar este capítulo deberías ser capaz de:

- Comprender por qué los patrones de diseño pueden combinarse.
- Identificar problemas independientes dentro de una misma aplicación.
- Comprender cómo colaboran diferentes patrones.
- Diferenciar las responsabilidades de cada patrón.
- Identificar combinaciones habituales de patrones GoF.
- Diseñar una solución utilizando varios patrones complementarios.
- Implementar una aplicación Java utilizando Strategy, Adapter, State, Observer y Facade.
- Comprender las relaciones entre los participantes de diferentes patrones.
- Representar arquitecturas mediante diagramas UML.
- Comprender el flujo de ejecución entre los componentes.
- Aplicar los principios SOLID en diseños que combinan patrones.
- Evitar dependencias innecesarias entre patrones.
- Reconocer el riesgo de sobrediseño.
- Evaluar cuándo una combinación de patrones aporta valor.
- Refactorizar progresivamente una aplicación.
- Realizar pruebas unitarias y de integración.
- Justificar las decisiones de diseño adoptadas.

---

# ❌ El problema

Imaginemos que estamos desarrollando una pequeña aplicación de comercio electrónico.

Inicialmente necesitamos implementar una operación:

```text
Realizar una compra
```

Para ello debemos:

```text
Crear pedido
      ↓
Seleccionar método de pago
      ↓
Procesar pago
      ↓
Actualizar estado
      ↓
Enviar notificación
```

Una primera solución podría consistir en concentrar toda esta lógica dentro de una única clase.

Por ejemplo:

```java
public class TiendaOnline {

    public void comprar(String producto, double cantidad, String metodoPago) {

        System.out.println("Creando pedido");

        if (metodoPago.equals("TARJETA")) {

            System.out.println("Pagando con tarjeta");

        } else if (metodoPago.equals("PAYPAL")) {

            System.out.println("Pagando con PayPal");
        }

        System.out.println("Actualizando estado del pedido");

        System.out.println("Enviando email");
    }
}
```

Esta implementación es una simulación muy sencilla.

Para determinados escenarios podría ser suficiente.

Pero el sistema empieza a crecer.

---

# 📈 El problema crece

Aparecen nuevos requisitos.

## Nuevos métodos de pago

```text
Tarjeta
PayPal
Bizum
Transferencia bancaria
```

## Nuevos proveedores externos

```text
API bancaria
Pasarela de pagos
Proveedor internacional
```

## Nuevos estados del pedido

```text
CREADO
PAGADO
ENVIADO
ENTREGADO
CANCELADO
```

## Nuevos sistemas de notificación

```text
Email
SMS
Push
Auditoría
```

## Nuevas operaciones

```text
Comprar
Cancelar pedido
Enviar pedido
Confirmar entrega
```

Nuestra clase inicial podría terminar así:

```text
TiendaOnline
    │
    ├── crearPedido()
    ├── validarPedido()
    ├── pagarConTarjeta()
    ├── pagarConPayPal()
    ├── pagarConBizum()
    ├── conectarBanco()
    ├── convertirImporte()
    ├── actualizarEstado()
    ├── cancelarPedido()
    ├── enviarPedido()
    ├── enviarEmail()
    ├── enviarSMS()
    ├── enviarPush()
    └── registrarAuditoria()
```

Cada nuevo requisito obliga a modificar la misma clase.

La aplicación comienza a concentrar demasiadas responsabilidades.

---

# ⚠️ ¿Qué problemas aparecen?

Podemos encontrarnos con:

- Alto acoplamiento.
- Baja cohesión.
- Condicionales crecientes.
- Responsabilidades mezcladas.
- Dependencias directas con servicios externos.
- Dificultad para realizar pruebas independientes.
- Duplicación de código.
- Mayor dificultad para incorporar nuevas funcionalidades.
- Mayor riesgo de introducir errores al modificar código existente.

El problema principal es que estamos intentando resolver:

```text
Muchos problemas diferentes
            ↓
Dentro de un mismo componente
```

Por tanto, antes de introducir patrones debemos identificar y separar esos problemas.

---

# 💡 Motivación

En lugar de preguntarnos:

> ¿Qué patrones podemos utilizar?

Debemos preguntarnos:

> ¿Qué problemas de diseño tenemos realmente?

Analizando nuestra aplicación identificamos cinco problemas.

| Problema | Necesidad |
|---|---|
| Diferentes métodos de pago | Intercambiar algoritmos |
| Proveedor externo incompatible | Adaptar interfaces |
| Ciclo de vida del pedido | Gestionar comportamiento por estado |
| Diferentes destinatarios de notificaciones | Comunicar cambios |
| Proceso de compra complejo | Simplificar su utilización |

Cada problema tiene una intención diferente.

Y cada intención puede conducirnos hacia un patrón distinto.

```text
Intercambiar algoritmos
            ↓
         Strategy

Adaptar interfaces
            ↓
         Adapter

Gestionar estados
            ↓
          State

Notificar cambios
            ↓
         Observer

Simplificar operaciones
            ↓
          Facade
```

No estamos intentando introducir cinco patrones artificialmente.

Estamos seleccionando cinco posibles soluciones para cinco problemas diferentes.

---

# 🧩 La solución: combinar patrones complementarios

Podemos distribuir las responsabilidades de nuestra aplicación de la siguiente manera:

```text
                 CLIENTE
                    │
                    ▼
              TiendaFacade
                    │
                    ▼
                  Pedido
                 /  |   \
                /   |    \
               ▼    ▼     ▼
          Strategy State Observer
               │
               ▼
             Adapter
               │
               ▼
          API bancaria
```

Cada patrón tiene una responsabilidad concreta.

## Strategy

Decide cómo realizar el pago.

## Adapter

Traduce nuestro contrato de pago a la interfaz de un proveedor externo.

## State

Controla qué operaciones están permitidas según el estado del pedido.

## Observer

Comunica los cambios de estado a los componentes interesados.

## Facade

Proporciona una operación sencilla para iniciar el proceso de compra.

La idea fundamental es:

> **Los patrones no compiten necesariamente entre sí. Pueden resolver problemas complementarios dentro de un mismo diseño.**

---

# 🧠 ¿Qué significa combinar patrones?

Combinar patrones no significa simplemente tener varias clases que implementan diferentes patrones dentro de un proyecto.

Significa diseñar una colaboración en la que:

```text
Cada patrón
    ↓
Resuelve un problema concreto
    ↓
Mantiene una responsabilidad definida
    ↓
Colabora con otros componentes
    ↓
Contribuye a una solución común
```

Por ejemplo, Strategy y Adapter pueden aparecer juntos.

```text
Pedido
    │
    ▼
EstrategiaPago
    ▲
    │
PagoBancoAdapter
    │
    ▼
PasarelaBancaria
```

Strategy permite intercambiar métodos de pago.

Adapter permite integrar una pasarela bancaria incompatible.

Ambos participan en el mismo proceso, pero sus intenciones son diferentes.

---

# 🏗️ Caso práctico: aplicación de comercio electrónico

Vamos a construir una aplicación simplificada que permita:

- Crear pedidos.
- Seleccionar diferentes métodos de pago.
- Integrar una API bancaria externa.
- Procesar pagos.
- Gestionar los estados del pedido.
- Notificar cambios de estado.
- Simplificar el proceso de compra mediante una fachada.

Trabajaremos con los siguientes patrones:

```text
1. Strategy
2. Adapter
3. State
4. Observer
5. Facade
```

Utilizaremos Java 21, sin necesidad de frameworks ni bibliotecas externas.

El objetivo no es desarrollar una tienda online completa.

El objetivo es comprender cómo pueden colaborar diferentes patrones dentro de un mismo sistema.

Los pagos, las notificaciones y los servicios externos serán simulados.

---

# 📋 Requisitos del sistema

Antes de diseñar nuestra solución definiremos los requisitos.

## Requisito 1 - Métodos de pago

El cliente puede seleccionar entre diferentes métodos de pago.

Inicialmente:

```text
Pago mediante PayPal
Pago mediante proveedor bancario
```

Podremos añadir otros métodos posteriormente.

## Requisito 2 - Integración externa

El proveedor bancario utiliza una interfaz diferente a la esperada por nuestra aplicación.

Además, recibe los importes en céntimos.

## Requisito 3 - Estados del pedido

Un pedido puede encontrarse en:

```text
CREADO
PAGADO
ENVIADO
ENTREGADO
CANCELADO
```

Cada estado permite determinadas operaciones.

## Requisito 4 - Notificaciones

Cuando cambia el estado de un pedido, los componentes interesados deben recibir una notificación.

Por ejemplo:

```text
Email
Auditoría
```

## Requisito 5 - Simplificación

El cliente debe poder realizar una compra utilizando una operación sencilla.

Por ejemplo:

```java
tienda.comprar("PED-001", new BigDecimal("149.99"), metodoPago);
```

No debería tener que configurar manualmente todos los componentes internos para cada compra.

---

# 🔍 Selección de patrones

Aplicaremos la metodología estudiada en el capítulo anterior.

| Problema identificado | Qué cambia | Patrón seleccionado |
|---|---|---|
| Diferentes formas de pagar | Algoritmo de pago | Strategy |
| Incompatibilidad con el banco | Interfaz y formato del importe | Adapter |
| Operaciones según el estado | Comportamiento del pedido | State |
| Comunicación de cambios | Destinatarios y reacciones | Observer |
| Complejidad del proceso de compra | Coordinación de operaciones | Facade |

Cada patrón se selecciona por su intención.

No por la similitud de su estructura con otros patrones.

---

# ☕ Implementación en Java

Desarrollaremos nuestra aplicación progresivamente.

---

# 1️⃣ Strategy - Métodos de pago

Recordemos lo estudiado en el **Capítulo 17 — Strategy**.

Strategy permite encapsular diferentes algoritmos y hacerlos intercambiables.

En nuestro sistema queremos que el pedido pueda procesar pagos sin depender de un proveedor concreto.

Definiremos una interfaz común.

---

## EstrategiaPago.java

```java
import java.math.BigDecimal;

public interface EstrategiaPago {

    boolean pagar(BigDecimal cantidad);
}
```

El resultado indicará:

```text
true  → Pago aceptado

false → Pago rechazado
```

El contrato es común para todas las estrategias.

Utilizaremos `BigDecimal` para representar importes monetarios evitando los problemas habituales de precisión de los números en coma flotante.

Para simplificar el ejemplo, todos los importes estarán expresados en euros.

---

## PagoPayPal.java

```java
import java.math.BigDecimal;

public class PagoPayPal implements EstrategiaPago {

    @Override
    public boolean pagar(BigDecimal cantidad) {
        System.out.println("[PayPal] Procesando pago de " + cantidad + " EUR");
        return true;
    }
}
```

Esta clase representa una estrategia concreta.

El pago siempre se acepta en nuestra simulación.

No existe una conexión real con PayPal.

---

# 📊 Estructura inicial de Strategy

```text
          EstrategiaPago
                 ▲
                 │
             PagoPayPal
```

Podríamos añadir posteriormente:

```text
          EstrategiaPago
                 ▲
       ┌─────────┼─────────┐
       │         │         │
    PayPal     Bizum    Tarjeta
```

El cliente no necesita conocer los detalles de cada algoritmo.

---

# 2️⃣ Adapter - Integración de un proveedor bancario

Ahora necesitamos integrar una biblioteca bancaria externa.

El problema es que su interfaz no coincide con nuestra interfaz `EstrategiaPago`.

Nuestro sistema espera:

```java
boolean pagar(BigDecimal cantidad);
```

Pero el proveedor externo utiliza:

```java
boolean ejecutarTransaccion(long centimos);
```

Tenemos dos incompatibilidades:

```text
Nombre y contrato de la operación

Representación del importe monetario
```

Aquí aparece el patrón estudiado en el **Capítulo 10 - Adapter**.

---

## PasarelaBancaria.java

Esta clase simula una biblioteca externa.

```java
public class PasarelaBancaria {

    public boolean ejecutarTransaccion(long centimos) {

        System.out.println("[Banco] Procesando " + centimos + " céntimos");

        // Límite simulado de 1.000 EUR.

        return centimos > 0 && centimos <= 100_000;
    }
}
```

Imaginemos que no podemos modificar su código.

Necesitamos adaptar nuestra interfaz a la que proporciona la biblioteca.

---

## PagoBancoAdapter.java

```java
import java.math.BigDecimal;
import java.util.Objects;

public class PagoBancoAdapter implements EstrategiaPago {

    private final PasarelaBancaria banco;

    public PagoBancoAdapter(PasarelaBancaria banco) {

        this.banco = Objects.requireNonNull(banco);
    }

    @Override
    public boolean pagar(BigDecimal cantidad) {

        long centimos = cantidad.movePointRight(2).longValueExact();
        return banco.ejecutarTransaccion(centimos);
    }
}
```

El Adapter transforma:

```text
149.99 EUR
```

en:

```text
14999 céntimos
```

Y adapta la llamada:

```java
pagar(cantidad);
```

a:

```java
banco.ejecutarTransaccion(centimos);
```

Utilizamos `longValueExact()` para evitar truncamientos silenciosos.

Si el importe no puede representarse exactamente mediante un número entero de céntimos o supera el rango de `long`, se producirá una excepción.

---

# 🤝 Strategy + Adapter

Ahora podemos trabajar con dos estrategias:

```text
              EstrategiaPago
                     ▲
                     │
            ┌────────┴───────────┐
            │                    │
       PagoPayPal        PagoBancoAdapter
                                  │
                                  ▼
                          PasarelaBancaria
```

Observa algo importante.

`PagoBancoAdapter` cumple dos funciones relacionadas:

- Desde la perspectiva del pedido, es una estrategia de pago.
- Desde la perspectiva del proveedor externo, es un adaptador.

Una misma clase puede participar en varios patrones dependiendo de su contexto.

Strategy permite sustituir métodos de pago.

Adapter permite integrar interfaces incompatibles.

No necesitamos modificar el contrato de Strategy para incorporar el proveedor bancario.

---

# 📊 UML - Strategy + Adapter

![Diagrama UML](./imagenes/UML.png)

---

# 3️⃣ State - Ciclo de vida del pedido

Recordemos lo estudiado en el **Capítulo 20 — State**.

State permite que un objeto cambie su comportamiento dependiendo de su estado interno.

En nuestra aplicación, un pedido no puede realizar cualquier operación en cualquier momento.

Por ejemplo:

```text
Un pedido creado puede pagarse.

Un pedido pagado puede enviarse.

Un pedido enviado puede entregarse.

Un pedido creado puede cancelarse.
```

Pero no debería ser posible:

```text
Enviar un pedido no pagado.

Pagar dos veces el mismo pedido.

Entregar un pedido no enviado.

Modificar un pedido cancelado.
```

Podríamos implementar numerosos condicionales.

Sin embargo, queremos encapsular las reglas de comportamiento correspondientes a cada estado.

---

# 🔄 Transiciones permitidas

```text
CREADO
   │
   ├── cancelar ─────────────► CANCELADO
   │
   └── pagar correctamente
             │
             ▼
           PAGADO
             │
           enviar
             │
             ▼
           ENVIADO
             │
           entregar
             │
             ▼
          ENTREGADO
```

Si el pago es rechazado:

```text
CREADO
   │
   └── pago rechazado
             │
             ▼
           CREADO
```

Para mantener el ejemplo sencillo, solo permitiremos cancelar pedidos que todavía no se han pagado.

Cancelar un pedido pagado requeriría implementar un proceso de devolución o reembolso, que queda fuera del alcance de este capítulo.

---

## SituacionPedido.java

Utilizaremos un `enum` para identificar públicamente los estados.

```java
public enum SituacionPedido {

    CREADO,
    PAGADO,
    ENVIADO,
    ENTREGADO,
    CANCELADO
}
```

El `enum` nos permite consultar el estado sin exponer los objetos que implementan el comportamiento interno.

---

## EstadoPedido.java

Definiremos el contrato de los estados.

En este archivo incluiremos también sus implementaciones concretas, con visibilidad de paquete, para mantener compacto el ejemplo.

```java
import java.math.BigDecimal;

interface EstadoPedido {

    SituacionPedido situacion();

    default EstadoPedido pagar(BigDecimal cantidad, EstrategiaPago estrategia) {
        throw new IllegalStateException("No se puede pagar desde " + situacion());
    }

    default EstadoPedido enviar() {
        throw new IllegalStateException("No se puede enviar desde " + situacion());
    }

    default EstadoPedido entregar() {
        throw new IllegalStateException("No se puede entregar desde " + situacion());
    }

    default EstadoPedido cancelar() {
        throw new IllegalStateException("No se puede cancelar desde " + situacion());
    }
}


final class EstadoCreado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.CREADO;
    }

    @Override
    public EstadoPedido pagar(BigDecimal cantidad, EstrategiaPago estrategia) {

        boolean aceptado = estrategia.pagar(cantidad);

        if (aceptado) {
            return new EstadoPagado();
        }

        return this;
    }

    @Override
    public EstadoPedido cancelar() {
        return new EstadoCancelado();
    }
}


final class EstadoPagado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.PAGADO;
    }

    @Override
    public EstadoPedido enviar() {
        return new EstadoEnviado();
    }
}


final class EstadoEnviado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.ENVIADO;
    }

    @Override
    public EstadoPedido entregar() {
        return new EstadoEntregado();
    }
}


final class EstadoEntregado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.ENTREGADO;
    }
}


final class EstadoCancelado implements EstadoPedido {

    @Override
    public SituacionPedido situacion() {
        return SituacionPedido.CANCELADO;
    }
}
```

Cada estado implementa únicamente las operaciones que tiene permitidas.

Las operaciones no permitidas utilizan la implementación predeterminada de la interfaz y lanzan una excepción.

---

# 🤝 State + Strategy

Observa el método de `EstadoCreado`:

```java
@Override
public EstadoPedido pagar(
        BigDecimal cantidad,
        EstrategiaPago estrategia) {

    boolean aceptado =
            estrategia.pagar(cantidad);

    if (aceptado) {

        return new EstadoPagado();
    }

    return this;
}
```

Aquí están colaborando dos patrones.

## State

Determina si el pedido puede realizar un pago.

## Strategy

Determina cómo realizar ese pago.

Podemos resumirlo:

```text
STATE
   ↓
¿PUEDO REALIZAR ESTA OPERACIÓN?
```

```text
STRATEGY
   ↓
¿CÓMO REALIZO ESTA OPERACIÓN?
```

Y ambos trabajan conjuntamente.

```text
EstadoCreado
      │
      ├── Permite pagar
      │
      ▼
EstrategiaPago
      │
      ├── Pago aceptado
      │       └── EstadoPagado
      │
      └── Pago rechazado
              └── EstadoCreado
```

Si el pedido ya está pagado, State rechazará una nueva operación de pago antes de invocar a la estrategia.

De esta manera evitamos repetir accidentalmente una operación dentro de este modelo secuencial.

Esto no sustituye los mecanismos de idempotencia necesarios en un sistema de pagos real.

---

# 📊 UML - State

Podemos representar las transiciones mediante un diagrama de estados de PlantUML.

![Diagrama UML](./imagenes/UML2.png)

El diagrama nos permite comprender el comportamiento del pedido independientemente de cómo se implementen los pagos.

---

# 4️⃣ Observer - Notificaciones del pedido

Ahora necesitamos comunicar los cambios de estado.

Cuando un pedido cambia a:

```text
PAGADO
```

podríamos querer:

```text
Enviar un email.

Registrar una operación de auditoría.

Actualizar estadísticas.
```

También cuando pasa a:

```text
ENVIADO
```

o:

```text
ENTREGADO
```

podemos necesitar diferentes reacciones.

No queremos que la clase `Pedido` conozca directamente todos los servicios de notificación.

Aquí aparece el patrón estudiado en el **Capítulo 18 — Observer**.

---

## EventoPedido.java

Crearemos un objeto que represente un cambio de estado.

Utilizaremos un `record` de Java.

```java
public record EventoPedido(

    String idPedido,

    SituacionPedido estadoAnterior,

    SituacionPedido estadoActual

) {
}
```

Este objeto contiene la información que necesitan los observadores.

No expone el estado mutable interno del pedido.

---

## ObservadorPedido.java

```java
public interface ObservadorPedido {

    void actualizar(EventoPedido evento);
}
```

Este será el contrato común de todos los observadores.

---

## NotificadorEmail.java

```java
public class NotificadorEmail implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {

        System.out.println(
            "[EMAIL] Pedido "
            + evento.idPedido()
            + " actualizado a "
            + evento.estadoActual()
        );
    }
}
```

Este observador simula el envío de un email.

---

## RegistroAuditoria.java

```java
public class RegistroAuditoria implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {

        System.out.println(
            "[AUDITORÍA] "
            + evento.idPedido()
            + ": "
            + evento.estadoAnterior()
            + " -> "
            + evento.estadoActual()
        );
    }
}
```

Este observador simula un sistema de auditoría.

Ambos son independientes.

Podríamos añadir:

```text
NotificadorSMS

NotificadorPush

RegistroEstadisticas
```

sin modificar la clase `Pedido`.

---

# 🤝 State + Observer

Estos dos patrones pueden colaborar de manera natural.

```text
STATE
   ↓
Controla la transición
   ↓
Cambio de estado
   ↓
OBSERVER
   ↓
Comunica el cambio
```

Por ejemplo:

```text
CREADO
   ↓
PAGADO
   │
   ├── NotificadorEmail
   │
   └── RegistroAuditoria
```

State determina si la transición es válida.

Observer comunica a los interesados que la transición ha ocurrido.

Podemos resumirlo:

```text
STATE
   ↓
¿CÓMO DEBE COMPORTARSE EL OBJETO?
```

```text
OBSERVER
   ↓
¿QUIÉN DEBE ENTERARSE DEL CAMBIO?
```

---

# 📦 Contexto y Subject - Pedido.java

Ahora desarrollaremos la clase central de nuestro dominio.

Esta clase participa en varios patrones:

- Actúa como contexto de State.
- Utiliza Strategy para procesar pagos mediante sus estados.
- Actúa como sujeto de Observer.

```java
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido {

    private final String id;

    private final BigDecimal total;

    private EstadoPedido estado;

    private final List<ObservadorPedido> observadores = new ArrayList<>();


    public Pedido(String id, BigDecimal total) {

        this.id = Objects.requireNonNull(id);

        if (id.isBlank()) {

            throw new IllegalArgumentException("El identificador es obligatorio");
        }

        this.total = Objects.requireNonNull(total).setScale(2, RoundingMode.UNNECESSARY);

        if (this.total.signum() <= 0) {

            throw new IllegalArgumentException(
                "El importe debe ser positivo"
            );
        }

        this.estado = new EstadoCreado();
    }


    public String getId() {
        return id;
    }


    public BigDecimal getTotal() {
        return total;
    }


    public SituacionPedido getSituacion() {
        return estado.situacion();
    }


    public void agregarObservador(ObservadorPedido observador) {
        observadores.add(Objects.requireNonNull(observador));
    }


    public void eliminarObservador(ObservadorPedido observador) {
        observadores.remove(observador);
    }


    public boolean pagar(EstrategiaPago estrategia) {

        Objects.requireNonNull(estrategia);

        EstadoPedido nuevoEstado = estado.pagar(total, estrategia);

        cambiarEstado(nuevoEstado);

        return getSituacion() == SituacionPedido.PAGADO;
    }


    public void enviar() {

        cambiarEstado(estado.enviar());
    }


    public void entregar() {

        cambiarEstado(estado.entregar());
    }


    public void cancelar() {

        cambiarEstado(estado.cancelar());
    }


    private void cambiarEstado(EstadoPedido nuevoEstado) {

        SituacionPedido anterior = estado.situacion();

        SituacionPedido actual = nuevoEstado.situacion();

        if (anterior == actual) {
            return;
        }

        estado = nuevoEstado;

        EventoPedido evento = new EventoPedido(id, anterior, actual);

        notificarObservadores(evento);
    }


    private void notificarObservadores(EventoPedido evento) {

        for (ObservadorPedido observador : List.copyOf(observadores)) {

            try {

                observador.actualizar(evento);

            } catch (RuntimeException error) {

                System.err.println(
                    "Error notificando el pedido "
                    + id
                    + ": "
                    + error.getMessage()
                );
            }
        }
    }
}
```

Esta clase es especialmente interesante porque demuestra cómo pueden convivir varios patrones dentro de un mismo objeto.

---

# 🔎 Analizamos Pedido

## Participación en State

```java
private EstadoPedido estado;
```

`Pedido` mantiene una referencia al estado actual.

Cuando recibe una operación:

```java
pedido.enviar();
```

delega en:

```java
estado.enviar();
```

El estado determina si la operación está permitida.

---

## Participación en Strategy

```java
public boolean pagar(
        EstrategiaPago estrategia)
```

El método recibe una estrategia concreta.

El estado actual decide si puede utilizarla.

---

## Participación en Observer

```java
private final List<ObservadorPedido>
        observadores;
```

`Pedido` mantiene una colección de observadores interesados en sus cambios.

Cuando cambia su estado:

```java
notificarObservadores(evento);
```

comunica el evento.

---

## Protección de la transición

El método:

```java
private void cambiarEstado(
        EstadoPedido nuevoEstado)
```

es privado.

Esto evita que un cliente pueda asignar arbitrariamente cualquier estado al pedido.

No queremos permitir algo como:

```java
pedido.setEstado(
    new EstadoEntregado()
);
```

sin haber pagado y enviado previamente el pedido.

---

## Gestión de notificaciones

Primero actualizamos el estado:

```java
estado = nuevoEstado;
```

Después notificamos a los observadores.

De esta manera, el evento representa un cambio que ya se ha producido en el objeto.

Además, gestionamos los errores de cada observador de forma independiente para que un fallo en una notificación no impida intentar las siguientes.

En este ejemplo las notificaciones son síncronas y de mejor esfuerzo.

Si una notificación falla, no se reintenta automáticamente ni se revierte el estado del pedido.

Un sistema real podría necesitar mecanismos adicionales de persistencia, reintentos y entrega fiable.

---

# 5️⃣ Facade - Simplificación del proceso de compra

Hasta ahora tenemos diferentes componentes:

```text
Pedido

EstrategiaPago

PagoPayPal

PagoBancoAdapter

PasarelaBancaria

EstadoPedido

ObservadorPedido

NotificadorEmail

RegistroAuditoria
```

Todos tienen una responsabilidad concreta.

Sin embargo, no queremos obligar al cliente a configurar manualmente todo el proceso de compra.

Sin una fachada, el cliente podría necesitar:

```java
Pedido pedido =
        new Pedido(
            "PED-001",
            new BigDecimal("149.99")
        );

pedido.agregarObservador(
    new NotificadorEmail()
);

pedido.agregarObservador(
    new RegistroAuditoria()
);

EstrategiaPago estrategia =
        new PagoBancoAdapter(
            new PasarelaBancaria()
        );

pedido.pagar(estrategia);
```

Aunque el código no es excesivamente complejo, queremos proporcionar un punto de entrada más sencillo.

Aquí aparece el patrón estudiado en el **Capítulo 14 — Facade**.

---

## TiendaFacade.java

```java
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class TiendaFacade {

    private final List<ObservadorPedido> observadores;

    public TiendaFacade(List<ObservadorPedido> observadores) {

        this.observadores = List.copyOf(observadores);
    }


    public Pedido comprar(String idPedido, BigDecimal total, EstrategiaPago estrategia) {

        Objects.requireNonNull(estrategia);

        System.out.println("\n[TIENDA] Creando pedido " + idPedido);

        Pedido pedido = new Pedido(idPedido, total);

        for (ObservadorPedido observador : observadores) {

            pedido.agregarObservador(observador);
        }

        boolean pagado = pedido.pagar(estrategia);

        if (pagado) {

            System.out.println("[TIENDA] Compra aceptada");

        } else {

            System.out.println("[TIENDA] Pago rechazado");
        }

        return pedido;
    }
}
```

La fachada proporciona una única operación:

```java
comprar(...)
```

Internamente coordina:

```text
Crear pedido
      ↓
Registrar observadores
      ↓
Procesar pago
      ↓
Comunicar resultado
      ↓
Devolver pedido
```

Si el pago es rechazado, el pedido permanece en estado `CREADO`.

La fachada devuelve el pedido para que el cliente pueda consultar su situación o iniciar un nuevo intento de pago.

---

# 🤝 Facade + Strategy + State + Observer + Adapter

Ahora tenemos una colaboración completa.

```text
CLIENTE
   │
   ▼
TiendaFacade
   │
   ▼
Pedido
   │
   ├── State
   │      │
   │      └── Controla operaciones
   │
   ├── Strategy
   │      │
   │      └── Procesa pagos
   │             │
   │             └── Adapter
   │                    │
   │                    └── API bancaria
   │
   └── Observer
          │
          ├── Email
          └── Auditoría
```

La fachada no implementa los algoritmos de pago.

Tampoco decide qué transiciones están permitidas.

Tampoco contiene los detalles de la API bancaria.

Tampoco implementa el envío de emails.

Simplemente coordina las operaciones necesarias.

> **Facade simplifica el acceso al sistema sin absorber todas sus responsabilidades.**

---

# ▶️ Cliente - Main.java

Finalmente, vamos a utilizar nuestro sistema.

```java
import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Configuramos los observadores.

        ObservadorPedido email = new NotificadorEmail();

        ObservadorPedido auditoria = new RegistroAuditoria();


        // Creamos la fachada.

        TiendaFacade tienda = new TiendaFacade(List.of(email, auditoria));

        // Configuramos las estrategias.

        EstrategiaPago pagoPayPal = new PagoPayPal();

        EstrategiaPago pagoBanco = new PagoBancoAdapter(new PasarelaBancaria());


        // Primera compra: pago bancario.

        Pedido pedido1 = tienda.comprar("PED-001", new BigDecimal("149.99"), pagoBanco);

        pedido1.enviar();

        pedido1.entregar();

        System.out.println("Estado final: " + pedido1.getSituacion());


        // Segunda compra: pago rechazado.

        Pedido pedido2 =
                tienda.comprar(
                    "PED-002",
                    new BigDecimal("1500.00"),
                    pagoBanco
                );

        System.out.println("Estado tras el rechazo: " + pedido2.getSituacion());


        // Reintentamos utilizando PayPal.

        pedido2.pagar(pagoPayPal);

        System.out.println("Estado tras el reintento: " + pedido2.getSituacion());


        // Comprobamos una operación inválida.

        try {

            pedido2.entregar();

        } catch (IllegalStateException error) {

            System.out.println("Operación rechazada: " + error.getMessage());
        }
    }
}
```

---

# 📤 Salida esperada

```text
[TIENDA] Creando pedido PED-001
[Banco] Procesando 14999 céntimos
[EMAIL] Pedido PED-001 actualizado a PAGADO
[AUDITORÍA] PED-001: CREADO -> PAGADO
[TIENDA] Compra aceptada

[EMAIL] Pedido PED-001 actualizado a ENVIADO
[AUDITORÍA] PED-001: PAGADO -> ENVIADO

[EMAIL] Pedido PED-001 actualizado a ENTREGADO
[AUDITORÍA] PED-001: ENVIADO -> ENTREGADO

Estado final: ENTREGADO


[TIENDA] Creando pedido PED-002
[Banco] Procesando 150000 céntimos
[TIENDA] Pago rechazado

Estado tras el rechazo: CREADO

[PayPal] Procesando pago de 1500.00 EUR
[EMAIL] Pedido PED-002 actualizado a PAGADO
[AUDITORÍA] PED-002: CREADO -> PAGADO

Estado tras el reintento: PAGADO

Operación rechazada: No se puede entregar desde PAGADO
```

Hemos conseguido que cinco patrones diferentes colaboren dentro de una misma aplicación.

Cada uno resuelve un problema específico.

---

# 🔎 Explicación paso a paso

## 1️⃣ El cliente selecciona una estrategia

```java
EstrategiaPago pagoBanco =
        new PagoBancoAdapter(
            new PasarelaBancaria()
        );
```

Aquí colaboran Strategy y Adapter.

---

## 2️⃣ El cliente solicita una compra

```java
tienda.comprar(
    "PED-001",
    new BigDecimal("149.99"),
    pagoBanco
);
```

Aquí utiliza Facade.

---

## 3️⃣ La fachada crea el pedido

```java
Pedido pedido = new Pedido(idPedido, total);
```

El pedido comienza en:

```text
CREADO
```

Aquí empieza a intervenir State.

---

## 4️⃣ La fachada registra los observadores

```java
pedido.agregarObservador(observador);
```

Aquí interviene Observer.

---

## 5️⃣ El pedido solicita el pago

```java
pedido.pagar(estrategia);
```

State comprueba si la operación es válida.

---

## 6️⃣ State utiliza Strategy

```java
estrategia.pagar(cantidad);
```

La estrategia determina cómo se realiza el pago.

---

## 7️⃣ Adapter adapta la operación

```java
banco.ejecutarTransaccion(centimos);
```

La API externa recibe la información en el formato que necesita.

---

## 8️⃣ State devuelve el nuevo estado

Si el pago se acepta:

```java
return new EstadoPagado();
```

En caso contrario:

```java
return this;
```

---

## 9️⃣ Pedido actualiza su estado

```text
CREADO
   ↓
PAGADO
```

---

## 🔟 Observer comunica el cambio

Los observadores reciben:

```java
EventoPedido
```

Y reaccionan de forma independiente.

---

# 📊 UML - Diagrama de clases completo

Representaremos la colaboración entre los cinco patrones mediante PlantUML.

![Diagrama UML](./imagenes/UML3.png)

Los paquetes de colores representan agrupaciones conceptuales de responsabilidades y patrones.

No corresponden a declaraciones `package` de Java en esta implementación didáctica.

En un proyecto real podríamos organizar el código en paquetes equivalentes.

---

# 📊 UML - Diagrama de secuencia

Un diagrama de clases permite comprender la estructura estática.

Pero también necesitamos entender cómo colaboran los objetos durante la ejecución.

Vamos a representar una compra mediante el proveedor bancario.

![Diagrama UML](./imagenes/UML4.png)

Este diagrama representa cómo una única operación desencadena la colaboración entre los cinco patrones.

---

# 🔑 La idea clave

Cada patrón responde a una pregunta diferente.

| Patrón | Pregunta |
|---|---|
| Strategy | ¿Cómo realizamos el pago? |
| Adapter | ¿Cómo integramos el proveedor externo? |
| State | ¿Está permitida esta operación? |
| Observer | ¿Quién debe enterarse del cambio? |
| Facade | ¿Cómo simplificamos el acceso al sistema? |

Todos forman parte de la misma solución.

Pero ninguno necesita asumir las responsabilidades de los demás.

---

# 🔄 Antes y después

## ❌ Antes - Una única clase

```text
TiendaOnline
    │
    ├── Creación de pedidos
    ├── Métodos de pago
    ├── Integraciones bancarias
    ├── Estados
    ├── Emails
    ├── Auditoría
    └── Coordinación
```

Problemas potenciales:

- Responsabilidades mezcladas.
- Acoplamiento elevado.
- Cambios difíciles.
- Pruebas complejas.
- Condicionales crecientes.

---

## ✅ Después - Patrones complementarios

```text
TiendaFacade
    │
    ▼
Pedido
    │
    ├── State
    │
    ├── Strategy
    │      │
    │      └── Adapter
    │
    └── Observer
```

Características:

- Responsabilidades diferenciadas.
- Algoritmos intercambiables.
- Integraciones externas aisladas.
- Transiciones controladas.
- Observadores independientes.
- Punto de entrada simplificado.

Sin embargo, también tenemos más clases y niveles de indirección.

La mejora dependerá de que los requisitos justifiquen esta separación.

---

# ➕ Añadir un nuevo método de pago

Una forma de evaluar nuestro diseño consiste en comprobar cómo responde ante nuevos requisitos.

Imaginemos que queremos añadir:

```text
Bizum
```

Podemos crear una nueva estrategia.

## PagoBizum.java

```java
import java.math.BigDecimal;

public class PagoBizum implements EstrategiaPago {

    @Override
    public boolean pagar(BigDecimal cantidad) {

        System.out.println(
            "[Bizum] Procesando "
            + cantidad
            + " EUR"
        );

        return true;
    }
}
```

Ahora podemos utilizarla:

```java
Pedido pedido =
        tienda.comprar(
            "PED-003",
            new BigDecimal("75.00"),
            new PagoBizum()
        );
```

No necesitamos modificar:

```text
Pedido

EstadoPedido

TiendaFacade

PagoBancoAdapter

PagoPayPal

ObservadorPedido
```

Únicamente añadimos una implementación y configuramos su utilización.

Strategy está aportando la extensibilidad que buscábamos.

Si necesitáramos integrar una API real de Bizum incompatible con nuestro contrato, podríamos considerar otro Adapter.

---

# ➕ Añadir una nueva notificación

Supongamos que queremos enviar notificaciones SMS.

## NotificadorSMS.java

```java
public class NotificadorSMS implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {

        System.out.println(
            "[SMS] Pedido "
            + evento.idPedido()
            + ": "
            + evento.estadoActual()
        );
    }
}
```

Podemos configurarlo:

```java
TiendaFacade tienda =
        new TiendaFacade(
            List.of(
                new NotificadorEmail(),
                new RegistroAuditoria(),
                new NotificadorSMS()
            )
        );
```

No necesitamos modificar:

```text
Pedido

EstadoPedido

EstrategiaPago

PagoBancoAdapter
```

Observer permite incorporar nuevos interesados sin modificar el sujeto para cada nuevo tipo de notificación.

---

# ➕ Añadir otro proveedor bancario

Imaginemos que aparece un nuevo proveedor externo.

Su interfaz podría ser:

```java
boolean cobrar(
    String moneda,
    long importe
);
```

Podríamos crear:

```text
NuevoBancoAdapter
```

que implementase:

```java
EstrategiaPago
```

y adaptase las llamadas al nuevo proveedor.

El resto del sistema seguiría utilizando el mismo contrato.

```text
EstrategiaPago
    ▲
    │
    ├── PagoPayPal
    ├── PagoBancoAdapter
    ├── NuevoBancoAdapter
    └── PagoBizum
```

Una integración externa no tiene por qué modificar todas las capas de nuestro sistema.

---

# ⚠️ Añadir nuevos estados

Ahora imaginemos que necesitamos introducir:

```text
DEVUELTO
```

Este cambio no es tan sencillo como añadir un observador.

Debemos analizar:

```text
¿Desde qué estados se puede devolver?

¿Es necesario realizar un reembolso?

¿Qué sucede con el inventario?

¿Qué notificaciones deben enviarse?

¿Qué operaciones permite el nuevo estado?
```

Podríamos necesitar:

- Una nueva implementación de `EstadoPedido`.
- Ampliar `SituacionPedido`.
- Incorporar nuevas operaciones al contrato.
- Modificar determinadas reglas de transición.
- Actualizar las pruebas existentes.

Esto demuestra que un patrón no elimina necesariamente todas las modificaciones.

State facilita distribuir el comportamiento asociado a los estados, pero los cambios en el ciclo de vida pueden afectar legítimamente a otros componentes.

---

# 🧪 Pruebas de la solución

Una de las ventajas de distribuir responsabilidades consiste en poder comprobar diferentes partes del sistema independientemente.

Por ejemplo, podemos probar:

```text
Strategy
    └── Resultado del algoritmo

Adapter
    └── Conversión del importe

State
    └── Transiciones permitidas

Observer
    └── Notificaciones recibidas

Facade
    └── Coordinación completa
```

Vamos a crear una clase de comprobaciones automatizadas sin dependencias externas.

---

## PruebasTienda.java

```java
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PruebasTienda {

    public static void main(String[] args) {

        comprobarPagoCorrecto();

        comprobarPagoRechazado();

        comprobarPagoDuplicado();

        comprobarTransicionInvalida();

        comprobarNotificaciones();

        comprobarAdaptacionMonetaria();

        comprobarCompraConFacade();

        System.out.println(
            "\nTodas las pruebas superadas"
        );
    }


    private static void comprobarPagoCorrecto() {

        Pedido pedido = nuevoPedido();

        EstrategiaPago estrategia = cantidad -> true;

        verificar(
            pedido.pagar(estrategia),
            "El pago debería aceptarse"
        );

        verificar(
            pedido.getSituacion()
                == SituacionPedido.PAGADO,
            "El pedido debería estar PAGADO"
        );
    }


    private static void comprobarPagoRechazado() {

        Pedido pedido = nuevoPedido();

        EstrategiaPago estrategia =
                cantidad -> false;

        verificar(
            !pedido.pagar(estrategia),
            "El pago debería rechazarse"
        );

        verificar(
            pedido.getSituacion()
                == SituacionPedido.CREADO,
            "El pedido debería seguir CREADO"
        );
    }


    private static void comprobarPagoDuplicado() {

        Pedido pedido = nuevoPedido();

        pedido.pagar(cantidad -> true);

        esperarEstadoInvalido(
            () -> pedido.pagar(cantidad -> {

                throw new AssertionError(
                    "No debería ejecutarse otro pago"
                );
            })
        );
    }


    private static void comprobarTransicionInvalida() {

        Pedido pedido = nuevoPedido();

        esperarEstadoInvalido(pedido::enviar);

        verificar(
            pedido.getSituacion()
                == SituacionPedido.CREADO,
            "El estado no debería cambiar"
        );
    }


    private static void comprobarNotificaciones() {

        Pedido pedido = nuevoPedido();

        List<EventoPedido> eventos = new ArrayList<>();

        pedido.agregarObservador(eventos::add);

        pedido.pagar(cantidad -> false);

        verificar(
            eventos.isEmpty(),
            "No debe notificarse una transición inexistente"
        );

        pedido.pagar(cantidad -> true);

        pedido.enviar();

        pedido.entregar();

        verificar(
            eventos.size() == 3,
            "Deberían recibirse tres eventos"
        );

        verificar(
            eventos.get(0).estadoAnterior()
                == SituacionPedido.CREADO,
            "El primer estado anterior debe ser CREADO"
        );

        verificar(
            eventos.get(0).estadoActual()
                == SituacionPedido.PAGADO,
            "El primer evento debe indicar PAGADO"
        );

        verificar(
            eventos.get(2).estadoActual()
                == SituacionPedido.ENTREGADO,
            "El último evento debe indicar ENTREGADO"
        );
    }


    private static void comprobarAdaptacionMonetaria() {

        class BancoPrueba extends PasarelaBancaria {

            long importeRecibido;

            @Override
            public boolean ejecutarTransaccion(long centimos) {

                importeRecibido = centimos;
                return true;
            }
        }

        BancoPrueba banco = new BancoPrueba();

        EstrategiaPago adapter = new PagoBancoAdapter(banco);

        adapter.pagar(new BigDecimal("149.99"));

        verificar(
            banco.importeRecibido == 14999,
            "La conversión a céntimos es incorrecta"
        );
    }


    private static void comprobarCompraConFacade() {

        List<EventoPedido> eventos = new ArrayList<>();

        TiendaFacade tienda =
                new TiendaFacade(
                    List.of(eventos::add)
                );

        Pedido pedido =
                tienda.comprar(
                    "PED-TEST",
                    new BigDecimal("100.00"),
                    cantidad -> true
                );

        verificar(
            pedido.getSituacion()
                == SituacionPedido.PAGADO,
            "La compra debería finalizar en PAGADO"
        );

        verificar(
            eventos.size() == 1,
            "La fachada debería configurar el observador"
        );
    }


    private static Pedido nuevoPedido() {

        return new Pedido(
            "TEST-001",
            new BigDecimal("100.00")
        );
    }


    private static void esperarEstadoInvalido(Runnable operacion) {

        try {
            operacion.run();

        } catch (IllegalStateException esperada) {
            return;
        }

        throw new AssertionError(
            "Se esperaba IllegalStateException"
        );
    }


    private static void verificar(
            boolean condicion,
            String mensaje) {

        if (!condicion) {

            throw new AssertionError(
                mensaje
            );
        }
    }
}
```

La salida final esperada es:

```text
Todas las pruebas superadas
```

Además, aparecerán los mensajes de consola generados durante la prueba de la fachada.

En un proyecto profesional podríamos trasladar estas comprobaciones a JUnit y ampliar los escenarios de integración.

---

# 🧠 Utilizar lambdas para simplificar Strategy y Observer

Observa que durante las pruebas hemos utilizado:

```java
EstrategiaPago estrategia =
        cantidad -> true;
```

Esto es posible porque `EstrategiaPago` tiene un único método abstracto.

Por tanto, podemos utilizar una expresión lambda.

También hemos utilizado:

```java
pedido.agregarObservador(
    eventos::add
);
```

El observador queda representado mediante una referencia a método.

Esto demuestra una idea importante:

> **Aplicar un patrón de diseño no implica necesariamente crear numerosas clases.**

Java proporciona características que permiten simplificar determinadas implementaciones de patrones.

Podríamos indicar explícitamente que ambas interfaces son funcionales mediante:

```java
@FunctionalInterface
```

Por ejemplo:

```java
@FunctionalInterface
public interface EstrategiaPago {

    boolean pagar(
        BigDecimal cantidad
    );
}
```

La anotación no es necesaria para utilizar lambdas, pero ayuda a documentar y comprobar el contrato funcional.

---

# 🧩 Combinaciones habituales de patrones

Nuestra aplicación utiliza cinco patrones.

Sin embargo, existen muchas otras combinaciones posibles.

Vamos a analizar algunas de las más interesantes.

---

# 🤝 Strategy + Factory Method

Recordemos:

```text
Strategy
    ↓
Intercambia algoritmos
```

```text
Factory Method
    ↓
Delega la creación de objetos
```

Imaginemos que tenemos diferentes estrategias de pago.

Una jerarquía de creadores podría decidir qué estrategia concreta instanciar.

```text
CreadorPago
    │
    ├── CreadorPayPal
    ├── CreadorBizum
    └── CreadorTarjeta
             │
             ▼
       EstrategiaPago
```

Factory Method resuelve el problema de creación.

Strategy resuelve el problema de ejecución.

```text
FACTORY METHOD → ¿QUÉ OBJETO CREO?

STRATEGY       → ¿CÓMO LO UTILIZO?
```

Si únicamente necesitamos seleccionar una implementación mediante una condición, un mapa de estrategias o inyección de dependencias podrían resultar suficientes.

No necesitamos introducir Factory Method automáticamente.

---

# 🤝 Factory Method + Template Method

Esta es una combinación clásica.

Imaginemos un proceso de generación de documentos.

```java
public abstract class ProcesadorDocumento {

    public final void procesar() {

        Documento documento = crearDocumento();

        documento.generar();
    }

    protected abstract Documento crearDocumento();
}
```

Tenemos dos mecanismos.

```text
procesar()
    ↓
Template Method
```

```text
crearDocumento()
    ↓
Factory Method
```

Template Method define la estructura general del algoritmo.

Factory Method permite que las subclases decidan qué producto concreto crear durante el proceso.

---

# 🤝 Abstract Factory + Singleton

Abstract Factory permite crear familias de productos relacionados.

En determinadas aplicaciones podría ser conveniente mantener una única instancia de una fábrica que no tenga estado mutable.

```text
Singleton
    ↓
AbstractFactory
    │
    ├── Producto A
    └── Producto B
```

Pero debemos analizar si la unicidad es realmente un requisito.

En muchos sistemas resulta preferible gestionar el ciclo de vida de las fábricas mediante un contenedor de inyección de dependencias.

No todas las fábricas necesitan ser Singleton.

---

# 🤝 Builder + Composite

Composite permite construir estructuras jerárquicas.

Builder puede facilitar la creación de esas estructuras.

Por ejemplo:

```text
Documento
    │
    ├── Seccion
    │      ├── Parrafo
    │      └── Imagen
    │
    └── Seccion
           └── Tabla
```

Builder puede ayudarnos a construir el documento mediante una API fluida.

```text
BUILDER
    ↓
Construye la estructura
```

```text
COMPOSITE
    ↓
Representa la estructura
```

---

# 🤝 Composite + Iterator

Composite permite organizar elementos en forma de árbol.

Iterator permite recorrerlos.

Por ejemplo:

```text
Directorio
    │
    ├── Archivo A
    │
    └── Directorio
           ├── Archivo B
           └── Archivo C
```

Podríamos ofrecer diferentes recorridos:

```text
Profundidad primero

Anchura primero
```

El cliente no necesita conocer los detalles internos de la estructura.

```text
COMPOSITE → ¿CÓMO ORGANIZAMOS?

ITERATOR  → ¿CÓMO RECORREMOS?
```

---

# 🤝 Composite + Visitor

Imaginemos una estructura jerárquica de componentes gráficos.

```text
Escena
    │
    ├── Circulo
    ├── Rectangulo
    │
    └── Grupo
           ├── Circulo
           └── Triangulo
```

Composite permite tratar grupos y elementos de forma uniforme.

Visitor permite añadir operaciones sobre los distintos tipos.

Por ejemplo:

```text
Calcular superficie

Exportar SVG

Generar estadísticas
```

```text
COMPOSITE → ESTRUCTURA

VISITOR   → OPERACIONES
```

---

# 🤝 Composite + Iterator + Visitor

Podemos combinar los tres patrones.

```text
Composite
    ↓
Organiza los objetos
    ↓
Iterator
    ↓
Recorre los objetos
    ↓
Visitor
    ↓
Realiza operaciones
```

Cada patrón resuelve una necesidad diferente.

Esta combinación puede aparecer en:

```text
Editores gráficos

Sistemas de archivos

Árboles sintácticos

Generadores de documentos
```

Por ejemplo, un Iterator puede recorrer un árbol Composite y aplicar un Visitor a cada uno de sus elementos.

---

# 🤝 Command + Memento

Esta es una combinación especialmente útil para implementar:

```text
Undo

Redo
```

Imaginemos un editor de texto.

Command representa la operación:

```text
Eliminar texto

Insertar texto

Cambiar formato
```

Memento representa el estado anterior del editor.

```text
Command
    │
    ├── Guardar Memento
    │
    └── Ejecutar operación
```

Cuando queremos deshacer:

```text
Command.undo()
    │
    └── Restaurar Memento
```

Podemos resumirlo:

```text
COMMAND → ¿QUÉ HICE?

MEMENTO → ¿CÓMO ESTABA ANTES?
```

No todas las operaciones requieren almacenar una instantánea completa.

En determinados casos, Command puede implementar una operación inversa de forma más eficiente.

---

# 🤝 Command + Composite

Imaginemos que necesitamos ejecutar varias acciones como una única operación.

Por ejemplo:

```text
Crear pedido

Reservar inventario

Generar documento
```

Podríamos definir un comando compuesto:

```text
MacroCommand
    │
    ├── Command A
    ├── Command B
    └── Command C
```

Composite permite tratar el grupo como un comando individual.

Command encapsula cada operación.

Si queremos implementar Undo, tendremos que decidir cómo revertir las operaciones y gestionar posibles fallos parciales.

---

# 🤝 Observer + Mediator

Imaginemos una interfaz gráfica con:

```text
Botón

Campo de texto

Checkbox

Lista
```

Observer permite detectar cambios.

Mediator permite coordinar cómo deben reaccionar los componentes.

```text
Componente
    │
    ▼
Evento
    │
    ▼
Mediator
    │
    ├── Actualizar lista
    ├── Activar botón
    └── Desactivar campo
```

Observer comunica que algo ha sucedido.

Mediator decide cómo coordinar la reacción.

---

# 🤝 Decorator + Strategy

Imaginemos diferentes estrategias de cálculo.

Queremos añadir:

```text
Logging

Métricas

Validación
```

sin modificar las estrategias originales.

Podemos envolverlas mediante Decorator.

```text
EstrategiaPago
      ▲
      │
LoggingPagoDecorator
      │
      ▼
PagoPayPal
```

Strategy representa el algoritmo principal.

Decorator añade responsabilidades alrededor del algoritmo.

---

# 🤝 Proxy + Adapter

Imaginemos que necesitamos integrar un servicio remoto incompatible con nuestra aplicación.

Adapter transforma la interfaz.

Proxy puede controlar su acceso.

```text
Cliente
    │
    ▼
Proxy
    │
    ▼
Adapter
    │
    ▼
Servicio externo
```

El Proxy podría encargarse de determinados controles de acceso o de la inicialización diferida.

El Adapter se ocuparía de traducir las operaciones.

---

# 🤝 Chain of Responsibility + Command

Imaginemos una petición que debe superar diferentes validaciones antes de ejecutar una acción.

```text
Petición
    │
    ▼
Autenticación
    │
    ▼
Autorización
    │
    ▼
Validación
    │
    ▼
Command
    │
    ▼
Ejecutar operación
```

Chain of Responsibility distribuye el procesamiento previo.

Command encapsula la operación que debe ejecutarse.

No debemos permitir que el comando protegido pueda ejecutarse por caminos que eviten las comprobaciones necesarias.

---

# 🤝 Interpreter + Composite + Visitor

Recordemos el ejemplo del Capítulo 27.

```text
ACTIVO AND (PREMIUM OR ADMIN)
```

Podemos representarlo mediante:

```text
           AND
          /   \
      ACTIVO   OR
              /  \
         PREMIUM ADMIN
```

Composite proporciona una estructura jerárquica.

Interpreter representa las reglas y permite evaluar su significado.

Visitor puede añadir operaciones adicionales:

```text
Mostrar expresión

Validar estructura

Contar nodos

Optimizar expresión
```

Si trasladamos la evaluación al visitante, tendremos que decidir si sigue siendo necesario implementar la interpretación directamente en cada nodo.

No debemos duplicar la misma responsabilidad en ambos mecanismos.

---

# 📚 Resumen de combinaciones habituales

| Combinación | Finalidad |
|---|---|
| Strategy + Adapter | Intercambiar algoritmos que utilizan APIs externas incompatibles |
| Strategy + Factory Method | Delegar la creación de estrategias |
| Strategy + Decorator | Añadir responsabilidades a algoritmos intercambiables |
| State + Strategy | Controlar operaciones y variar su implementación |
| State + Observer | Notificar transiciones de estado |
| Factory Method + Template Method | Personalizar la creación dentro de un algoritmo común |
| Abstract Factory + Singleton | Gestionar una fábrica única cuando la unicidad está justificada |
| Builder + Composite | Construir estructuras jerárquicas complejas |
| Composite + Iterator | Recorrer estructuras jerárquicas |
| Composite + Visitor | Añadir operaciones sobre estructuras de objetos |
| Composite + Iterator + Visitor | Organizar, recorrer y operar sobre elementos |
| Command + Memento | Implementar recuperación de estados y Undo |
| Command + Composite | Agrupar operaciones ejecutables |
| Observer + Mediator | Detectar cambios y coordinar reacciones |
| Proxy + Adapter | Controlar el acceso e integrar interfaces externas |
| Chain of Responsibility + Command | Validar peticiones antes de ejecutar acciones |
| Interpreter + Composite + Visitor | Representar, interpretar y analizar expresiones |

Estas combinaciones son posibilidades de diseño.

No constituyen recetas que debamos aplicar automáticamente.

---

# 🧠 ¿Cómo saber si dos patrones son complementarios?

Podemos utilizar cuatro preguntas.

## 1️⃣ ¿Resuelven problemas diferentes?

Por ejemplo:

```text
Strategy → Algoritmos

Adapter → Compatibilidad
```

Si cada patrón resuelve una necesidad distinta, pueden complementarse.

---

## 2️⃣ ¿Sus responsabilidades están claramente separadas?

Cada componente debería tener una intención identificable.

Por ejemplo:

```text
State no debe implementar todos los pagos.

Strategy no debe controlar el ciclo de vida.

Observer no debe decidir las transiciones.

Adapter no debe coordinar toda la aplicación.
```

---

## 3️⃣ ¿La colaboración introduce dependencias innecesarias?

Queremos evitar:

```text
Patrón A depende de B.

Patrón B depende de C.

Patrón C depende de A.
```

La colaboración no debería convertirse en una red de dependencias difícil de comprender.

---

## 4️⃣ ¿La combinación aporta más valor que complejidad?

Debemos considerar:

```text
Beneficio
    frente a
Coste de diseño
```

Si una solución más sencilla satisface los mismos requisitos, deberíamos valorarla.

---

# 📊 Diagrama de decisión - Combinar patrones

![Diagrama UML](./imagenes/UML5.png)

La decisión debe comenzar siempre por los problemas.

Nunca por el número de patrones que queremos utilizar.

---

# 🎯 ¿Cuándo combinar patrones?

Puede resultar adecuado cuando:

- Tenemos varios problemas de diseño claramente diferenciados.
- Cada patrón aporta una responsabilidad específica.
- Necesitamos integrar componentes con diferentes comportamientos.
- Queremos aislar servicios externos.
- Existen diferentes dimensiones de cambio.
- La aplicación necesita evolucionar de forma independiente en varias áreas.
- Los patrones facilitan la realización de pruebas.
- Las dependencias entre componentes permanecen controladas.
- La combinación mejora la comprensión del diseño.
- Los beneficios justifican la complejidad introducida.

---

# 🚫 ¿Cuándo evitar combinar patrones?

Probablemente no necesitamos introducir varios patrones cuando:

- El problema es sencillo.
- Los requisitos son muy estables.
- Una única clase cohesionada es suficiente.
- Los patrones resuelven esencialmente el mismo problema.
- La combinación introduce demasiados niveles de indirección.
- Existen abstracciones que todavía no necesitamos.
- El equipo tiene dificultades para comprender el flujo.
- La solución añade más mantenimiento del que evita.
- Un framework o biblioteca ya proporciona una solución adecuada.
- Estamos introduciendo patrones únicamente para demostrar conocimientos.

---

# ✅ Ventajas

## 🔹 Separación de responsabilidades

Cada patrón puede resolver una necesidad concreta.

```text
Pagos → Strategy

Integración → Adapter

Estados → State

Notificaciones → Observer
```

---

## 🔹 Mayor extensibilidad

Podemos incorporar nuevos comportamientos sin modificar necesariamente todos los componentes.

---

## 🔹 Bajo acoplamiento

Los componentes pueden colaborar mediante contratos comunes.

---

## 🔹 Reutilización

Determinados componentes pueden reutilizarse en otros contextos.

Por ejemplo, un Adapter bancario podría utilizarse desde diferentes procesos de pago.

---

## 🔹 Facilidad de pruebas

Podemos sustituir componentes concretos por implementaciones de prueba.

---

## 🔹 Mayor capacidad de evolución

Diferentes partes del sistema pueden cambiar independientemente.

---

## 🔹 Comunicación técnica

Los patrones proporcionan un vocabulario compartido.

Por ejemplo:

```text
El pago utiliza Strategy.

La integración bancaria utiliza Adapter.

Las transiciones utilizan State.
```

Esto ayuda a explicar la intención del diseño al resto del equipo.

---

# ❌ Desventajas

## 🔸 Aumenta el número de componentes

Una aplicación con varios patrones puede necesitar más clases e interfaces.

---

## 🔸 Mayor indirección

Una operación sencilla puede atravesar diferentes objetos.

```text
Facade
    ↓
Pedido
    ↓
State
    ↓
Strategy
    ↓
Adapter
```

---

## 🔸 Puede dificultar la depuración

Necesitamos conocer el recorrido completo de una operación.

---

## 🔸 Mayor curva de aprendizaje

Los desarrolladores deben comprender no solo los patrones individuales, sino también su colaboración.

---

## 🔸 Riesgo de sobrediseño

Podemos introducir demasiadas abstracciones sin necesidad.

---

## 🔸 Mayor esfuerzo de integración

Aunque cada componente funcione correctamente de forma independiente, debemos comprobar que todos colaboran adecuadamente.

---

## 🔸 Posible impacto en rendimiento

Algunos diseños introducen más objetos, llamadas, eventos o procesamiento.

Debemos medir estos costes cuando sean relevantes para el sistema.

---

# ⚠️ Pattern Overload - Sobrecarga de patrones

Imaginemos que tenemos una aplicación con una única operación sencilla.

```java
public void enviarMensaje(String mensaje) {

    System.out.println(mensaje);
}
```

Un desarrollador propone:

```text
MessageFactory
    ↓
MessageBuilder
    ↓
MessageStrategy
    ↓
MessageDecorator
    ↓
MessageProxy
    ↓
MessageMediator
    ↓
MessageFacade
```

¿Estamos solucionando problemas reales?

¿O estamos introduciendo patrones porque podemos hacerlo?

Este uso excesivo e injustificado de patrones puede provocar:

```text
Más código

Más clases

Más dependencias

Más esfuerzo de comprensión

Más mantenimiento
```

No existe un número máximo de patrones permitido dentro de una aplicación.

El problema no es utilizar muchos patrones.

El problema es que los patrones introducidos no aporten un beneficio suficiente.

---

# ⚠️ No todos los componentes necesitan un patrón

Imaginemos que necesitamos calcular el precio total de un producto.

```java
public BigDecimal calcularTotal(
        BigDecimal precio,
        int cantidad) {

    return precio.multiply(
        BigDecimal.valueOf(cantidad)
    );
}
```

No necesitamos automáticamente:

```text
CalculadoraStrategy

CalculadoraFactory

CalculadoraBuilder

CalculadoraFacade
```

Si solo existe una operación estable, una solución directa puede ser la más adecuada.

El objetivo es combinar patrones cuando existen problemas complementarios.

No convertir cada método de nuestra aplicación en un patrón.

---

# ⚠️ No conviertas Facade en un God Object

Este es uno de los riesgos de nuestra propia solución.

Nuestra fachada debería coordinar determinadas operaciones.

Pero podríamos comenzar a añadir:

```text
TiendaFacade
    │
    ├── Gestionar usuarios
    ├── Procesar pagos
    ├── Gestionar inventario
    ├── Calcular impuestos
    ├── Generar facturas
    ├── Enviar emails
    ├── Gestionar seguridad
    ├── Crear informes
    └── ...
```

Si la fachada empieza a implementar toda esta lógica, habremos trasladado el problema inicial a otra clase.

Debemos recordar:

> **Una fachada debe simplificar el acceso al sistema, no convertirse en el sistema completo.**

---

# ⚠️ No utilices Observer como sustituto de toda la comunicación

Observer es útil para comunicar determinados cambios.

Sin embargo, no todas las operaciones necesitan convertirse en eventos.

Por ejemplo:

```text
Solicitar un pago
```

puede requerir una respuesta directa.

No debemos convertir todas las llamadas en notificaciones indirectas si el proceso necesita conocer inmediatamente su resultado.

En nuestro ejemplo:

```text
Pagar
    ↓
Llamada directa a Strategy
```

Mientras que:

```text
Cambio de estado
    ↓
Notificación a Observer
```

Cada mecanismo cumple una función distinta.

---

# ⚠️ Cuidado con las responsabilidades compartidas

Imaginemos que diferentes componentes comienzan a decidir si un pedido puede pagarse.

```text
Facade comprueba el estado.

Strategy comprueba el estado.

Adapter comprueba el estado.

State comprueba el estado.
```

Estamos duplicando una regla.

En nuestro diseño, State determina las operaciones permitidas según el estado.

Las estrategias pueden validar sus propios requisitos de pago.

El Adapter puede validar las restricciones de la integración externa.

Pero la regla del ciclo de vida del pedido debe permanecer en el componente responsable de gestionarla.

---

# 🏗️ Del ejemplo didáctico a una aplicación real

Nuestro sistema permite comprender la colaboración entre patrones.

Pero todavía no representa una aplicación de comercio electrónico preparada para producción.

Un sistema real necesitaría considerar otros aspectos.

| Necesidad | Consideraciones |
|---|---|
| Persistencia | Guardar pedidos y estados en una base de datos |
| Seguridad | Autenticación, autorización y protección de credenciales |
| Pagos | Confirmaciones, errores, idempotencia y reembolsos |
| Concurrencia | Evitar operaciones incompatibles simultáneas |
| Inventario | Reservas, disponibilidad y compensaciones |
| Notificaciones | Reintentos y entrega fiable |
| Auditoría | Almacenamiento duradero de eventos |
| Observabilidad | Logging, métricas y trazabilidad |
| Transacciones | Consistencia entre operaciones locales y externas |

Por ejemplo, en nuestra implementación un observador recibe un evento inmediatamente después de modificar el estado en memoria.

En una aplicación con base de datos debemos considerar si el estado se ha confirmado realmente antes de publicar la notificación.

También podría ser necesario utilizar:

```text
Transacciones de base de datos

Colas de mensajes

Transactional Outbox

Servicios de aplicación

Repositorios

Inyección de dependencias
```

Estas soluciones no pertenecen todas al catálogo GoF.

Los patrones de diseño orientado a objetos no sustituyen a los patrones arquitectónicos ni resuelven por sí solos todos los problemas de un sistema distribuido.

---

# 🧠 Principios SOLID y combinación de patrones

La combinación de patrones debe ayudarnos a conseguir un diseño razonable.

Analicemos cómo se relaciona nuestro ejemplo con SOLID.

---

## S - Single Responsibility Principle

Hemos separado distintas responsabilidades.

```text
PagoBancoAdapter
    └── Integración bancaria

EstadoPedido
    └── Comportamiento por estado

NotificadorEmail
    └── Notificaciones

TiendaFacade
    └── Coordinación de compra
```

Cada componente tiene un motivo principal de cambio.

Sin embargo, la clase `Pedido` sigue teniendo varias funciones relacionadas con su ciclo de vida.

En un sistema más complejo podría resultar conveniente separar parte de la gestión de eventos.

---

## O - Open/Closed Principle

Podemos añadir:

```text
PagoBizum
```

o:

```text
NotificadorSMS
```

sin modificar las implementaciones existentes de `Pedido`.

Pero no podemos afirmar que nuestro diseño esté cerrado a cualquier modificación.

Por ejemplo, introducir nuevas reglas de transición puede requerir adaptar los estados.

---

## L - Liskov Substitution Principle

Las implementaciones de:

```java
EstrategiaPago
```

deben respetar el contrato esperado.

El cliente debe poder utilizar:

```java
new PagoPayPal()
```

o:

```java
new PagoBancoAdapter(banco)
```

comprendiendo las garantías, restricciones y resultados del contrato común.

Implementar la misma interfaz no garantiza automáticamente el cumplimiento de Liskov.

---

## I - Interface Segregation Principle

Utilizamos interfaces específicas.

```java
public interface EstrategiaPago {

    boolean pagar(BigDecimal cantidad);
}
```

```java
public interface ObservadorPedido {

    void actualizar(EventoPedido evento);
}
```

No obligamos a las estrategias de pago a implementar métodos de notificación ni a los observadores a procesar pagos.

---

## D - Dependency Inversion Principle

El dominio trabaja mediante:

```java
EstrategiaPago
```

en lugar de depender directamente de:

```java
PasarelaBancaria
```

Los detalles de integración quedan aislados mediante Adapter.

Esto permite que el comportamiento de alto nivel dependa de contratos definidos para sus necesidades.

---

# 🎯 KISS y YAGNI al combinar patrones

Debemos recordar dos principios fundamentales.

## KISS

Mantener el diseño tan sencillo como sea razonable.

```text
Varios patrones
        ≠
Mejor diseño
```

## YAGNI

No introducir mecanismos de extensión que no necesitamos ni tenemos motivos suficientes para anticipar.

Por ejemplo, no necesitamos incorporar:

```text
Singleton
Abstract Factory
Builder
Visitor
Interpreter
```

a nuestra tienda online simplemente porque todavía no los hemos utilizado.

En nuestro ejemplo hemos seleccionado cinco patrones.

Si eliminamos determinados requisitos, quizá podamos eliminar algunos de ellos.

---

# 🔄 Introducir patrones progresivamente

No es obligatorio diseñar toda la aplicación utilizando cinco patrones desde el primer momento.

Podríamos evolucionar progresivamente.

## Primera etapa

```text
TiendaOnline
```

Una solución directa.

## Segunda etapa

Aparecen diferentes algoritmos de pago.

```text
TiendaOnline
    └── Strategy
```

## Tercera etapa

Necesitamos integrar una API externa incompatible.

```text
TiendaOnline
    └── Strategy
           └── Adapter
```

## Cuarta etapa

El ciclo de vida del pedido empieza a complicarse.

```text
Pedido
    ├── Strategy
    │      └── Adapter
    │
    └── State
```

## Quinta etapa

Diferentes componentes necesitan reaccionar a los cambios.

```text
Pedido
    ├── Strategy
    ├── State
    └── Observer
```

## Sexta etapa

Queremos simplificar la utilización del sistema.

```text
TiendaFacade
    │
    ▼
Pedido
    ├── Strategy
    ├── State
    └── Observer
```

La incorporación de cada patrón responde a una nueva necesidad.

No se trata de una secuencia obligatoria.

El orden dependerá de cómo evolucione nuestro proyecto.

---

# 🚨 Errores frecuentes

## ❌ Combinar patrones sin identificar problemas

Introducir patrones únicamente porque conocemos su funcionamiento.

---

## ❌ Introducir todos los patrones desde el principio

Diseñar una arquitectura excesivamente compleja para requisitos todavía inexistentes.

---

## ❌ Duplicar responsabilidades

Permitir que varios componentes controlen la misma regla de negocio.

---

## ❌ Crear dependencias circulares innecesarias

Los componentes deben colaborar sin formar redes difíciles de mantener.

---

## ❌ Crear demasiadas capas

Por ejemplo:

```text
Controller
    ↓
Facade
    ↓
Manager
    ↓
Provider
    ↓
Coordinator
    ↓
Service
    ↓
Handler
```

Cada capa debe tener una responsabilidad justificada.

---

## ❌ Confundir combinación con acumulación

Una combinación de patrones debe resolver problemas complementarios.

Acumular patrones sin una intención clara no aporta necesariamente valor.

---

## ❌ Convertir la fachada en una clase gigantesca

Facade debe simplificar el acceso, no absorber toda la lógica.

---

## ❌ Ignorar las pruebas de integración

Cada patrón puede funcionar correctamente por separado y fallar cuando interactúa con otros.

---

## ❌ Confundir patrones de diseño con arquitectura completa

Los patrones GoF ayudan a resolver determinados problemas de diseño.

Pero no sustituyen las decisiones sobre persistencia, seguridad, concurrencia o arquitectura distribuida.

---

## ❌ No revisar la necesidad de los patrones

Una abstracción que fue útil inicialmente puede dejar de ser necesaria si cambian los requisitos.

---

# 🧠 Buenas prácticas

## 1️⃣ Identifica primero los problemas

Utiliza la metodología del Capítulo 28.

```text
Problema
    ↓
Contexto
    ↓
Alternativas
    ↓
Patrón
```

---

## 2️⃣ Define la intención de cada patrón

Por ejemplo:

```text
Adapter integra.

Strategy intercambia.

State controla.

Observer notifica.

Facade simplifica.
```

---

## 3️⃣ Mantén responsabilidades claras

Evita que una clase absorba innecesariamente las funciones de otras.

---

## 4️⃣ Favorece la composición cuando sea adecuada

La colaboración mediante objetos permite sustituir y combinar comportamientos.

---

## 5️⃣ Trabaja mediante contratos

Utiliza interfaces cuando permitan aislar responsabilidades y dependencias relevantes.

---

## 6️⃣ Mantén visibles las reglas de negocio

El uso de patrones no debe dificultar la comprensión de las reglas fundamentales del sistema.

---

## 7️⃣ Aprovecha las características de Java

Utiliza, cuando sea adecuado:

```text
Lambdas

Referencias a métodos

Records

Colecciones estándar

Interfaces funcionales
```

No necesitamos implementar estructuras complejas cuando el lenguaje proporciona una solución sencilla.

---

## 8️⃣ Realiza pruebas independientes

Comprueba cada componente de forma aislada.

---

## 9️⃣ Realiza pruebas de colaboración

Comprueba cómo interactúan los patrones dentro de los procesos completos.

---

## 🔟 Documenta las decisiones importantes

Los diagramas UML y los ADR pueden ayudarnos a explicar por qué existe cada patrón.

---

# 📋 Checklist para combinar patrones

## Antes de implementar

- [ ] He identificado varios problemas de diseño reales.
- [ ] He analizado el contexto de cada problema.
- [ ] He considerado soluciones más sencillas.
- [ ] Cada patrón tiene una intención definida.
- [ ] Los patrones seleccionados son complementarios.

## Durante el diseño

- [ ] Las responsabilidades están claramente separadas.
- [ ] Los componentes utilizan contratos adecuados.
- [ ] Las dependencias son comprensibles.
- [ ] He evitado dependencias circulares innecesarias.
- [ ] No existen capas sin una responsabilidad definida.
- [ ] La lógica de negocio permanece visible.

## Durante la implementación

- [ ] He aprovechado las herramientas existentes del lenguaje.
- [ ] He evitado duplicar reglas de negocio.
- [ ] He gestionado los errores relevantes.
- [ ] He realizado pruebas unitarias.
- [ ] He realizado pruebas de integración.

## Después de implementar

- [ ] La combinación resuelve los problemas identificados.
- [ ] Los beneficios compensan la complejidad.
- [ ] El diseño resulta mantenible.
- [ ] Las decisiones importantes están documentadas.
- [ ] Puedo justificar por qué existe cada patrón.

---

# ▶️ Compilar y ejecutar el proyecto

Desde el directorio del capítulo, utilizando Java 21:

## Compilar

```bash
javac -encoding UTF-8 -d out java/*.java
```

## Ejecutar la aplicación

```bash
java -cp out Main
```

## Ejecutar las pruebas

```bash
java -cp out PruebasTienda
```

No necesitamos Maven, Gradle ni dependencias externas para ejecutar este ejemplo.

---

# 📌 Resumen

En este capítulo hemos aprendido que:

- Los patrones de diseño no tienen por qué utilizarse de forma aislada.
- Diferentes patrones pueden resolver problemas complementarios.
- Debemos comenzar identificando las necesidades del sistema.
- Cada patrón debe mantener una responsabilidad diferenciada.
- Strategy permite intercambiar algoritmos de pago.
- Adapter permite integrar proveedores externos incompatibles.
- State controla el comportamiento y las transiciones del pedido.
- Observer comunica los cambios a componentes interesados.
- Facade simplifica la utilización del sistema.
- Una misma clase puede participar en varios patrones.
- Strategy y Adapter pueden colaborar.
- State y Strategy pueden controlar y ejecutar una operación.
- State y Observer pueden gestionar y comunicar transiciones.
- Command y Memento pueden colaborar para implementar Undo.
- Composite, Iterator y Visitor pueden organizar, recorrer y procesar estructuras.
- Java permite simplificar determinados patrones mediante lambdas y referencias a métodos.
- Combinar patrones puede mejorar la mantenibilidad y extensibilidad.
- También puede aumentar la complejidad y la indirección.
- Las pruebas de integración son fundamentales.
- Los patrones no sustituyen a una arquitectura completa.
- Debemos evitar el sobrediseño.
- No existe una combinación universalmente correcta.
- En determinadas situaciones, eliminar patrones puede mejorar el diseño.

La pregunta fundamental de este capítulo es:

> **¿Estamos combinando patrones porque resuelven problemas complementarios o simplemente porque conocemos su funcionamiento?**

---

# 🎓 Conclusiones

Durante esta serie hemos estudiado los patrones de diseño de manera individual.

Hemos aprendido sus:

```text
Intenciones

Participantes

Estructuras

Implementaciones

Ventajas

Desventajas

Casos de uso
```

Sin embargo, los proyectos reales suelen necesitar soluciones que combinan diferentes mecanismos.

En nuestro ejemplo de comercio electrónico hemos utilizado:

```text
FACADE
    ↓
Simplificar

STATE
    ↓
Controlar comportamiento

STRATEGY
    ↓
Intercambiar algoritmos

ADAPTER
    ↓
Integrar componentes

OBSERVER
    ↓
Comunicar cambios
```

Cada patrón resuelve un problema.

Y todos colaboran para construir una solución común.

Pero debemos recordar algo fundamental.

No estamos obligados a utilizar patrones.

Tampoco estamos obligados a combinarlos.

La utilización de varios patrones solo estará justificada cuando los beneficios compensen los costes.

Nuestra metodología continúa siendo:

```text
PROBLEMA
    ↓
CONTEXTO
    ↓
IDENTIFICAR RESPONSABILIDADES
    ↓
IDENTIFICAR QUÉ CAMBIA
    ↓
COMPARAR ALTERNATIVAS
    ↓
SELECCIONAR PATRONES
    ↓
DISEÑAR SU COLABORACIÓN
    ↓
IMPLEMENTAR
    ↓
PROBAR
    ↓
REVISAR
```

No buscamos construir una arquitectura que contenga el mayor número posible de patrones.

Buscamos construir software:

```text
Comprensible

Mantenible

Extensible

Comprobable

Cohesionado

Adecuado a sus requisitos
```

Porque conocer los patrones es importante.

Saber seleccionarlos es todavía más importante.

Y saber combinarlos sin introducir complejidad innecesaria es una capacidad fundamental del diseño de software.

> **Los patrones de diseño no son piezas que debamos encajar a la fuerza, sino herramientas que pueden colaborar para resolver problemas complementarios.**

---

# 🖼️ Infografía

Aquí os dejo una infografía sobre este **capítulo 29**.

![Infografía](infografia/P5-C29.PNG)

---

**📚 Patrones de Diseño desde Cero**

*Aprende a diseñar software mantenible con ejemplos reales.*