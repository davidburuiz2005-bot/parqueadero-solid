package parqueadero.impresion;

import java.util.Locale;

public final class FormateadorMoneda {

    private FormateadorMoneda() {
    }

    public static String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
