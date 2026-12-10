# Parqueadero El Parque - Refactorización SOLID

Proyecto para la gestión de entradas, salidas, cobros y reportes de un parqueadero. El objetivo del taller fue tomar el código base, corregir las fallas de diseño aplicando los principios SOLID y agregar nuevos requerimientos sin tocar la lógica principal.

## Problemas encontrados en el código base

Al revisar el proyecto inicial se identificaron varios problemas que dificultaban su mantenimiento:

* **SRP (Responsabilidad Única):** `ParqueaderoService` hacía demasiadas cosas a la vez: manejaba el flujo del parqueadero, calculaba horas y tarifas, formateaba valores en pesos e imprimía por consola. Además, `Registro` tenía sus atributos públicos.
* **LSP (Sustitución de Liskov):** `Bicicleta` heredaba `getPlaca()` y lanzaba `UnsupportedOperationException`. Lo mismo pasaba con `ClienteMensualidad` al heredar `pagar()`, lo que obligaba a usar `instanceof` en `ParqueaderoService`.
* **ISP (Segregación de Interfaces):** La interfaz `OperacionesParqueadero` mezclaba métodos de taquilla y de administración, obligando a `Taquillero` y `Administrador` a implementar métodos que no les correspondían lanzando excepciones.
* **OCP (Abierto / Cerrado):** Para validar cupos, tarifas y medios de pago (`CARRO`, `MOTO`, `BICICLETA`, `EFECTIVO`, `TARJETA`, `NEQUI`) se usaban bloques `switch` e `if/else` rígidos en el servicio y en la impresora.
* **DIP (Inversión de Dependencias):** `ParqueaderoService` creaba directamente sus dependencias con `new` (`RepositorioMemoria`, `NotificadorCorreo`, `ImpresoraConsola`) y los roles dependían de la clase concreta del servicio.

## Cambios aplicados

* **SRP:** Se movió el cálculo de tiempo y tarifas a `CalculadoraTarifa`, la salida por consola a `ImpresoraParqueadero` e `ImpresoraConsola`, y el formato de dinero a `FormateadorMoneda`. En `Registro` se encapsularon los atributos con getters y el método `cerrar()`.
* **LSP:** Se creó la clase abstracta `VehiculoConPlaca` para `Carro` y `Moto`, mientras `Vehiculo` quedó con `getIdentificador()` para soportar tanto placas como la ficha de `Bicicleta`. En `Cliente` y `ClienteMensualidad` se usó polimorfismo para calcular el valor a pagar y el texto del tiquete.
* **ISP:** Se dividió la interfaz original en `OperacionesTaquilla` (para `Taquillero`) y `OperacionesAdministracion` (para `Administrador`).
* **OCP:** Se creó `TipoVehiculo` para configurar código, nombre plural, cupo máximo y tarifa por hora de cada vehículo, y la interfaz `MedioPago` (`PagoEfectivo`, `PagoTarjeta`, `PagoNequi`) junto con `ResultadoPago`.
* **DIP:** Se definieron las interfaces `RepositorioRegistros` y `Notificador`, inyectando todas las dependencias por constructor desde `Main.java`.

## Extensiones realizadas

Para comprobar que el diseño quedó abierto a extensiones, se agregaron dos requerimientos nuevos sin modificar `ParqueaderoService` ni `ImpresoraConsola`:

* **Camioneta:** Se creó `Camioneta extends VehiculoConPlaca` y se registró en `Main.java` con cupo máximo de 1 y tarifa de $5.000/h.
* **Daviplata:** Se creó `PagoDaviplata implements MedioPago` sin recargo y con consecutivo desde `DAVIPLATA-2001`, registrándolo también en `Main.java`.

## Compilación y ejecución

Desde la raíz del proyecto:

```bash
javac -d out -sourcepath src src/parqueadero/app/Main.java
java -cp out parqueadero.app.Main
