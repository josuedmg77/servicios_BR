package vic.infraestructura;

import vic.dominio.Pago;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

public class PagoRepositorioTXT implements PagoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public PagoRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Pago> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Pago> lista = new ArrayList<>();
            for (String fila : datos) {
                if (fila.isBlank()) {
                    continue; // se ignoran las lineas vacias
                }
                String[] campos = fila.split(";");
                String codigo = campos[0].trim();
                String codigoCliente = campos[1].trim();
                String codigoServicio = campos[2].trim();
                String codigoMetodoPago = campos[3].trim();
                double monto = Double.parseDouble(campos[4].trim());
                String fecha = campos[5].trim();
                String estado = campos[6].trim();

                Pago pago = new Pago(codigo, codigoCliente, codigoServicio, codigoMetodoPago, monto, fecha, estado);
                lista.add(pago);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
