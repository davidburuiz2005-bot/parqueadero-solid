package parqueadero.app;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import parqueadero.impresion.ImpresoraConsola;
import parqueadero.impresion.ImpresoraParqueadero;
import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Camioneta;
import parqueadero.modelo.Carro;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Moto;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.pago.MedioPago;
import parqueadero.pago.PagoDaviplata;
import parqueadero.pago.PagoEfectivo;
import parqueadero.pago.PagoNequi;
import parqueadero.pago.PagoTarjeta;
import parqueadero.repositorio.RepositorioMemoria;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.roles.Administrador;
import parqueadero.roles.Taquillero;
import parqueadero.servicio.CalculadoraTarifa;
import parqueadero.servicio.ParqueaderoService;

public class Main {

    public static void main(String[] args) {
        RepositorioRegistros repositorio = new RepositorioMemoria();
        Notificador notificador = new NotificadorCorreo();
        ImpresoraParqueadero impresora = new ImpresoraConsola();
        CalculadoraTarifa calculadoraTarifa = new CalculadoraTarifa();

        List<TipoVehiculo> tiposVehiculo = Arrays.asList(
                new TipoVehiculo("CARRO", "Carros", 2, 4000),
                new TipoVehiculo("MOTO", "Motos", 3, 2000),
                new TipoVehiculo("BICICLETA", "Bicicletas", 5, 500),
                new TipoVehiculo("CAMIONETA", "Camionetas", 1, 5000));

        List<MedioPago> mediosPago = Arrays.asList(
                new PagoEfectivo(),
                new PagoTarjeta(),
                new PagoNequi(),
                new PagoDaviplata());

        ParqueaderoService servicio = new ParqueaderoService(repositorio, notificador, impresora,
                calculadoraTarifa, tiposVehiculo, mediosPago);

        Taquillero taquillero = new Taquillero("Pedro", servicio);
        Administrador administrador = new Administrador("Laura", servicio);

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com", false);
        Cliente luis = new Cliente("Luis Rios", null, true);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null, false);
        Cliente carlos = new Cliente("Carlos Ruiz", "carlos@correo.com", false);

        taquillero.registrarEntrada(new Carro("ABC123"), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F"), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07"), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456"), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789"), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));
        taquillero.registrarEntrada(new Camioneta("JKL321"), carlos, LocalDateTime.of(2026, 11, 27, 9, 30));
        taquillero.registrarEntrada(new Camioneta("MNO654"), jorge, LocalDateTime.of(2026, 11, 27, 9, 45));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("JKL321", LocalDateTime.of(2026, 11, 27, 11, 15), "DAVIPLATA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}
