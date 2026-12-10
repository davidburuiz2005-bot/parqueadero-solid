package parqueadero.modelo;

public class TipoVehiculo {

    private final String codigo;
    private final String nombrePlural;
    private final int cupoMaximo;
    private final double tarifaPorHora;

    public TipoVehiculo(String codigo, String nombrePlural, int cupoMaximo, double tarifaPorHora) {
        this.codigo = codigo;
        this.nombrePlural = nombrePlural;
        this.cupoMaximo = cupoMaximo;
        this.tarifaPorHora = tarifaPorHora;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombrePlural() {
        return nombrePlural;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }
}
