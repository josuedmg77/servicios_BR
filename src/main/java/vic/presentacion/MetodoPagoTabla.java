package vic.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import vic.dominio.MetodoPago;

public class MetodoPagoTabla {
    // Atributos
    private JScrollPane panel;

    // Constructor
    public MetodoPagoTabla(List<MetodoPago> lista) {
        // Configurar la tabla
        String[] columnas = {"Código", "Nombre", "Descripción"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            // Las celdas son solo de lectura: no se pueden editar
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (MetodoPago metodoPago : lista) {
            Object[] fila = {
                metodoPago.getCodigo(),
                metodoPago.getNombre(),
                metodoPago.getDescripcion()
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
