package vic.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Cliente;

public class ClienteTabla {
    // Atributos
    private JScrollPane panel;

    // Constructor
    public ClienteTabla(List<Cliente> lista) {
        // Configurar la tabla
        String[] columnas = {"Cédula", "Nombre", "Apellido", "Teléfono", "Correo"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            // Las celdas son solo de lectura: no se pueden editar
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Cliente cliente : lista) {
            Object[] fila = {
                cliente.getCedula(),
                cliente.getNombre(),
                cliente.getApellido(),
                cliente.getTelefono(),
                cliente.getCorreo()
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
