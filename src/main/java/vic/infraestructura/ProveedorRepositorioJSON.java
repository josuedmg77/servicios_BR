package vic.infraestructura;

import vic.dominio.Proveedor;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

public class ProveedorRepositorioJSON implements ProveedorRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ProveedorRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Proveedor> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Proveedor> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String telefono = campos.get("telefono").getAsString();
                String ciudad = campos.get("ciudad").getAsString();

                Proveedor proveedor = new Proveedor(codigo, nombre, telefono, ciudad);
                lista.add(proveedor);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
