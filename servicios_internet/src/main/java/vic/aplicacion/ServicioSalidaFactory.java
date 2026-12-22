package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.presentacion.ServicioSalida;
import vic.presentacion.ServicioConsola;
import vic.presentacion.ServicioHTML;
import vic.presentacion.ServicioVentana;

public class ServicioSalidaFactory {

    public static ServicioSalida get(Configuracion config) {
        String tipo = config.getTipoSalida().trim().toUpperCase();
        return switch (tipo) {
            case "CONSOLA" -> new ServicioConsola();
            case "HTML" -> new ServicioHTML(config.getNombreArchivoHTML(),
                                            config.getNombrePlantillaHTML());
            case "VENTANA" -> new ServicioVentana("Servicios");
            default -> throw new RuntimeException("Tipo de salida no valido: " + config.getTipoSalida());
        };
    }
}
