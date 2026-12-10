package parqueadero.roles;

import java.time.LocalDateTime;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Vehiculo;

public class Taquillero implements OperacionesTaquilla {

    private final String nombre;
    private final OperacionesTaquilla operacionesTaquilla;

    public Taquillero(String nombre, OperacionesTaquilla operacionesTaquilla) {
        this.nombre = nombre;
        this.operacionesTaquilla = operacionesTaquilla;
    }

    @Override
    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        operacionesTaquilla.registrarEntrada(vehiculo, cliente, hora);
    }

    @Override
    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        operacionesTaquilla.registrarSalida(identificador, hora, medioPago);
    }

    public String getNombre() {
        return nombre;
    }
}
