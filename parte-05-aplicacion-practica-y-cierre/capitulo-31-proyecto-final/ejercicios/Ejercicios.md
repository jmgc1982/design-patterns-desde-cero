# 📝 Ejercicios propuestos

1. **Añade un segundo suscriptor.** Simula la emisión de una factura. Haz que la factura se entregue al primer intento y que el correo falle una vez. Comprueba que, tras dos despachos, se ha emitido una sola factura.
2. **Incorpora el pago con saldo.** Crea una implementación de `MetodoPago` que descuente el importe si hay saldo suficiente. Prueba un pago aceptado y otro rechazado sin modificar `Pedido`.
3. **Amplía el ciclo de vida.** Introduce el estado `CANCELADO`. Permite cancelar solo un pedido pendiente y decide qué resultado debe devolver un intento de pago posterior. Revisa si `YA_PAGADO` seguiría siendo una respuesta correcta para ese nuevo estado.
4. **Convierte la demo en pruebas automatizadas.** Comprueba el rechazo, el pago aceptado, el segundo clic y el reintento del correo. Utiliza contadores para verificar cuántas veces se invoca cada servicio.
5. **Diseña la recuperación tras un reinicio.** Dibuja en PlantUML qué debería ocurrir si la aplicación se detiene después de registrar el pago y antes de enviar el correo. Indica qué datos necesitas guardar y cómo identificarías un aviso ya entregado.