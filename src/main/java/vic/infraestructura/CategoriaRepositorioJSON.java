package vic.infraestructura;

import vic.dominio.Categoria;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

public class CategoriaRepositorioJSON implements CategoriaRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public CategoriaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Categoria> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Categoria> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String descripcion = campos.get("descripcion").getAsString();

                Categoria categoria = new Categoria(codigo, nombre, descripcion);
                lista.add(categoria);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
