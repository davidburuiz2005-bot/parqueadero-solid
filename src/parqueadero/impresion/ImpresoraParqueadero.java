package parqueadero.impresion;

import java.time.LocalDateTime;

import parqueadero.modelo.Registro;

public interface ImpresoraParqueadero {

    void imprimirTiqueteEntrada(Registro registro);

    void imprimirSinCupo(String tipo, String identificador);

    void imprimirTipoVehiculoNoSoportado(String tipo);

    void imprimirTiqueteSalida(Registro registro, LocalDateTime horaSalida, long horas, String valorTexto,
            String medioPago, String referencia);

    void imprimirVehiculoNoEncontrado(String identificador);

    void imprimirMedioPagoNoValido(String medioPago);

    void imprimirCierreCaja(double totalEfectivo, double totalTarjeta, double totalNequi, double total);

    void imprimirReporteMensual(int carros, int motos, int bicicletas, double ingresos);

    void imprimirSaltoLinea();
}
