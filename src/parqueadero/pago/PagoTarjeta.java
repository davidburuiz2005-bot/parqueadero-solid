package parqueadero.pago;

public class PagoTarjeta implements MedioPago {

    private static final double PORCENTAJE_RECARGO = 0.03;
    private double totalRecaudado = 0;

    @Override
    public String getCodigo() {
        return "TARJETA";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Tarjeta";
    }

    @Override
    public ResultadoPago procesar(double montoBase) {
        double valorFinal = montoBase + (montoBase * PORCENTAJE_RECARGO);
        totalRecaudado += valorFinal;
        return new ResultadoPago(valorFinal, "");
    }

    @Override
    public double getTotalRecaudado() {
        return totalRecaudado;
    }

    @Override
    public void reiniciarTotal() {
        totalRecaudado = 0;
    }
}
