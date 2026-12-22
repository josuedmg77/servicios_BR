package vic.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Pago;

public class PagoTabla {
    // Atributos
    private JScrollPane panel;

    // Constructor
    public PagoTabla(List<Pago> lista) {
        // Configurar la tabla
        String[] columnas = {"Código", "Cliente", "Servicio", "Método de pago", "Monto", "Fecha", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            // Las celdas son solo de lectura: no se pueden editar
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Pago pago : lista) {
            Object[] fila = {
                pago.getCodigo(),
                pago.getCodigoCliente(),
                pago.getCodigoServicio(),
                pago.getCodigoMetodoPago(),
                pago.getMonto(),
                pago.getFecha(),
                pago.getEstado()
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
