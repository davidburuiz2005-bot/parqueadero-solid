package parqueadero.modelo;

public abstract class VehiculoConPlaca extends Vehiculo {

    private final String placa;

    protected VehiculoConPlaca(String placa, String tipo) {
        super(tipo);
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    @Override
    public String getIdentificador() {
        return placa;
    }
}

