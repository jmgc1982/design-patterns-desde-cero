# 📚 Patrones de Diseño desde Cero

> **Aprende a diseñar software mantenible con ejemplos reales.**

## 🎯 Parte V - Aplicación práctica y cierre
## Capítulo 31 - Proyecto final aplicando varios patrones de diseño

> **El reto:** construir en Java el flujo de compra de una tienda online. Si el banco rechaza el pago, el pedido debe seguir pendiente. Si lo acepta, el cliente debe recibir su confirmación. Y si falla el correo, debemos poder reintentar el aviso sin volver a cobrar.

## 📖 1. Introducción

En el capítulo 29 combinamos cinco patrones en una tienda online. En el capítulo 30 descubrimos un fallo que su diagrama de clases, por sí solo, no revelaba: el cliente podía recibir un correo de confirmación aunque el banco hubiera rechazado el pago.

Para cerrar la serie vamos a construir una versión ejecutable de aquella tienda. Seguiremos un pedido de **49,90 €** desde el primer intento de pago hasta su envío. En el recorrido veremos qué decisión corresponde a **Strategy**, **Adapter**, **State**, **Observer** y **Facade**, y cómo comprobar que colaboran correctamente.

## 🎯 2. Objetivos de aprendizaje

Al terminar el proyecto podrás:

- Incorporar un método de pago sin modificar las reglas del pedido.
- Adaptar una pasarela que trabaja en céntimos a una aplicación que expresa los importes en euros.
- Representar qué operaciones admite un pedido pendiente, pagado o enviado.
- Notificar un pago confirmado y reintentar los avisos pendientes.
- Revisar el diseño a partir de resultados observables: cuántos cobros se intentan, cuántos correos se envían y en qué estado queda el pedido.

## 🚨 3. El problema

Imagina que todo ocurre dentro del botón «Comprar». Su código elige la forma de pago, convierte euros en céntimos, llama al banco, modifica el pedido y envía el correo. Ahora el servicio de correo falla justo después de que el banco acepte el cargo.

¿Qué parte de la operación repetirías?

Si ejecutas otra vez el botón completo, podrías cobrar dos veces. Si das todo el proceso por terminado, el cliente podría quedarse sin confirmación. El diseño debe permitir distinguir **un pago pendiente** de **un aviso pendiente de entrega**.

## 👍 4. Motivación

Antes de elegir las clases, escribimos las reglas que podremos comprobar:

| Situación | Resultado esperado |
| --- | --- |
| El banco rechaza el pago | El pedido sigue pendiente y no se genera ningún aviso. |
| El banco acepta el pago | El pedido pasa a pagado y se prepara un aviso por suscriptor. |
| El cliente vuelve a pulsar «Comprar» tras pagar | La tienda responde `YA_PAGADO` antes de llamar al banco. |
| Un suscriptor indica que no ha podido entregar el aviso | Su aviso queda pendiente para el próximo intento. |
| Se solicita el envío | Solo un pedido pagado puede pasar a enviado. |

La cuarta regla explica una decisión importante: **confirmar la compra y despachar sus avisos son dos operaciones distintas**.

## 💻 5. La solución

| Patrón | Pregunta que resuelve | Aplicación en la tienda |
| --- | --- | --- |
| **Strategy** | ¿Cómo cobramos este pedido? | `MetodoPago` permite elegir la forma de cobro en cada compra. |
| **Adapter** | ¿Cómo utilizamos una API bancaria que acepta céntimos? | `Tarjeta` implementa `MetodoPago` y traduce el importe antes de llamar a `Banco`. |
| **State** | ¿Qué puede hacerse con el pedido en su estado actual? | `Pedido` delega el pago y el envío en `Estado`. |
| **Observer** | ¿Quién necesita enterarse de que un pedido se ha pagado? | Los suscriptores registrados reciben el identificador del pedido. Cada entrega se sigue por separado. |
| **Facade** | ¿Qué necesita conocer el código que inicia la compra? | `TiendaFacade.confirmarCompra()` coordina el pago y la preparación de los avisos. |

Hay un detalle interesante: `Tarjeta` desempeña dos papeles. Para el pedido es una estrategia de pago intercambiable. Para la integración con el banco es un adaptador. **Una misma clase puede participar en dos patrones cuando ambas responsabilidades encajan en la misma operación.**

## 📊 6. UML

