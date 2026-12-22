package vic.presentacion;

import java.util.List;
import javax.swing.SwingUtilities;
import vic.dominio.Proveedor;

public class ProveedorVentana implements ProveedorSalida {
    // Atributos
    private String titulo;

    // Constructor
    public ProveedorVentana(String titulo) {
        this.titulo = titulo;
    }

    // Métodos
    @Override
    public void show(List<Proveedor> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Proveedor> lista) {
        // Cada entidad agrega su pestaña a la ventana principal
        ProveedorFormulario formulario = new ProveedorFormulario();
        ProveedorTabla tabla = new ProveedorTabla(lista);
        VentanaPrincipal.agregarPestana(titulo, formulario.getPanel(), tabla.getPane());
    }
}
