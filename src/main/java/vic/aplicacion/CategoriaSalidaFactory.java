package vic.aplicacion;

import vic.presentacion.CategoriaConsola;
import vic.presentacion.CategoriaSalida;
import vic.presentacion.CategoriaVentana;

public class CategoriaSalidaFactory {

    // VENTANA agrega la pestaña a la ventana principal. Cualquier otro tipo
    // (CONSOLA o HTML) usa la consola, porque estas entidades no tienen salida HTML
    public static CategoriaSalida get(String tipo) {
        switch (tipo.trim().toUpperCase()) {
            case "VENTANA" -> { return new CategoriaVentana("Categorías"); }
            default -> { return new CategoriaConsola(); }
        }
    }
}
