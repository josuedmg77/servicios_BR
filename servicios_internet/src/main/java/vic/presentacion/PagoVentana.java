package vic.presentacion;

import java.util.List;
import javax.swing.SwingUtilities;
import vic.dominio.Pago;

public class PagoVentana implements PagoSalida {
    // Atributos
    private String titulo;

    // Constructor
    public PagoVentana(String titulo) {
        this.titulo = titulo;
    }

    // Métodos
    @Override
    public void show(List<Pago> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Pago> lista) {
        // Cada entidad agrega su pestaña a la ventana principal
        PagoFormulario formulario = new PagoFormulario();
        PagoTabla tabla = new PagoTabla(lista);
        VentanaPrincipal.agregarPestana(titulo, formulario.getPanel(), tabla.getPane());
    }
}
