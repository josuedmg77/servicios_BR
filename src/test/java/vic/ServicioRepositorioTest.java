package vic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import vic.aplicacion.ServicioRepositorioFactory;
import vic.dominio.Servicio;
import vic.infraestructura.ServicioRepositorio;

public class ServicioRepositorioTest {

    @Test
    public void leeServiciosDesdeTXT(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("datos.txt");
        Files.writeString(archivo,
            "REC01;Recarga de saldo;CLARO;1;0.10\n" +
            "\n" +
            "LUZ01;Pago de luz electrica;EMPRESA ELECTRICA;5;0.30\n");

        ServicioRepositorio repo = ServicioRepositorioFactory.get("TXT", archivo.toString());
        List<Servicio> lista = repo.getAll();

        assertEquals(2, lista.size());
        assertEquals("REC01", lista.get(0).getCodigo());
        assertEquals("Recarga de saldo", lista.get(0).getNombre());
        assertEquals("CLARO", lista.get(0).getProveedor());
        assertEquals("LUZ01", lista.get(1).getCodigo());
    }

    @Test
    public void leeServiciosDesdeJSON(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("datos.json");
        Files.writeString(archivo,
            "[{\"codigo\":\"INT01\",\"nombre\":\"Pago de internet\",\"proveedor\":\"CLARO\"}]");

        ServicioRepositorio repo = ServicioRepositorioFactory.get("JSON", archivo.toString());
        List<Servicio> lista = repo.getAll();

        assertEquals(1, lista.size());
        assertEquals("INT01", lista.get(0).getCodigo());
        assertEquals("Pago de internet", lista.get(0).getNombre());
        assertEquals("CLARO", lista.get(0).getProveedor());
    }

    @Test
    public void tipoDeArchivoInvalidoLanzaError() {
        assertThrows(RuntimeException.class,
            () -> ServicioRepositorioFactory.get("XML", "datos.xml"));
    }
}
