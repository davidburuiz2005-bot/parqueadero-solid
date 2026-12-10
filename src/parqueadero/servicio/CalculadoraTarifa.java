package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;

public class CalculadoraTarifa {

    public long calcularHorasCobrables(LocalDateTime entrada, LocalDateTime salida) {
        long minutos = Duration.between(entrada, salida).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas++;
        }
        return horas;
    }

    public double calcularValorBase(long horas, double tarifaPorHora) {
        return horas * tarifaPorHora;
    }
}