Este diagrama de secuencia muestra qué ocurre cuando **el cobro funciona y el primer intento de enviar el correo falla**. Sigue las llamadas al banco: solo hay una.

![Diagrama UML](./imagenes/UML.png)

## 🖥️ 7. Implementación en Java

El proyecto cabe en un archivo y utiliza únicamente la biblioteca estándar. Guarda el código como `TiendaDemo.java`. El ejemplo y la salida se han comprobado con **Java 21**.

```java
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class TiendaDemo {

    enum Resultado { CONFIRMADO, RECHAZADO, YA_PAGADO }

    // Strategy: contrato que utiliza el pedido para cobrar en euros.
    interface MetodoPago {
        boolean cobrar(BigDecimal euros);
    }

    // API de la pasarela externa: espera un número entero de céntimos.
    interface Banco {
        boolean cargarCentimos(long centimos);
    }

    // Adapter: permite usar la pasarela como método de pago.
    record Tarjeta(Banco banco) implements MetodoPago {
        @Override
        public boolean cobrar(BigDecimal euros) {
            long centimos = euros.movePointRight(2).longValueExact();
            return banco.cargarCentimos(centimos);
        }
    }

    // State: cada estado admite las operaciones que le corresponden.
    enum Estado {
        PENDIENTE {
            @Override
            Resultado pagar(Pedido pedido, MetodoPago metodo) {
                if (!metodo.cobrar(pedido.total)) {
                    return Resultado.RECHAZADO;
                }
                pedido.estado = PAGADO;
                return Resultado.CONFIRMADO;
            }
        },
        PAGADO {
            @Override
            void enviar(Pedido pedido) {
                pedido.estado = ENVIADO;
            }
        },
        ENVIADO;

        // Tanto PAGADO como ENVIADO corresponden a un pedido ya cobrado.
        Resultado pagar(Pedido pedido, MetodoPago metodo) {
            return Resultado.YA_PAGADO;
        }

        void enviar(Pedido pedido) {
            throw new IllegalStateException("Envío no permitido en estado " + this);
        }
    }

    static final class Pedido {
        private final String id;
        private final BigDecimal total;
        private Estado estado = Estado.PENDIENTE;

        Pedido(String id, BigDecimal total) {
            if (total.signum() <= 0) {
                throw new IllegalArgumentException("El total debe ser positivo");
            }
            this.id = id;
            this.total = total.setScale(2, RoundingMode.UNNECESSARY);
        }

        Resultado pagar(MetodoPago metodo) {
            return estado.pagar(this, metodo);
        }

        void enviar() {
            estado.enviar(this);
        }
    }

    // Observer: true indica que este suscriptor ha entregado su aviso.
    interface Suscriptor {
        boolean alPagarse(String idPedido);
    }

    record Aviso(String idPedido, Suscriptor destino) {}

    static final class TiendaFacade {
        private final List<Suscriptor> suscriptores = new ArrayList<>();
        private final List<Aviso> pendientes = new ArrayList<>();

        void suscribir(Suscriptor suscriptor) {
            suscriptores.add(suscriptor);
        }

        Resultado confirmarCompra(Pedido pedido, MetodoPago metodo) {
            Resultado resultado = pedido.pagar(metodo);

            if (resultado == Resultado.CONFIRMADO) {
                for (Suscriptor destino : suscriptores) {
                    pendientes.add(new Aviso(pedido.id, destino));
                }
            }

            return resultado;
        }

        void despacharAvisos() {
            var iterador = pendientes.iterator();

            while (iterador.hasNext()) {
                Aviso aviso = iterador.next();
                if (aviso.destino().alPagarse(aviso.idPedido())) {
                    iterador.remove();
                }
            }
        }
    }

    public static void main(String[] args) {
        var tienda = new TiendaFacade();
        var pedido = new Pedido("PED-31", new BigDecimal("49.90"));

        tienda.suscribir(id -> {
            System.out.println("Correo de confirmación: " + id);
            return true;
        });

        MetodoPago tarjeta = new Tarjeta(centimos -> {
            System.out.println("Banco: cargo de " + centimos + " céntimos");
            return true;
        });

        MetodoPago pagoRechazado = euros -> false;

        System.out.println(tienda.confirmarCompra(pedido, pagoRechazado));
        tienda.despacharAvisos();

        System.out.println(tienda.confirmarCompra(pedido, tarjeta));
        tienda.despacharAvisos();

        System.out.println(tienda.confirmarCompra(pedido, tarjeta));
        tienda.despacharAvisos();

        pedido.enviar();
        System.out.println("Estado final: " + pedido.estado);
    }
}
```

