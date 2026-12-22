package vic.presentacion;

import java.util.List;
import javax.swing.SwingUtilities;
import vic.dominio.Cliente;

public class ClienteVentana implements ClienteSalida {
    // Atributos
    private String titulo;

    // Constructor
    public ClienteVentana(String titulo) {
        this.titulo = titulo;
    }

    // Métodos
    @Override
    public void show(List<Cliente> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Cliente> lista) {
        // Cada entidad agrega su pestaña a la ventana principal
        ClienteFormulario formulario = new ClienteFormulario();
        ClienteTabla tabla = new ClienteTabla(lista);
        VentanaPrincipal.agregarPestana(titulo, formulario.getPanel(), tabla.getPane());
    }
}
