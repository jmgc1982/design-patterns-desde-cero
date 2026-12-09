# 📚 Patrones de Diseño desde Cero

> **Aprende a diseñar software mantenible con ejemplos reales.**

# 📚 Patrones de Diseño desde Cero

## 🎯 Parte V - Aplicación práctica y cierre
## Capítulo 30 - Errores habituales al aplicar patrones de diseño

> **Pregunta del capítulo:** ¿cómo detectar que un patrón está complicando el código o, peor aún, ocultando un error de comportamiento?

### Introducción

En el capítulo 29 combinamos varios patrones en una tienda online. **Strategy** permitía elegir el método de pago y **Observer** avisaba a otros componentes cuando un pedido pasaba a pagado.

Hoy vamos a revisar ese mismo flujo desde otra perspectiva. Un cliente intenta pagar, el banco rechaza la operación y, unos segundos después, recibe un correo que dice «Tu pedido está pagado». Las clases tienen nombres reconocibles y el diagrama parece correcto. Entonces, ¿dónde está el fallo?

### Objetivos de aprendizaje

Al terminar este capítulo podrás:

- Reconocer cuándo una abstracción añade más trabajo del que ahorra.
- Distinguir entre intentar una operación y comunicar que se ha completado.
- Revisar una combinación de patrones mediante escenarios concretos.
- Escribir pruebas que comprueben qué ocurre cuando una operación falla o se repite.

### ⚠️ El problema

Imagina que encuentras este fragmento durante una revisión de código:

```java
boolean cobrado = metodoPago.cobrar(importe);

if (cobrado) {
    pedido.marcarComoPagado();
}

avisador.enviarConfirmacion(pedido);
```

Con un cobro aceptado, el cliente recibe su confirmación y todo parece funcionar. Con un cobro rechazado, el pedido sigue pendiente, pero el cliente **también recibe la confirmación**. La última línea se ejecuta en ambos casos.

Hay otra pregunta que merece la pena hacerse durante la revisión: **¿qué sucede si se vuelve a ejecutar este código para un pedido que ya está pagado?** Tal como está escrito, vuelve a intentar el cobro antes de consultar el estado del pedido.

### Motivación

Aquí tenemos dos reglas de negocio que podemos expresar sin mencionar ningún patrón:

1. Un pedido pendiente pasa a pagado cuando se confirma el cobro.
2. La confirmación se envía al producirse esa transición, una sola vez en el flujo que estamos probando.

Estas reglas son un buen punto de partida para revisar el diseño. Nos permiten explicar qué debe ocurrir si el banco acepta el pago, si lo rechaza y si alguien vuelve a pulsar el botón después de pagar.

### La solución

La corrección inmediata consiste en enviar la confirmación dentro del bloque que procesa el cobro aceptado. Si el mismo pedido puede volver a recibir la orden de pago, también conviene comprobar su estado **antes** de llamar al método de cobro.

En nuestra tienda hay un motivo adicional para reunir ambas decisiones en `Pedido`: tanto la web como la aplicación móvil pueden iniciar el pago. Si cada una implementa sus propias comprobaciones, basta con que una olvide alguna para reproducir el fallo.

| Responsabilidad | Quién la asume en el ejemplo |
| --- | --- |
| Ejecutar el cobro y comunicar si se ha aceptado | `MetodoPago`, mediante **Strategy** |
| Decidir si el pedido puede pagarse y actualizar su estado | `Pedido` |
| Reaccionar cuando el pedido pasa a pagado | Los suscriptores, mediante **Observer** |

Para representar `PENDIENTE` y `PAGADO` basta con un `enum`. El patrón **State** tendría más interés si cada estado incorporase comportamientos propios, como reglas distintas para cancelar, enviar o devolver el pedido.

### 📊 UML

El diagrama de secuencia muestra el detalle que explica el fallo: **en qué momento se emite la confirmación**. Puedes copiarlo en PlantUML para generarlo o editarlo.

