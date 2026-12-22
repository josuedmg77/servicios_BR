package vic.aplicacion;

import vic.presentacion.PagoConsola;
import vic.presentacion.PagoSalida;
import vic.presentacion.PagoVentana;

public class PagoSalidaFactory {

    // VENTANA agrega la pestaña a la ventana principal. Cualquier otro tipo
    // (CONSOLA o HTML) usa la consola, porque estas entidades no tienen salida HTML
    public static PagoSalida get(String tipo) {
        switch (tipo.trim().toUpperCase()) {
            case "VENTANA" -> { return new PagoVentana("Pagos"); }
            default -> { return new PagoConsola(); }
        }
    }
}
