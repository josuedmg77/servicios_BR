package vic.infraestructura;

import vic.dominio.Pago;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

public class PagoRepositorioJSON implements PagoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public PagoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Pago> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Pago> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                String codigo = campos.get("codigo").getAsString();
                String codigoCliente = campos.get("codigoCliente").getAsString();
                String codigoServicio = campos.get("codigoServicio").getAsString();
                String codigoMetodoPago = campos.get("codigoMetodoPago").getAsString();
                double monto = campos.get("monto").getAsDouble();
                String fecha = campos.get("fecha").getAsString();
                String estado = campos.get("estado").getAsString();

                Pago pago = new Pago(codigo, codigoCliente, codigoServicio, codigoMetodoPago, monto, fecha, estado);
                lista.add(pago);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
