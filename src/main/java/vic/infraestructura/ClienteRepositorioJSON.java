package vic.infraestructura;

import vic.dominio.Cliente;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

public class ClienteRepositorioJSON implements ClienteRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Cliente> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                String cedula = campos.get("cedula").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String apellido = campos.get("apellido").getAsString();
                String telefono = campos.get("telefono").getAsString();
                String correo = campos.get("correo").getAsString();

                Cliente cliente = new Cliente(cedula, nombre, apellido, telefono, correo);
                lista.add(cliente);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
