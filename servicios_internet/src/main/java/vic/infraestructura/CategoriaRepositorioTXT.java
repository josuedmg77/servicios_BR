package vic.infraestructura;

import vic.dominio.Categoria;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

public class CategoriaRepositorioTXT implements CategoriaRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public CategoriaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Categoria> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Categoria> lista = new ArrayList<>();
            for (String fila : datos) {
                if (fila.isBlank()) {
                    continue; // se ignoran las lineas vacias
                }
                String[] campos = fila.split(";");
                String codigo = campos[0].trim();
                String nombre = campos[1].trim();
                String descripcion = campos[2].trim();

                Categoria categoria = new Categoria(codigo, nombre, descripcion);
                lista.add(categoria);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
