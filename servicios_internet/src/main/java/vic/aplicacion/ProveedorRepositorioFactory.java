package vic.aplicacion;

import vic.infraestructura.ProveedorRepositorio;
import vic.infraestructura.ProveedorRepositorioTXT;
import vic.infraestructura.ProveedorRepositorioJSON;

import vic.dominio.Configuracion;
import vic.infraestructura.ProveedorRepositorioDB;

public class ProveedorRepositorioFactory {

    public static ProveedorRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new ProveedorRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new ProveedorRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }

    public static ProveedorRepositorio get(Configuracion config, String nombreArchivo) {
        if (config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
            return new ProveedorRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password());
        }
        return get(config.getTipoArchivo(), nombreArchivo);
    }
}
