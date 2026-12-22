package vic.aplicacion;

import vic.infraestructura.ServicioRepositorio;
import vic.infraestructura.ServicioRepositorioTXT;
import vic.infraestructura.ServicioRepositorioJSON;

import vic.dominio.Configuracion;
import vic.infraestructura.ServicioRepositorioDB;

public class ServicioRepositorioFactory {

    public static ServicioRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new ServicioRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new ServicioRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }

    public static ServicioRepositorio get(Configuracion config, String nombreArchivo) {
        if (config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
            return new ServicioRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password());
        }
        return get(config.getTipoArchivo(), nombreArchivo);
    }
}
