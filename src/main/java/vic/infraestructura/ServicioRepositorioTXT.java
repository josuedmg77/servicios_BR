package vic.infraestructura;

import vic.dominio.Servicio;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

public class ServicioRepositorioTXT implements ServicioRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ServicioRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Servicio> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Servicio> lista = new ArrayList<>();
            for (String fila : datos) {
                if (fila.isBlank()) {
                    continue; // se ignoran las lineas vacias
                }
                String[] campos = fila.split(";");
                String codigo = campos[0].trim();
                String nombre = campos[1].trim();
                String proveedor = campos[2].trim();

                Servicio servicio = new Servicio(codigo, nombre, proveedor);
                lista.add(servicio);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
