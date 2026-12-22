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

        // Formulario a la izquierda, pegado arriba
        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(formulario, BorderLayout.NORTH);

        JPanel contenido = new JPanel(new BorderLayout());
        contenido.add(izquierda, BorderLayout.WEST);
        contenido.add(tabla, BorderLayout.CENTER);

        pestanas.addTab(titulo, contenido);
        ControladorCRUD.conectar(titulo, formulario, tabla);
    }

    // Se ejecuta una sola vez: crea la ventana con su barra de pestañas
    private static void crearVentana() {
        ventana = new JFrame("Servicios de Pagos");
        ventana.setSize(1000, 600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        pestanas = new JTabbedPane();
        ventana.add(pestanas, BorderLayout.CENTER);

        ventana.setVisible(true);
    }
}
