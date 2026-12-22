package vic.presentacion;

import java.util.List;
import javax.swing.SwingUtilities;
import vic.dominio.Categoria;

public class CategoriaVentana implements CategoriaSalida {
    // Atributos
    private String titulo;

    // Constructor
    public CategoriaVentana(String titulo) {
        this.titulo = titulo;
    }

    // Métodos
    @Override
    public void show(List<Categoria> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Categoria> lista) {
        // Cada entidad agrega su pestaña a la ventana principal
        CategoriaFormulario formulario = new CategoriaFormulario();
        CategoriaTabla tabla = new CategoriaTabla(lista);
        VentanaPrincipal.agregarPestana(titulo, formulario.getPanel(), tabla.getPane());
    }
}
