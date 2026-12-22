package vic.aplicacion;

import vic.infraestructura.PagoRepositorio;
import vic.infraestructura.PagoRepositorioTXT;
import vic.infraestructura.PagoRepositorioJSON;

import vic.dominio.Configuracion;
import vic.infraestructura.PagoRepositorioDB;

public class PagoRepositorioFactory {

    public static PagoRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new PagoRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new PagoRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }

    public static PagoRepositorio get(Configuracion config, String nombreArchivo) {
        if (config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
            return new PagoRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password());
        }
        return get(config.getTipoArchivo(), nombreArchivo);
    }
}
