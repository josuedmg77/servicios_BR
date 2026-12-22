package vic.infraestructura;

import vic.dominio.MetodoPago;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

public class MetodoPagoRepositorioJSON implements MetodoPagoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public MetodoPagoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<MetodoPago> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<MetodoPago> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String descripcion = campos.get("descripcion").getAsString();

                MetodoPago metodoPago = new MetodoPago(codigo, nombre, descripcion);
                lista.add(metodoPago);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
