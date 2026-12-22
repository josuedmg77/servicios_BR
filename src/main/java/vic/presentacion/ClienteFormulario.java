package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ClienteFormulario {
    // Atributos
    private JPanel panelPrincipal;
    private JTextField txtCedula, txtNombre, txtApellido, txtTelefono, txtCorreo;
    private JButton btnConsultar, btnGrabar, btnBorrar;

    // Constructor
    public ClienteFormulario() {
        // 1. Etiquetas y campos en GridLayout (5 filas, 2 columnas)
        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 5, 5));
        panelCampos.add(new JLabel("Cédula:"));
        txtCedula = new JTextField(10);
        panelCampos.add(txtCedula);

        panelCampos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(10);
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Apellido:"));
        txtApellido = new JTextField(10);
        panelCampos.add(txtApellido);

        panelCampos.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField(10);
        panelCampos.add(txtTelefono);

        panelCampos.add(new JLabel("Correo:"));
        txtCorreo = new JTextField(10);
        panelCampos.add(txtCorreo);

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

    // Método igual al de ClienteTabla para entregar el panel
    public JPanel getPanel() {
        return panelPrincipal;
    }
}
