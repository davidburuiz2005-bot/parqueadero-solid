package parqueadero.roles;

public class Administrador implements OperacionesAdministracion {

    private final String nombre;
    private final OperacionesAdministracion operacionesAdministracion;

    public Administrador(String nombre, OperacionesAdministracion operacionesAdministracion) {
        this.nombre = nombre;
        this.operacionesAdministracion = operacionesAdministracion;
    }

    @Override
    public void cerrarCaja() {
        operacionesAdministracion.cerrarCaja();
    }

    @Override
    public void generarReporteMensual() {
        operacionesAdministracion.generarReporteMensual();
    }

    @Override
    public void enviarCorreoPromocional(String mensaje) {
        operacionesAdministracion.enviarCorreoPromocional(mensaje);
    }

    public String getNombre() {
        return nombre;
    }
}
