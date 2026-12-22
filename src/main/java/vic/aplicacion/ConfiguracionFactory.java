
package vic.aplicacion;

import vic.dominio.Configuracion;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

import com.google.gson.*;

public class ConfiguracionFactory {

    public static Configuracion get() throws IOException {

        String contenido = Files.readString(Path.of("config.json"));

        JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

        if (datos.isEmpty()) {
            throw new IllegalStateException("config.json está vacío");
        }

        JsonObject campos = datos.get(0).getAsJsonObject();

        Configuracion config = new Configuracion(
            campos.get("tipoArchivo").getAsString(),
            campos.get("nombreArchivo").getAsString(),
            campos.get("tipoSalida").getAsString(),
            campos.get("nombreArchivoHTML").getAsString(),
            campos.get("nombrePlantillaHTML").getAsString(),
            campos.get("DB_Database").getAsString(),
            campos.get("DB_User").getAsString(),
            campos.get("DB_Password").getAsString()
        );

        return config;
    }
}
