package vic.infraestructura;

import vic.dominio.Cliente;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

public class ClienteRepositorioTXT implements ClienteRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Cliente> lista = new ArrayList<>();
            for (String fila : datos) {
                if (fila.isBlank()) {
                    continue; // se ignoran las lineas vacias
                }
                String[] campos = fila.split(";");
                String cedula = campos[0].trim();
                String nombre = campos[1].trim();
                String apellido = campos[2].trim();
                String telefono = campos[3].trim();
                String correo = campos[4].trim();

                Cliente cliente = new Cliente(cedula, nombre, apellido, telefono, correo);
                lista.add(cliente);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