![Diagrama UML](./imagenes/UML.png)

### Implementación en Java

Guarda el ejemplo en `DemoErroresHabituales.java`. Puedes ejecutarlo con Java 11 o posterior mediante `java DemoErroresHabituales.java`.

```java
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DemoErroresHabituales {

    enum Estado { PENDIENTE, PAGADO }

    enum ResultadoPago { CONFIRMADO, RECHAZADO, YA_PAGADO }

    @FunctionalInterface
    interface MetodoPago {
        boolean cobrar(BigDecimal importe);
    }

    @FunctionalInterface
    interface SuscriptorPago {
        void alPagarse(String idPedido);
    }

    static final class Pedido {
        private final String id;
        private final BigDecimal importe;
        private final List<SuscriptorPago> suscriptores = new ArrayList<>();
        private Estado estado = Estado.PENDIENTE;

        Pedido(String id, BigDecimal importe) {
            this.id = id;
            this.importe = importe;
        }

        void suscribir(SuscriptorPago suscriptor) {
            suscriptores.add(suscriptor);
        }

        ResultadoPago pagar(MetodoPago metodo) {
            if (estado == Estado.PAGADO) {
                return ResultadoPago.YA_PAGADO;
            }

            if (!metodo.cobrar(importe)) {
                return ResultadoPago.RECHAZADO;
            }

            estado = Estado.PAGADO;
            for (SuscriptorPago suscriptor : suscriptores) {
                suscriptor.alPagarse(id);
            }
            return ResultadoPago.CONFIRMADO;
        }
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido("PED-30", new BigDecimal("49.90"));
        pedido.suscribir(id -> System.out.println("Correo: pedido " + id + " pagado"));

        MetodoPago pagoRechazado = importe -> false;
        MetodoPago pagoAceptado = importe -> {
            System.out.println("Cobro aceptado: " + importe + " EUR");
            return true;
        };

        System.out.println(pedido.pagar(pagoRechazado));
        System.out.println(pedido.pagar(pagoAceptado));
        System.out.println(pedido.pagar(pagoAceptado));
    }
}
```

**Salida esperada**

```text
RECHAZADO
Cobro aceptado: 49.90 EUR
Correo: pedido PED-30 pagado
CONFIRMADO
YA_PAGADO
```

### Explicación paso a paso

1. **Primer intento.** La estrategia rechaza el cobro. `pagar()` devuelve `RECHAZADO`, el pedido sigue pendiente y ningún suscriptor recibe un aviso.
2. **Segundo intento.** La estrategia acepta el cobro. El pedido cambia a `PAGADO` y después avisa a los suscriptores. Ese orden permite que, al recibir el aviso, el pedido ya figure como pagado.
3. **Tercer intento.** El pedido ya está pagado. `pagar()` devuelve `YA_PAGADO` antes de llamar a la estrategia. En la consola aparecen un único cobro aceptado y un único correo.

### Ventajas

- Podemos probar los tres escenarios sin conectar con un banco ni enviar correos reales.
- La web y la aplicación móvil utilizan la misma operación para pagar un pedido.
- Podemos incorporar otro suscriptor, como un generador de facturas, sin modificar los métodos de pago.

### Desventajas y límites

- Los avisos son síncronos. Si un suscriptor lanza una excepción, el pedido ya figura como pagado y los suscriptores posteriores podrían quedarse sin aviso.
- El ejemplo comprueba llamadas sucesivas sobre el mismo objeto en memoria. Una tienda que recibe dos peticiones simultáneas o reintentos tras un fallo de red necesita coordinar el estado persistido y el cobro con la pasarela.
- Seguir el flujo requiere localizar los suscriptores registrados. Con una única reacción fija, una llamada directa puede resultar más fácil de mantener.

### Casos de uso

