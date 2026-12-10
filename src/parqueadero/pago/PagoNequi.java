package parqueadero.pago;

public class PagoNequi implements MedioPago {

    private int consecutivo = 1000;
    private double totalRecaudado = 0;

    @Override
    public String getCodigo() {
        return "NEQUI";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Nequi";
    }

    @Override
    public ResultadoPago procesar(double montoBase) {
        consecutivo++;
        String referencia = "NEQUI-" + consecutivo;
        totalRecaudado += montoBase;
        return new ResultadoPago(montoBase, referencia);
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
