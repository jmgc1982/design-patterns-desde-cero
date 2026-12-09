# 📝 Ejercicios propuestos

1. **Reproduce el fallo.** Modifica el ejemplo para que avise a los suscriptores cuando se rechaza el cobro. Escribe una prueba que detecte el correo indebido y recupera después el comportamiento correcto.
2. **Cuenta las llamadas.** Sustituye la salida por consola por contadores. Tras ejecutar la secuencia *rechazado → aceptado → repetido*, comprueba que hubo dos intentos de cobro y una sola confirmación.
3. **Añade un segundo suscriptor.** Registra un generador de facturas. Haz que el primer suscriptor lance una excepción y observa qué ocurre con el pedido y con la factura. ¿Qué comportamiento necesitaría tu tienda?
4. **Cuestiona una abstracción.** Imagina una versión que solo admite un correo de confirmación y carece de otros suscriptores previstos. Reescribe el ejemplo con una llamada directa y compara qué versión te resulta más fácil de probar y modificar.
