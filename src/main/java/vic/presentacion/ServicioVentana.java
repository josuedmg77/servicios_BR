package vic.presentacion;

import java.util.List;
import javax.swing.SwingUtilities;
import vic.dominio.Servicio;

public class ServicioVentana implements ServicioSalida {
    // Atributos
    private String titulo;

    // Constructor
    public ServicioVentana(String titulo) {
        this.titulo = titulo;
    }

    // Métodos
    @Override
    public void show(List<Servicio> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Servicio> lista) {
        // Cada entidad agrega su pestaña a la ventana principal
        ServicioFormulario formulario = new ServicioFormulario();
        ServicioTabla tabla = new ServicioTabla(lista);
        VentanaPrincipal.agregarPestana(titulo, formulario.getPanel(), tabla.getPane());
    }
}
