package parqueadero.pago;

public class PagoDaviplata implements MedioPago {

    private int consecutivo = 2000;
    private double totalRecaudado = 0;

    @Override
    public String getCodigo() {
        return "DAVIPLATA";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Daviplata";
    }

    @Override
    public ResultadoPago procesar(double montoBase) {
        consecutivo++;
        String referencia = "DAVIPLATA-" + consecutivo;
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