Desde el directorio donde hayas guardado el archivo, ejecuta:

```bash
java TiendaDemo.java
```

**Salida esperada**

```text
RECHAZADO
Banco: cargo de 4990 céntimos
CONFIRMADO
Correo de confirmación: PED-31
YA_PAGADO
Estado final: ENVIADO
```

## 🦶 8. Explicación paso a paso

1. **Primer intento.** La estrategia `pagoRechazado` devuelve `false`. El pedido conserva el estado `PENDIENTE`. Cuando la tienda intenta despachar los avisos, la lista está vacía.
2. **Segundo intento.** Elegimos `tarjeta`. El adaptador convierte `49.90` euros en `4990` céntimos y llama al banco simulado. Tras recibir la aceptación, el pedido pasa a `PAGADO`.
3. **Confirmación.** La fachada recibe `CONFIRMADO` y prepara un aviso para el suscriptor de correo. `despacharAvisos()` lo entrega y lo retira de la lista.
4. **Tercer intento.** El estado `PAGADO` responde `YA_PAGADO`. En la salida puedes comprobar que la línea `Banco: cargo de 4990 céntimos` aparece una sola vez. Tampoco se prepara otro aviso.
5. **Envío.** El estado `PAGADO` admite `enviar()` y realiza la transición a `ENVIADO`. Si movieras esa llamada al principio del programa, obtendrías una excepción antes de iniciar el cobro.

**¿Y el fallo del correo que planteamos en el capítulo 30?** Para reproducir la secuencia del UML, sustituye la llamada a `tienda.suscribir(...)` del ejemplo por esta:

```java
tienda.suscribir(new Suscriptor() {
    private int intentos;

    @Override
    public boolean alPagarse(String idPedido) {
        intentos++;
        if (intentos == 1) {
            System.out.println("Correo pendiente: " + idPedido);
            return false;
        }
        System.out.println("Correo entregado: " + idPedido);
        return true;
    }
});
```

En el primer despacho posterior al cobro verás `Correo pendiente: PED-31`. En el siguiente verás `Correo entregado: PED-31`. El `main` también vuelve a pulsar «Comprar» entre ambos despachos para probar el caso del capítulo 30. Puedes quitar esa tercera llamada a `confirmarCompra()` y conservar el último `despacharAvisos()`: el correo se reintentará igualmente. **Reintentar la notificación ya no requiere repetir la compra.**

## 👍 9. Ventajas

- **Los cambios tienen un lugar concreto.** Si el banco modifica la unidad monetaria que acepta, revisamos `Tarjeta`. Si la tienda permite cancelar un pedido pagado, revisamos sus estados.
- **Podemos probar el comportamiento sin servicios externos.** El banco y el correo son simulados. Podemos provocar un rechazo o un fallo de entrega en el intento exacto que queramos probar.
- **Cada suscriptor lleva su propio seguimiento.** Si la facturación confirma la entrega y el correo devuelve `false`, el próximo despacho solo reintenta el correo.

## 👎 10. Desventajas

- **Hay más piezas que recorrer.** Para seguir un cobro aceptado hay que leer la fachada, el pedido, el estado y la estrategia. El diagrama de secuencia ayuda a reconstruir ese recorrido.
- **Los avisos viven en memoria.** Al detener el programa se pierden los pendientes. Una tienda que deba recuperarlos tras un reinicio necesitaría persistirlos junto con el cambio de estado del pedido.
- **El ejemplo procesa llamadas sucesivas.** Dos peticiones simultáneas o una respuesta bancaria perdida requieren medidas adicionales, como control de concurrencia y una clave de idempotencia que identifique el mismo intento ante la pasarela.

## 🏗️ 11. Casos de uso

El diseño resulta útil cuando una operación principal desencadena acciones que pueden fallar o reintentarse por separado.

| Contexto | Operación principal | Acción que puede reintentarse |
| --- | --- | --- |
| Tienda online | Confirmar el pago del pedido | Enviar el correo de confirmación |
| Venta de entradas | Registrar la compra de una localidad | Entregar la entrada al comprador |
| Plataforma de cursos | Confirmar la matrícula | Enviar las instrucciones de acceso |

En los tres casos conviene responder a la misma pregunta: **si falla la última columna, ¿qué información debemos conservar para recuperarnos?**

