package vic.aplicacion;

import vic.presentacion.ClienteConsola;
import vic.presentacion.ClienteSalida;
import vic.presentacion.ClienteVentana;

public class ClienteSalidaFactory {

    // VENTANA agrega la pestaña a la ventana principal. Cualquier otro tipo
    // (CONSOLA o HTML) usa la consola, porque estas entidades no tienen salida HTML
    public static ClienteSalida get(String tipo) {
        switch (tipo.trim().toUpperCase()) {
            case "VENTANA" -> { return new ClienteVentana("Clientes"); }
            default -> { return new ClienteConsola(); }
        }
    }
}
