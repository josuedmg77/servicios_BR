package vic.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Categoria;

public class CategoriaTabla {
    // Atributos
    private JScrollPane panel;

    // Constructor
    public CategoriaTabla(List<Categoria> lista) {
        // Configurar la tabla
        String[] columnas = {"Código", "Nombre", "Descripción"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            // Las celdas son solo de lectura: no se pueden editar
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Categoria categoria : lista) {
            Object[] fila = {
                categoria.getCodigo(),
                categoria.getNombre(),
                categoria.getDescripcion()
            };
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPane() {
        return panel;
    }
}
