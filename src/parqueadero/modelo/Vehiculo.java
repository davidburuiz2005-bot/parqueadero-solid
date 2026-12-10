package parqueadero.modelo;

public abstract class Vehiculo {

    private final String tipo;

    protected Vehiculo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public abstract String getIdentificador();
}