## 👌 12. Buenas prácticas

- **Expresa los importes con unidades claras.** `cobrar(euros)` y `cargarCentimos(centimos)` hacen visible la conversión. Una prueba de `49.90 → 4990` protege la integración.
- **Genera el aviso al producirse la transición.** `CONFIRMADO` significa que el pedido acaba de pasar a pagado. `YA_PAGADO` comunica que esa transición ocurrió antes.
- **Comprueba los efectos observables.** Además del estado final, cuenta las llamadas al banco y las entregas a cada suscriptor. Dos cargos pueden dejar exactamente el mismo estado `PAGADO` que un único cargo.
- **Define qué significa entregar.** En esta demo, el suscriptor devuelve `true` para retirar su aviso y `false` para conservarlo. Esa convención permite probar el reintento sin depender de un servidor de correo.

## ⚠️ 13. Errores frecuentes

| Error | Consecuencia |
| --- | --- |
| Llamar al banco antes de consultar el estado | Un pedido ya pagado puede generar otro intento de cobro. |
| Preparar el correo tanto para `CONFIRMADO` como para `YA_PAGADO` | Un segundo clic del cliente genera una confirmación duplicada. |
| Retirar un aviso antes de que su destinatario confirme la entrega | Un fallo temporal puede dejar al cliente sin correo. |
| Reintentar todos los avisos del pedido en bloque | Un suscriptor que ya terminó puede ejecutar dos veces su tarea. |
| Usar un único `boolean` para resumir toda la compra | Quien recibe `false` puede desconocer si falló el cobro o la notificación y repetir la operación equivocada. |

## ↕️ 14. Comparación con otros patrones

**Strategy y State.** Ambos permiten delegar comportamiento. Aquí, el cliente de la tienda elige el método de pago. En cambio, es la evolución del propio pedido la que determina si admite pagar o enviar. Una tarjeta válida no debería poder cobrar por segunda vez un pedido enviado.

**Adapter y Facade.** `Tarjeta` traduce entre dos contratos concretos: euros en la aplicación y céntimos en el banco. `TiendaFacade` reúne varias operaciones para que quien inicia la compra pueda trabajar con `confirmarCompra()`.

**Observer y Command.** Observer encaja porque varias partes pueden querer enterarse del mismo hecho: «el pedido se ha pagado». Si el requisito fuera representar una orden concreta que alguien debe ejecutar más tarde, por ejemplo «emitir esta factura», tendría sentido valorar Command.

## 📝 15. Resumen

Para seguir el diseño basta con hacer tres preguntas sobre el pedido `PED-31`:

| Pregunta | Dónde encontrar la respuesta |
| --- | --- |
| ¿Podemos cobrarlo ahora? | En su estado actual. |
| ¿Cómo ejecutamos el cobro elegido? | En la estrategia de pago y, si interviene el banco, en el adaptador. |
| ¿Qué queda por hacer después de cobrar? | En los avisos pendientes de cada suscriptor. |

Esta separación permite que un pedido esté **pagado** y, al mismo tiempo, tenga un **correo pendiente**. Esa distinción resuelve el problema con el que abrimos el capítulo.

## 📝 16. Conclusiones

En el primer capítulo de la serie partimos de una clase que enviaba notificaciones por correo, SMS y *push*. Entonces nos preguntábamos cómo añadir un canal sin modificar continuamente la misma clase. Treinta capítulos después podemos plantear una pregunta más precisa: **¿qué hecho justifica enviar esa notificación y qué hacemos si la entrega falla?**

Esa pregunta explica buena parte del proyecto final. El estado decide si se puede pagar. La estrategia realiza el cobro. El adaptador habla con el banco. Los suscriptores reaccionan al pago confirmado. Y una prueba con dos clics y un correo fallido nos permite comprobar si el diseño cumple lo que promete al cliente.

# 🖼️ Infografía

Aquí os dejo una infografía sobre este **capítulo 31**.

![Infografía](infografia/P5-C31.PNG)

# 🎉 ¡GRACIAS!

Gracias por acompañarme en los **31 capítulos de Patrones de Diseño desde Cero**. 📚

![Gracias](imagenes/gracias.png)

[![Gracias](../../imagenes/portada.png)](../../README.md#-contenido-de-la-serie)

🏠 [Volver al inicio de la serie](https://github.com/jmgc1982/design-patterns-desde-cero)