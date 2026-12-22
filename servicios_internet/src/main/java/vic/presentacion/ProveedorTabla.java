package vic.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Proveedor;

public class ProveedorTabla {
    // Atributos
    private JScrollPane panel;

    // Constructor
    public ProveedorTabla(List<Proveedor> lista) {
        // Configurar la tabla
        String[] columnas = {"Código", "Nombre", "Teléfono", "Ciudad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            // Las celdas son solo de lectura: no se pueden editar
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Proveedor proveedor : lista) {
            Object[] fila = {
                proveedor.getCodigo(),
                proveedor.getNombre(),
                proveedor.getTelefono(),
                proveedor.getCiudad()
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
