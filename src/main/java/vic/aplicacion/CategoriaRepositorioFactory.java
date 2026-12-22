package vic.aplicacion;

import vic.infraestructura.CategoriaRepositorio;
import vic.infraestructura.CategoriaRepositorioTXT;
import vic.infraestructura.CategoriaRepositorioJSON;

import vic.dominio.Configuracion;
import vic.infraestructura.CategoriaRepositorioDB;

public class CategoriaRepositorioFactory {

    public static CategoriaRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new CategoriaRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new CategoriaRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }

    public static CategoriaRepositorio get(Configuracion config, String nombreArchivo) {
        if (config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
            return new CategoriaRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password());
        }
        return get(config.getTipoArchivo(), nombreArchivo);
    }
}
