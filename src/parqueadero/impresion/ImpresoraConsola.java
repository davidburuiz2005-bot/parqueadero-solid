package parqueadero.impresion;

import java.time.LocalDateTime;

import parqueadero.modelo.Registro;

public class ImpresoraConsola implements ImpresoraParqueadero {

    @Override
    public void imprimirTiqueteEntrada(Registro registro) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE ENTRADA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + registro.getTipo() + " " + registro.getIdentificador());
        System.out.println("Cliente:  " + registro.getCliente().getNombre());
        System.out.println("Entrada:  " + registro.getHoraEntrada().toLocalTime());
        System.out.println("==============================");
        System.out.println();
    }

    @Override
    public void imprimirSinCupo(String tipo, String identificador) {
        System.out.println("No hay cupo para " + tipo + " (" + identificador + ")");
        System.out.println();
    }

    @Override
    public void imprimirTipoVehiculoNoSoportado(String tipo) {
        System.out.println("Tipo de vehiculo no soportado: " + tipo);
    }

    @Override
    public void imprimirTiqueteSalida(Registro registro, LocalDateTime horaSalida, long horas, String valorTexto,
            String medioPago, String referencia) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE SALIDA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + registro.getTipo() + " " + registro.getIdentificador());
        System.out.println("Cliente:  " + registro.getCliente().getNombre());
        System.out.println("Entrada:  " + registro.getHoraEntrada().toLocalTime());
        System.out.println("Salida:   " + horaSalida.toLocalTime());
        System.out.println("Tiempo:   " + horas + " h");
        System.out.println("Valor:    " + valorTexto);
        System.out.println("Pago:     " + medioPago);
        if (!referencia.isEmpty()) {
            System.out.println("Ref.:     " + referencia);
        }
        System.out.println("==============================");
    }

    @Override
    public void imprimirVehiculoNoEncontrado(String identificador) {
        System.out.println("No se encontro el vehiculo " + identificador);
        System.out.println();
    }

    @Override
    public void imprimirMedioPagoNoValido(String medioPago) {
        System.out.println("Medio de pago no valido: " + medioPago);
        System.out.println();
    }

    @Override
    public void imprimirCierreCaja(double totalEfectivo, double totalTarjeta, double totalNequi, double total) {
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + FormateadorMoneda.formatear(totalEfectivo));
        System.out.println("Tarjeta:  " + FormateadorMoneda.formatear(totalTarjeta));
        System.out.println("Nequi:    " + FormateadorMoneda.formatear(totalNequi));
        System.out.println("Total:    " + FormateadorMoneda.formatear(total));
        System.out.println("==============================");
        System.out.println();
    }

    @Override
    public void imprimirReporteMensual(int carros, int motos, int bicicletas, double ingresos) {
        System.out.println("====== REPORTE MENSUAL =======");
        System.out.println("Carros:     " + carros);
        System.out.println("Motos:      " + motos);
        System.out.println("Bicicletas: " + bicicletas);
        System.out.println("Ingresos:   " + FormateadorMoneda.formatear(ingresos));
        System.out.println("==============================");
        System.out.println();
    }

    @Override
    public void imprimirSaltoLinea() {
        System.out.println();
    }
}
