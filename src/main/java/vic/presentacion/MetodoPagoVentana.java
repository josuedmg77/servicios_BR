package vic.presentacion;

import java.util.List;
import javax.swing.SwingUtilities;
import vic.dominio.MetodoPago;

public class MetodoPagoVentana implements MetodoPagoSalida {
    // Atributos
    private String titulo;

    // Constructor
    public MetodoPagoVentana(String titulo) {
        this.titulo = titulo;
    }

    // Métodos
    @Override
    public void show(List<MetodoPago> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<MetodoPago> lista) {
        // Cada entidad agrega su pestaña a la ventana principal
        MetodoPagoFormulario formulario = new MetodoPagoFormulario();
        MetodoPagoTabla tabla = new MetodoPagoTabla(lista);
        VentanaPrincipal.agregarPestana(titulo, formulario.getPanel(), tabla.getPane());
    }
}
