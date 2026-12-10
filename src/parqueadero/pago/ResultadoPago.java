package parqueadero.pago;

public class ResultadoPago {

    private final double valorFinal;
    private final String referencia;

    public ResultadoPago(double valorFinal, String referencia) {
        this.valorFinal = valorFinal;
        this.referencia = referencia;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public String getReferencia() {
        return referencia;
    }
}
