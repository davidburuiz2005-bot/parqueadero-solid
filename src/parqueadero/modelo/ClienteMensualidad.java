package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public double calcularValorAPagar(double valorBase) {
        return 0;
    }

    @Override
    public void pagar(double valor) {
        // Los clientes con mensualidad no realizan pagos por evento
    }

    @Override
    public String formatearValorTiquete(double valorFinal) {
        return "Mensualidad";
    }
}

