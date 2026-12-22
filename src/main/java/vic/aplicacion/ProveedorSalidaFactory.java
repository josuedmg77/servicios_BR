package vic.aplicacion;

import vic.presentacion.ProveedorConsola;
import vic.presentacion.ProveedorSalida;
import vic.presentacion.ProveedorVentana;

public class ProveedorSalidaFactory {

    // VENTANA agrega la pestaña a la ventana principal. Cualquier otro tipo
    // (CONSOLA o HTML) usa la consola, porque estas entidades no tienen salida HTML
    public static ProveedorSalida get(String tipo) {
        switch (tipo.trim().toUpperCase()) {
            case "VENTANA" -> { return new ProveedorVentana("Proveedores"); }
            default -> { return new ProveedorConsola(); }
        }
    }
}