Esta revisión resulta especialmente útil cuando un mismo proceso se inicia desde varios sitios o desencadena acciones que el usuario puede ver. Por ejemplo, al confirmar una reserva y enviar el billete, al registrar una matrícula y emitir el justificante, o al aceptar una devolución y comunicar el reembolso.

En cada caso podemos formular la misma pregunta: **¿qué hecho debe haberse producido para que el mensaje que recibe el usuario sea cierto?**

### 🧠 Buenas prácticas

- **Nombra los eventos en pasado.** `PedidoPagado` expresa un hecho concreto. `ProcesarPedido` suena a una orden y deja abierta la duda de si la operación llegó a completarse.
- **Escribe el camino de error junto al de éxito.** Para un pago rechazado, comprueba tanto el estado del pedido como el número de avisos enviados.
- **Pide un ejemplo de cambio.** Si propones una interfaz, explica qué implementación necesitas sustituir o probar. En este capítulo, `MetodoPago` permite simular la aceptación y el rechazo de forma determinista.
- **Revisa el orden de los efectos.** Cobrar, cambiar el estado y enviar un correo son acciones distintas. Un diagrama de secuencia ayuda a detectar qué ocurre si alguna falla.

### 🚨 Errores frecuentes

| Error habitual | Señal que puedes observar | Cómo abordarlo |
| --- | --- | --- |
| Elegir el patrón antes de entender el problema | El equipo sabe que quiere usar Observer, pero discrepa sobre cuándo enviar el aviso. | Acordar primero qué hecho dispara la confirmación. |
| Crear una jerarquía para cada variante imaginable | Cada estado tiene su propia clase y todas contienen el mismo comportamiento. | Empezar con un `enum` y extraer clases cuando las reglas diverjan. |
| Introducir patrones en bloque | Un cambio pequeño obliga a recorrer varias capas que solo reenvían llamadas. | Revisar qué decisión toma cada capa y simplificar las que carecen de responsabilidad propia. |
| Dar por correcto un flujo porque el UML encaja | La estructura parece adecuada, pero un pago rechazado genera un correo de éxito. | Contrastar el diagrama con escenarios de aceptación, rechazo y repetición. |
| Confundir un aviso con una garantía de entrega | Se da por hecho que todos los suscriptores han terminado si el pedido figura como pagado. | Definir qué debe ocurrir si uno falla y cómo se recupera el aviso pendiente. |

### 🧠 Comparación con otros patrones

| Patrón | Pregunta que ayuda a resolver en esta tienda |
| --- | --- |
| **Strategy** | ¿Cómo intercambiamos la forma de cobrar un mismo pedido? |
| **State** | ¿Cómo cambia lo que un pedido permite hacer según su estado? |
| **Observer** | ¿Qué componentes necesitan reaccionar cuando el pedido pasa a pagado? |
| **Facade** | ¿Qué operación sencilla puede ofrecer la tienda a la web o a la aplicación móvil para iniciar la compra? |

Los cuatro aparecieron en el contexto del capítulo anterior. En esta revisión, **Strategy** y **Observer** bastan para reproducir el fallo y comprobar la corrección.

### 📌 Resumen

El defecto original estaba en una sola línea situada fuera del bloque correcto. Detectarlo exigía seguir el recorrido de un pago rechazado. Al probar también un segundo intento y una llamada posterior al éxito, descubrimos dónde comprobar el estado, cuándo cobrar y en qué momento avisar.

### 🎓 Conclusiones

En una revisión de código, prueba a preguntar «¿qué recibe el cliente si el banco rechaza el cobro?». La respuesta te obliga a recorrer el diseño desde un comportamiento observable. También te da un criterio para conservar, corregir o retirar cada abstracción.

### 🖼️ Infografía

Aquí os dejo una infografía sobre este **capítulo 30**.

![Infografía](infografia/P5-C30.PNG)

---

**📚 Patrones de Diseño desde Cero**

*Aprende a diseñar software mantenible con ejemplos reales.*
