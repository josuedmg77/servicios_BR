package vic.presentacion;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;

public class VentanaPrincipal {
    // Atributos
    // Hay una sola ventana para todas las entidades: cada entidad agrega su pestaña
    private static JFrame ventana;
    private static JTabbedPane pestanas;

    // Métodos
    // Agrega una pestaña con el formulario a la izquierda y la tabla en el centro
    public static void agregarPestana(String titulo, JPanel formulario, JScrollPane tabla) {
        if (ventana == null) {
            crearVentana();
        }

        pestanas.addTab(titulo, new JPanel(new BorderLayout()));
        ControladorCRUD.conectar(titulo, formulario, tabla);
        // El diseño se aplica después, para incluir el botón Actualizar
        pestanas.setComponentAt(pestanas.getTabCount() - 1, Tema.decorar(titulo, formulario, tabla));
    }

    // Se ejecuta una sola vez: crea la ventana con su barra de pestañas
    private static void crearVentana() {
        ventana = new JFrame("Servicios de Pagos");
        ventana.setSize(1150, 700);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        pestanas = new JTabbedPane();
        pestanas.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        pestanas.setBackground(Tema.FONDO);
        pestanas.setForeground(Tema.AZUL);
        ventana.add(Tema.banner(), BorderLayout.NORTH);
        ventana.add(pestanas, BorderLayout.CENTER);
        Cobrar.agregar(pestanas);

        ventana.setVisible(true);
    }
}
