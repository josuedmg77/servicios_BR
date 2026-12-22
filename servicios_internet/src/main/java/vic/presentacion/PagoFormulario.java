package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PagoFormulario {
    // Atributos
    private JPanel panelPrincipal;
    private JTextField txtCodigo, txtCodigoCliente, txtCodigoServicio, txtCodigoMetodoPago, txtMonto, txtFecha, txtEstado;
    private JButton btnConsultar, btnGrabar, btnBorrar;

    // Constructor
    public PagoFormulario() {
        // 1. Etiquetas y campos en GridLayout (7 filas, 2 columnas)
        JPanel panelCampos = new JPanel(new GridLayout(7, 2, 5, 5));
        panelCampos.add(new JLabel("Código:"));
        txtCodigo = new JTextField(10);
        panelCampos.add(txtCodigo);

        panelCampos.add(new JLabel("Cliente:"));
        txtCodigoCliente = new JTextField(10);
        panelCampos.add(txtCodigoCliente);

        panelCampos.add(new JLabel("Servicio:"));
        txtCodigoServicio = new JTextField(10);
        panelCampos.add(txtCodigoServicio);

        panelCampos.add(new JLabel("Método de pago:"));
        txtCodigoMetodoPago = new JTextField(10);
        panelCampos.add(txtCodigoMetodoPago);

        panelCampos.add(new JLabel("Monto:"));
        txtMonto = new JTextField(10);
        panelCampos.add(txtMonto);

        panelCampos.add(new JLabel("Fecha:"));
        txtFecha = new JTextField(10);
        panelCampos.add(txtFecha);

        panelCampos.add(new JLabel("Estado:"));
        txtEstado = new JTextField(10);
        panelCampos.add(txtEstado);

        // 2. Botones
        JPanel panelBotones = new JPanel();
        btnConsultar = new JButton("Consultar");
        btnGrabar = new JButton("Grabar");
        btnBorrar = new JButton("Borrar");
        panelBotones.add(btnConsultar);
        panelBotones.add(btnGrabar);
        panelBotones.add(btnBorrar);

        // 3. Panel contenedor del formulario
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(panelCampos, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
    }

    // Método igual al de PagoTabla para entregar el panel
    public JPanel getPanel() {
        return panelPrincipal;
    }
}
