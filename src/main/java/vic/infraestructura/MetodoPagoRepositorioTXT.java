package vic.infraestructura;

import vic.dominio.MetodoPago;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

public class MetodoPagoRepositorioTXT implements MetodoPagoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public MetodoPagoRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<MetodoPago> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<MetodoPago> lista = new ArrayList<>();
            for (String fila : datos) {
                if (fila.isBlank()) {
                    continue; // se ignoran las lineas vacias
                }
                String[] campos = fila.split(";");
                String codigo = campos[0].trim();
                String nombre = campos[1].trim();
                String descripcion = campos[2].trim();

                MetodoPago metodoPago = new MetodoPago(codigo, nombre, descripcion);
                lista.add(metodoPago);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
