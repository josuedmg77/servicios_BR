package vic;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import vic.dominio.Servicio;
import vic.presentacion.ServicioHTML;

public class ServicioSalidaTest {

    @Test
    public void generaHTMLConLaTablaDeServicios(@TempDir Path dir) throws Exception {
        Path plantilla = dir.resolve("plantilla.txt");
        Path salida = dir.resolve("lista.html");
        Files.writeString(plantilla, "<html><body></ListaServicios></body></html>");

        List<Servicio> lista = List.of(
            new Servicio("REC01", "Recarga de saldo", "CLARO"),
            new Servicio("AGU01", "Pago de agua potable", "EMPRESA DE AGUA"));

        new ServicioHTML(salida.toString(), plantilla.toString()).show(lista);

        String html = Files.readString(salida);
        assertTrue(html.contains("<td>REC01</td>"));
        assertTrue(html.contains("<td>Pago de agua potable</td>"));
        assertTrue(html.contains("<td>EMPRESA DE AGUA</td>"));
        assertTrue(!html.contains("</ListaServicios>"));
    }
}
