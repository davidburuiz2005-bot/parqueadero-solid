package parqueadero.servicio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import parqueadero.impresion.ImpresoraParqueadero;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.pago.MedioPago;
import parqueadero.pago.ResultadoPago;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.roles.OperacionesAdministracion;
import parqueadero.roles.OperacionesTaquilla;

public class ParqueaderoService implements OperacionesTaquilla, OperacionesAdministracion {

    private final RepositorioRegistros repositorio;
    private final Notificador notificador;
    private final ImpresoraParqueadero impresora;
    private final CalculadoraTarifa calculadoraTarifa;
    private final List<TipoVehiculo> tiposVehiculo;
    private final List<MedioPago> mediosPago;

    public ParqueaderoService(
            RepositorioRegistros repositorio,
            Notificador notificador,
            ImpresoraParqueadero impresora,
            CalculadoraTarifa calculadoraTarifa,
            List<TipoVehiculo> tiposVehiculo,
            List<MedioPago> mediosPago) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.impresora = impresora;
        this.calculadoraTarifa = calculadoraTarifa;
        this.tiposVehiculo = new ArrayList<>(tiposVehiculo);
        this.mediosPago = new ArrayList<>(mediosPago);
    }

    @Override
    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();
        TipoVehiculo tipoConfig = buscarTipoVehiculo(vehiculo.getTipo());
        if (tipoConfig == null) {
            impresora.imprimirTipoVehiculoNoSoportado(vehiculo.getTipo());
            return;
        }

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= tipoConfig.getCupoMaximo()) {
            impresora.imprimirSinCupo(vehiculo.getTipo(), identificador);
            return;
        }

        Registro registro = new Registro(identificador, vehiculo.getTipo(), cliente, hora);
        repositorio.guardar(registro);
        impresora.imprimirTiqueteEntrada(registro);
    }

    @Override
    public void registrarSalida(String identificador, LocalDateTime hora, String codigoMedioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            impresora.imprimirVehiculoNoEncontrado(identificador);
            return;
        }

        MedioPago medioPago = buscarMedioPago(codigoMedioPago);
        if (medioPago == null) {
            impresora.imprimirMedioPagoNoValido(codigoMedioPago);
            return;
        }

        TipoVehiculo tipoConfig = buscarTipoVehiculo(registro.getTipo());
        double tarifaHora = (tipoConfig != null) ? tipoConfig.getTarifaPorHora() : 0;

        long horas = calculadoraTarifa.calcularHorasCobrables(registro.getHoraEntrada(), hora);
        double valorBase = calculadoraTarifa.calcularValorBase(horas, tarifaHora);
        double valorConDescuento = registro.getCliente().calcularValorAPagar(valorBase);

        ResultadoPago resultadoPago = medioPago.procesar(valorConDescuento);
        double valorFinal = resultadoPago.getValorFinal();

        registro.getCliente().pagar(valorFinal);
        registro.cerrar(hora, valorFinal, codigoMedioPago);

        String valorTexto = registro.getCliente().formatearValorTiquete(valorFinal);
        impresora.imprimirTiqueteSalida(registro, hora, horas, valorTexto, codigoMedioPago,
                resultadoPago.getReferencia());

        if (registro.getCliente().getCorreo() != null) {
            notificador.enviar(registro.getCliente().getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.getIdentificador() + " salio a las " + hora.toLocalTime() + ".");
        }
        impresora.imprimirSaltoLinea();
    }

    @Override
    public void cerrarCaja() {
        double total = 0;
        for (MedioPago medio : mediosPago) {
            total += medio.getTotalRecaudado();
        }
        impresora.imprimirCierreCaja(mediosPago, total);
        for (MedioPago medio : mediosPago) {
            medio.reiniciarTotal();
        }
    }

    @Override
    public void generarReporteMensual() {
        Map<String, Integer> conteoPorCategoria = new LinkedHashMap<>();
        for (TipoVehiculo tipo : tiposVehiculo) {
            conteoPorCategoria.put(tipo.getNombrePlural(), 0);
        }

        double ingresos = 0;
        for (Registro r : repositorio.listar()) {
            TipoVehiculo tipo = buscarTipoVehiculo(r.getTipo());
            if (tipo != null) {
                String categoria = tipo.getNombrePlural();
                conteoPorCategoria.put(categoria, conteoPorCategoria.get(categoria) + 1);
            }
            if (!r.isActivo()) {
                ingresos += r.getValor();
            }
        }
        impresora.imprimirReporteMensual(conteoPorCategoria, ingresos);
    }

    @Override
    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.getCliente().getCorreo() != null) {
                notificador.enviar(r.getCliente().getCorreo(), "Promocion", mensaje);
            }
        }
        impresora.imprimirSaltoLinea();
    }

    private TipoVehiculo buscarTipoVehiculo(String codigo) {
        for (TipoVehiculo tipo : tiposVehiculo) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }

    private MedioPago buscarMedioPago(String codigo) {
        for (MedioPago medio : mediosPago) {
            if (medio.getCodigo().equals(codigo)) {
                return medio;
            }
        }
        return null;
    }
}
