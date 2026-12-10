package parqueadero.pago;

public class PagoEfectivo implements MedioPago {

    private double totalRecaudado = 0;

    @Override
    public String getCodigo() {
        return "EFECTIVO";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Efectivo";
    }

    @Override
    public ResultadoPago procesar(double montoBase) {
        totalRecaudado += montoBase;
        return new ResultadoPago(montoBase, "");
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
