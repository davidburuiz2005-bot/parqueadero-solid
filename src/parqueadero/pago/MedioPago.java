package parqueadero.pago;

public interface MedioPago {

    String getCodigo();

    String getEtiquetaCierre();

    ResultadoPago procesar(double montoBase);

    double getTotalRecaudado();

    void reiniciarTotal();
}
