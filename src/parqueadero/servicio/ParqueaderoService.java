package parqueadero.servicio;

import java.time.LocalDateTime;
import parqueadero.impresion.FormateadorMoneda;
import parqueadero.impresion.ImpresoraConsola;
import parqueadero.impresion.ImpresoraParqueadero;
import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.repositorio.RepositorioMemoria;

public class ParqueaderoService {

    private RepositorioMemoria repositorio = new RepositorioMemoria();
    private NotificadorCorreo notificador = new NotificadorCorreo();
    private ImpresoraParqueadero impresora = new ImpresoraConsola();
    private CalculadoraTarifa calculadoraTarifa = new CalculadoraTarifa();

    private double totalEfectivo = 0;
    private double totalTarjeta = 0;
    private double totalNequi = 0;
    private int consecutivoNequi = 1000;

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador;
        if (vehiculo instanceof Bicicleta) {
            identificador = ((Bicicleta) vehiculo).getCodigoFicha();
        } else {
            identificador = vehiculo.getPlaca();
        }

        int cupos;
        switch (vehiculo.getTipo()) {
            case "CARRO":
                cupos = 2;
                break;
            case "MOTO":
                cupos = 3;
                break;
            case "BICICLETA":
                cupos = 5;
                break;
            default:
                impresora.imprimirTipoVehiculoNoSoportado(vehiculo.getTipo());
                return;
        }

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= cupos) {
            impresora.imprimirSinCupo(vehiculo.getTipo(), identificador);
            return;
        }

        Registro registro = new Registro(identificador, vehiculo.getTipo(), cliente, hora);
        repositorio.guardar(registro);
        impresora.imprimirTiqueteEntrada(registro);
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            impresora.imprimirVehiculoNoEncontrado(identificador);
            return;
        }

        long horas = calculadoraTarifa.calcularHorasCobrables(registro.getHoraEntrada(), hora);

        double valor;
        if (registro.getTipo().equals("CARRO")) {
            valor = calculadoraTarifa.calcularValorBase(horas, 4000);
        } else if (registro.getTipo().equals("MOTO")) {
            valor = calculadoraTarifa.calcularValorBase(horas, 2000);
        } else if (registro.getTipo().equals("BICICLETA")) {
            valor = calculadoraTarifa.calcularValorBase(horas, 500);
        } else {
            valor = 0;
        }

        if (registro.getCliente().isEstudiante()) {
            valor = valor - (valor * 0.10);
        }

        if (registro.getCliente() instanceof ClienteMensualidad) {
            valor = 0;
        }

        String referencia = "";
        switch (medioPago) {
            case "EFECTIVO":
                totalEfectivo = totalEfectivo + valor;
                break;
            case "TARJETA":
                valor = valor + (valor * 0.03);
                totalTarjeta = totalTarjeta + valor;
                break;
            case "NEQUI":
                consecutivoNequi++;
                referencia = "NEQUI-" + consecutivoNequi;
                totalNequi = totalNequi + valor;
                break;
            default:
                impresora.imprimirMedioPagoNoValido(medioPago);
                return;
        }

        if (!(registro.getCliente() instanceof ClienteMensualidad)) {
            registro.getCliente().pagar(valor);
        }

        registro.cerrar(hora, valor, medioPago);

        String valorTexto = (registro.getCliente() instanceof ClienteMensualidad)
                ? "Mensualidad"
                : FormateadorMoneda.formatear(valor);

        impresora.imprimirTiqueteSalida(registro, hora, horas, valorTexto, medioPago, referencia);

        if (registro.getCliente().getCorreo() != null) {
            notificador.enviar(registro.getCliente().getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.getIdentificador() + " salio a las " + hora.toLocalTime() + ".");
        }
        impresora.imprimirSaltoLinea();
    }

    public void cerrarCaja() {
        double total = totalEfectivo + totalTarjeta + totalNequi;
        impresora.imprimirCierreCaja(totalEfectivo, totalTarjeta, totalNequi, total);
        totalEfectivo = 0;
        totalTarjeta = 0;
        totalNequi = 0;
    }

    public void generarReporteMensual() {
        int carros = 0;
        int motos = 0;
        int bicicletas = 0;
        double ingresos = 0;
        for (Registro r : repositorio.listar()) {
            if (r.getTipo().equals("CARRO")) {
                carros++;
            } else if (r.getTipo().equals("MOTO")) {
                motos++;
            } else if (r.getTipo().equals("BICICLETA")) {
                bicicletas++;
            }
            if (!r.isActivo()) {
                ingresos = ingresos + r.getValor();
            }
        }
        impresora.imprimirReporteMensual(carros, motos, bicicletas, ingresos);
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.getCliente().getCorreo() != null) {
                notificador.enviar(r.getCliente().getCorreo(), "Promocion", mensaje);
            }
        }
        impresora.imprimirSaltoLinea();
    }
}
