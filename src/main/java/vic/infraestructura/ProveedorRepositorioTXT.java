package vic.infraestructura;

import vic.dominio.Proveedor;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

public class ProveedorRepositorioTXT implements ProveedorRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ProveedorRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Proveedor> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Proveedor> lista = new ArrayList<>();
            for (String fila : datos) {
                if (fila.isBlank()) {
                    continue; // se ignoran las lineas vacias
                }
                String[] campos = fila.split(";");
                String codigo = campos[0].trim();
                String nombre = campos[1].trim();
                String telefono = campos[2].trim();
                String ciudad = campos[3].trim();

                Proveedor proveedor = new Proveedor(codigo, nombre, telefono, ciudad);
                lista.add(proveedor);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
