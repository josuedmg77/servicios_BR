package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MetodoPagoFormulario {
    // Atributos
    private JPanel panelPrincipal;
    private JTextField txtCodigo, txtNombre, txtDescripcion;
    private JButton btnConsultar, btnGrabar, btnBorrar;

    // Constructor
    public MetodoPagoFormulario() {
        // 1. Etiquetas y campos en GridLayout (3 filas, 2 columnas)
        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 5, 5));
        panelCampos.add(new JLabel("Código:"));
        txtCodigo = new JTextField(10);
        panelCampos.add(txtCodigo);

        panelCampos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(10);
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Descripción:"));
        txtDescripcion = new JTextField(10);
        panelCampos.add(txtDescripcion);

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

    // Método igual al de MetodoPagoTabla para entregar el panel
    public JPanel getPanel() {
        return panelPrincipal;
    }
}
