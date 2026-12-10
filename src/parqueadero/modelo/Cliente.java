package parqueadero.modelo;

import parqueadero.impresion.FormateadorMoneda;

public class Cliente {

    private final String nombre;
    private final String correo;
    private final boolean estudiante;
    private double totalPagado;

    public Cliente(String nombre, String correo, boolean estudiante) {
        this.nombre = nombre;
        this.correo = correo;
        this.estudiante = estudiante;
    }

    public double calcularValorAPagar(double valorBase) {
        if (estudiante) {
            return valorBase - (valorBase * 0.10);
        }
        return valorBase;
    }

    public void pagar(double valor) {
        totalPagado = totalPagado + valor;
    }

    public String formatearValorTiquete(double valorFinal) {
        return FormateadorMoneda.formatear(valorFinal);
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean isEstudiante() {
        return estudiante;
    }

    public double getTotalPagado() {
        return totalPagado;
    }
}
