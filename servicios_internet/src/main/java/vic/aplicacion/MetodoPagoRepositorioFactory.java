package vic.aplicacion;

import vic.infraestructura.MetodoPagoRepositorio;
import vic.infraestructura.MetodoPagoRepositorioTXT;
import vic.infraestructura.MetodoPagoRepositorioJSON;

import vic.dominio.Configuracion;
import vic.infraestructura.MetodoPagoRepositorioDB;

public class MetodoPagoRepositorioFactory {

    public static MetodoPagoRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new MetodoPagoRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new MetodoPagoRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }

    public static MetodoPagoRepositorio get(Configuracion config, String nombreArchivo) {
        if (config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
            return new MetodoPagoRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password());
        }
        return get(config.getTipoArchivo(), nombreArchivo);
    }
}
