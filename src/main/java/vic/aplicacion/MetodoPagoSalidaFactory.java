package vic.aplicacion;

import vic.presentacion.MetodoPagoConsola;
import vic.presentacion.MetodoPagoSalida;
import vic.presentacion.MetodoPagoVentana;

public class MetodoPagoSalidaFactory {

    // VENTANA agrega la pestaña a la ventana principal. Cualquier otro tipo
    // (CONSOLA o HTML) usa la consola, porque estas entidades no tienen salida HTML
    public static MetodoPagoSalida get(String tipo) {
        switch (tipo.trim().toUpperCase()) {
            case "VENTANA" -> { return new MetodoPagoVentana("Métodos de pago"); }
            default -> { return new MetodoPagoConsola(); }
        }
    }
}
