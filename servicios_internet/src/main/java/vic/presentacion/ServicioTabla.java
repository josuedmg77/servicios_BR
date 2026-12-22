package vic.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Servicio;

public class ServicioTabla {
    // Atributos
    private JScrollPane panel;

    // Constructor
    public ServicioTabla(List<Servicio> lista) {
        // Configurar la tabla
        String[] columnas = {"Codigo", "Servicio", "Proveedor"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            // Las celdas son solo de lectura: no se pueden editar
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Servicio servicio : lista) {
            Object[] fila = {
                servicio.getCodigo(),
                servicio.getNombre(),
                servicio.getProveedor()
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
