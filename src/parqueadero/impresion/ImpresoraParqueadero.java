package parqueadero.impresion;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import parqueadero.modelo.Registro;
import parqueadero.pago.MedioPago;

public interface ImpresoraParqueadero {

    void imprimirTiqueteEntrada(Registro registro);

    void imprimirSinCupo(String tipo, String identificador);

    void imprimirTipoVehiculoNoSoportado(String tipo);

    void imprimirTiqueteSalida(Registro registro, LocalDateTime horaSalida, long horas, String valorTexto,
            String medioPago, String referencia);

    void imprimirVehiculoNoEncontrado(String identificador);

    void imprimirMedioPagoNoValido(String medioPago);

    void imprimirCierreCaja(List<MedioPago> mediosPago, double total);

    void imprimirReporteMensual(Map<String, Integer> conteoPorCategoria, double ingresos);

    void imprimirSaltoLinea();
}
