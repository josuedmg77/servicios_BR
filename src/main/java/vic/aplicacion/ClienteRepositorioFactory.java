package vic.aplicacion;

import vic.infraestructura.ClienteRepositorio;
import vic.infraestructura.ClienteRepositorioTXT;
import vic.infraestructura.ClienteRepositorioJSON;

import vic.dominio.Configuracion;
import vic.infraestructura.ClienteRepositorioDB;

public class ClienteRepositorioFactory {

    public static ClienteRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new ClienteRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new ClienteRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }

    public static ClienteRepositorio get(Configuracion config, String nombreArchivo) {
        if (config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
            return new ClienteRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password());
        }
        return get(config.getTipoArchivo(), nombreArchivo);
    }
}
