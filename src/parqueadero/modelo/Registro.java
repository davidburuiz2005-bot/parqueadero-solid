package parqueadero.modelo;

import java.time.LocalDateTime;

public class Registro {

    private final String identificador;
    private final String tipo;
    private final Cliente cliente;
    private final LocalDateTime horaEntrada;
    private LocalDateTime horaSalida;
    private double valor;
    private String medioPago;
    private boolean activo;

    public Registro(String identificador, String tipo, Cliente cliente, LocalDateTime horaEntrada) {
        this.identificador = identificador;
        this.tipo = tipo;
        this.cliente = cliente;
        this.horaEntrada = horaEntrada;
        this.activo = true;
    }

    public void cerrar(LocalDateTime horaSalida, double valor, String medioPago) {
        this.horaSalida = horaSalida;
        this.valor = valor;
        this.medioPago = medioPago;
        this.activo = false;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getTipo() {
        return tipo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalDateTime getHoraSalida() {
        return horaSalida;
    }

    public double getValor() {
        return valor;
    }

    public String getMedioPago() {
        return medioPago;
    }

    public boolean isActivo() {
        return activo;
    }
}

