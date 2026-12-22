package vic.presentacion;

import vic.dominio.Servicio;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class ServicioHTML implements ServicioSalida {

    // Atributos
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;

    // Constructor
    public ServicioHTML(String nombreArchivoHTML, String nombrePlantillaHTML) {
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
    }

    // Métodos
    @Override
    public void show(List<Servicio> lista) {
        // El estilo (colores, bordes, filas) vive en la plantilla HTML
        StringBuilder tabla = new StringBuilder("<table>");
        tabla.append("<thead><tr><th>Código</th><th>Servicio</th><th>Proveedor</th></tr></thead>");
        tabla.append("<tbody>");
        for (Servicio servicio : lista) {
            tabla.append("<tr>");
            tabla.append("<td>").append(escapar(servicio.getCodigo())).append("</td>");
            tabla.append("<td>").append(escapar(servicio.getNombre())).append("</td>");
            tabla.append("<td>").append(escapar(servicio.getProveedor())).append("</td>");
            tabla.append("</tr>");
        }
        tabla.append("</tbody>");
        tabla.append("</table>");

        try {
            String plantilla = Files.readString(Path.of(nombrePlantillaHTML), StandardCharsets.UTF_8);
            plantilla = plantilla.replace("</ListaServicios>", tabla.toString());
            Files.writeString(Path.of(nombreArchivoHTML), plantilla, StandardCharsets.UTF_8);
            System.out.println("Archivo generado: " + nombreArchivoHTML);
        } catch (Exception e) {
            String mensaje = "Error al generar archivo de salida HTML";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Evita que caracteres como < o & rompan el HTML
    private String escapar(String texto) {
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;");
    }
}
