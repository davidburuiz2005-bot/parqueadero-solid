package parqueadero.impresion;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import parqueadero.modelo.Registro;
import parqueadero.pago.MedioPago;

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
    public void imprimirCierreCaja(List<MedioPago> mediosPago, double total) {
        System.out.println("======= CIERRE DE CAJA =======");
        for (MedioPago medio : mediosPago) {
            String etiqueta = String.format("%-9s", medio.getEtiquetaCierre() + ":");
            System.out.println(etiqueta + " " + FormateadorMoneda.formatear(medio.getTotalRecaudado()));
        }
        System.out.println("Total:    " + FormateadorMoneda.formatear(total));
        System.out.println("==============================");
        System.out.println();
    }

    @Override
    public void imprimirReporteMensual(Map<String, Integer> conteoPorCategoria, double ingresos) {
        System.out.println("====== REPORTE MENSUAL =======");
        for (Map.Entry<String, Integer> entry : conteoPorCategoria.entrySet()) {
            String etiqueta = String.format("%-11s", entry.getKey() + ":");
            System.out.println(etiqueta + " " + entry.getValue());
        }
        System.out.println("Ingresos:   " + FormateadorMoneda.formatear(ingresos));
        System.out.println("==============================");
        System.out.println();
    }

    @Override
    public void imprimirSaltoLinea() {
        System.out.println();
    }
}
