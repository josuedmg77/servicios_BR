package vic.presentacion;

import java.awt.Component;
import java.awt.Container;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import vic.aplicacion.ConfiguracionFactory;
import vic.dominio.Configuracion;
import vic.infraestructura.CrudDB;

// Da funcionamiento a los botones del formulario de cada pestaña
public class ControladorCRUD {
    private static final Map<String, String> TABLAS = Map.of(
            "Servicios", "servicios", "Proveedores", "proveedores",
            "Categorías", "categorias", "Clientes", "clientes",
            "Métodos de pago", "metodos_pago", "Pagos", "pagos");

    private interface Accion {
        void ejecutar() throws SQLException;
    }

    private final List<JTextField> campos = new ArrayList<>();
    private final List<JButton> botones = new ArrayList<>();
    private JPanel formulario;
    private JTable tabla;
    private CrudDB crud;

    public static void conectar(String titulo, JPanel formulario, JScrollPane panelTabla) {
        try {
            Configuracion config = ConfiguracionFactory.get();
            if (!config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
                return;
            }
            ControladorCRUD c = new ControladorCRUD();
            c.formulario = formulario;
            c.tabla = (JTable) panelTabla.getViewport().getView();
            c.crud = new CrudDB(config, TABLAS.get(titulo));
            c.buscarComponentes(formulario);
            c.programar();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(formulario, "No se pudo conectar: " + e.getMessage());
        }
    }

    private void buscarComponentes(Container panel) {
        for (Component c : panel.getComponents()) {
            if (c instanceof JTextField campo) {
                campos.add(campo);
            } else if (c instanceof JButton boton) {
                botones.add(boton);
            } else if (c instanceof Container hijo) {
                buscarComponentes(hijo);
            }
        }
    }

    private void programar() {
        JButton actualizar = new JButton("Actualizar");
        Container panelBotones = botones.get(0).getParent();
        panelBotones.setLayout(new java.awt.GridLayout(2, 2, 5, 5));
        panelBotones.add(actualizar, 2);
        formulario.revalidate();

        for (JButton boton : botones) {
            switch (boton.getText()) {
                case "Consultar" -> boton.addActionListener(e -> intentar(this::consultar));
                case "Grabar" -> boton.addActionListener(e -> intentar(this::grabar));
                case "Borrar" -> boton.addActionListener(e -> intentar(this::borrar));
                default -> { }
            }
        }
        actualizar.addActionListener(e -> intentar(this::actualizar));

        // Al hacer clic en una fila se llenan los campos
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                for (int i = 0; i < campos.size(); i++) {
                    campos.get(i).setText(String.valueOf(tabla.getValueAt(fila, i)));
                }
            }
        });
    }

    private void consultar() throws SQLException {
        String clave = clave();
        for (String[] fila : crud.listar()) {
            if (fila[0].equalsIgnoreCase(clave)) {
                for (int i = 0; i < fila.length; i++) {
                    campos.get(i).setText(fila[i]);
                }
                return;
            }
        }
        avisar("No existe: " + clave);
    }

    private void grabar() throws SQLException {
        crud.grabar(valores());
        refrescar();
        avisar("Registro guardado");
    }

    private void actualizar() throws SQLException {
        if (crud.actualizar(valores())) {
            refrescar();
            avisar("Registro actualizado");
        } else {
            avisar("No existe ese registro. Use Grabar para crearlo.");
        }
    }

    private void borrar() throws SQLException {
        String clave = clave();
        int respuesta = JOptionPane.showConfirmDialog(formulario,
                "¿Borrar " + clave + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        if (crud.borrar(clave)) {
            refrescar();
            campos.forEach(c -> c.setText(""));
        } else {
            avisar("No existe: " + clave);
        }
    }

    private String clave() {
        String clave = campos.get(0).getText().trim();
        if (clave.isEmpty()) {
            throw new IllegalArgumentException("Escriba el código o la cédula");
        }
        return clave;
    }

    private List<String> valores() {
        List<String> valores = new ArrayList<>();
        for (JTextField campo : campos) {
            String texto = campo.getText().trim();
            if (texto.isEmpty()) {
                throw new IllegalArgumentException("Llene todos los campos");
            }
            valores.add(texto);
        }
        return valores;
    }

    private void refrescar() throws SQLException {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        crud.listar().forEach(modelo::addRow);
    }

    private void intentar(Accion accion) {
        try {
            accion.ejecutar();
        } catch (SQLIntegrityConstraintViolationException e) {
            avisar("No se puede: el registro está relacionado con otra tabla.\n" + e.getMessage());
        } catch (Exception e) {
            avisar(e.getMessage());
        }
    }

    private void avisar(String mensaje) {
        JOptionPane.showMessageDialog(formulario, mensaje);
    }
}
