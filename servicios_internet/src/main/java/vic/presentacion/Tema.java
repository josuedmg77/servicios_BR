package vic.presentacion;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.text.Normalizer;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;

// Solo diseño: colores, fuentes e imágenes. No cambia datos ni botones.
class Tema {
    static final Color AZUL = new Color(20, 50, 92);
    static final Color AMARILLO = new Color(242, 183, 5);
    static final Color FONDO = new Color(243, 245, 248);
    private static final Color TEXTO = new Color(28, 36, 48);
    private static final Color LINEA = new Color(214, 221, 232);
    private static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font NEGRITA = new Font("Segoe UI", Font.BOLD, 13);

    // Arma el contenido de una pestaña
    static JPanel decorar(String titulo, JPanel formulario, JScrollPane panelTabla) {
        JTable tabla = (JTable) panelTabla.getViewport().getView();
        estilizar(formulario);
        estilizarTabla(tabla, panelTabla);

        JPanel tarjeta = new JPanel(new BorderLayout(0, 14));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(LINEA, 1, true), new EmptyBorder(16, 16, 16, 16)));
        JLabel nombre = new JLabel("Datos de " + titulo.toLowerCase());
        nombre.setFont(NEGRITA.deriveFont(17f));
        nombre.setForeground(AZUL);
        tarjeta.add(nombre, BorderLayout.NORTH);
        tarjeta.add(formulario, BorderLayout.CENTER);

        JPanel izquierda = new JPanel(new BorderLayout(0, 12));
        izquierda.setOpaque(false);
        izquierda.add(tarjeta, BorderLayout.NORTH);
        agregarLogo(titulo, formulario, tabla, izquierda);

        JPanel contenido = new JPanel(new BorderLayout(16, 0));
        contenido.setBackground(FONDO);
        contenido.setBorder(new EmptyBorder(16, 16, 16, 16));
        contenido.add(izquierda, BorderLayout.WEST);
        contenido.add(panelTabla, BorderLayout.CENTER);
        return contenido;
    }

    static void estilizar(Container panel) {
        panel.setBackground(Color.WHITE);
        for (Component c : panel.getComponents()) {
            if (c instanceof JTextField campo) {
                campo.setFont(NORMAL);
                campo.setForeground(TEXTO);
                campo.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(LINEA, 1, true), new EmptyBorder(6, 8, 6, 8)));
                campo.addFocusListener(new FocusAdapter() {
                    @Override public void focusGained(FocusEvent e) { borde(campo, AZUL); }
                    @Override public void focusLost(FocusEvent e) { borde(campo, LINEA); }
                });
            } else if (c instanceof JButton boton) {
                estilizarBoton(boton);
            } else if (c instanceof JLabel etiqueta) {
                etiqueta.setFont(NEGRITA);
                etiqueta.setForeground(TEXTO);
            } else if (c instanceof Container hijo) {
                estilizar(hijo);
            }
        }
    }

    private static void borde(JTextField campo, Color color) {
        campo.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(color, 1, true), new EmptyBorder(6, 8, 6, 8)));
    }

    private static void estilizarBoton(JButton boton) {
        Color color = switch (boton.getText()) {
            case "Grabar" -> new Color(25, 135, 84);
            case "Borrar" -> new Color(200, 50, 60);
            case "Actualizar" -> new Color(176, 108, 0);
            default -> AZUL;
        };
        boton.setUI(new BasicButtonUI());
        boton.setFont(NEGRITA);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setOpaque(true);
        boton.setBorder(new EmptyBorder(9, 14, 9, 14));
        boton.setFocusPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { boton.setBackground(color.brighter()); }
            @Override public void mouseExited(MouseEvent e) { boton.setBackground(color); }
        });
    }

    private static void estilizarTabla(JTable tabla, JScrollPane panel) {
        tabla.setFont(NORMAL);
        tabla.setRowHeight(34);
        tabla.setShowVerticalLines(false);
        tabla.setGridColor(LINEA);
        tabla.setFillsViewportHeight(true);
        DefaultTableCellRenderer filas = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor,
                    boolean elegida, boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, elegida, false, fila, columna);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                setForeground(TEXTO);
                setBackground(elegida ? new Color(255, 238, 186)
                        : fila % 2 == 0 ? Color.WHITE : new Color(247, 249, 252));
                // Logo pequeño junto al nombre del proveedor
                String col = t.getColumnName(columna);
                boolean esProveedor = col.equals("Proveedor")
                        || (col.equals("Nombre") && t.getColumnCount() == 4);
                setIcon(esProveedor && valor != null ? logo(valor.toString(), 44, 24) : null);
                setIconTextGap(10);
                return this;
            }
        };
        tabla.setDefaultRenderer(Object.class, filas);

        DefaultTableCellRenderer cabecera = new DefaultTableCellRenderer();
        cabecera.setBackground(AZUL);
        cabecera.setForeground(Color.WHITE);
        cabecera.setFont(NEGRITA);
        tabla.getTableHeader().setDefaultRenderer((t, v, s, f, r, c) -> {
            cabecera.getTableCellRendererComponent(t, v, false, false, r, c);
            cabecera.setBackground(AZUL);
            cabecera.setForeground(Color.WHITE);
            cabecera.setFont(NEGRITA);
            cabecera.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 3, 0, AMARILLO),
                    new EmptyBorder(9, 10, 9, 10)));
            return cabecera;
        });
        panel.setBorder(new LineBorder(LINEA, 1, true));
        panel.getViewport().setBackground(Color.WHITE);
    }

    // Logo grande debajo del formulario (solo en Servicios y Proveedores)
    private static void agregarLogo(String titulo, JPanel formulario, JTable tabla, JPanel izquierda) {
        int indice = titulo.equals("Servicios") ? 2 : titulo.equals("Proveedores") ? 1 : -1;
        if (indice < 0) {
            return;
        }
        java.util.List<JTextField> campos = new java.util.ArrayList<>();
        buscarCampos(formulario, campos);
        JTextField proveedor = campos.get(indice);

        JLabel imagen = new JLabel("Seleccione un proveedor", SwingConstants.CENTER);
        imagen.setOpaque(true);
        imagen.setBackground(Color.WHITE);
        imagen.setForeground(Color.GRAY);
        imagen.setPreferredSize(new Dimension(280, 120));
        imagen.setBorder(new LineBorder(LINEA, 1, true));
        izquierda.add(imagen, BorderLayout.CENTER);

        java.util.function.Consumer<String> mostrar = nombre -> {
            boolean vacio = nombre.isBlank();
            imagen.setIcon(vacio ? null : logo(nombre, 220, 90));
            imagen.setText(vacio ? "Seleccione un proveedor" : "");
        };
        proveedor.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { mostrar.accept(proveedor.getText()); }
            @Override public void removeUpdate(DocumentEvent e) { mostrar.accept(proveedor.getText()); }
            @Override public void changedUpdate(DocumentEvent e) { }
        });
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                mostrar.accept(String.valueOf(tabla.getValueAt(fila, indice)));
            }
        });
    }

    private static void buscarCampos(Container panel, java.util.List<JTextField> campos) {
        for (Component c : panel.getComponents()) {
            if (c instanceof JTextField campo) {
                campos.add(campo);
            } else if (c instanceof Container hijo) {
                buscarCampos(hijo, campos);
            }
        }
    }

    // Busca logos/nombre.png; si no existe dibuja una etiqueta con el nombre
    static Icon logo(String proveedor, int ancho, int alto) {
        String clave = Normalizer.normalize(proveedor.trim().toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").replaceAll("[^a-z0-9]+", "_");
        File archivo = new File("logos", clave + ".png");
        if (!archivo.exists() && clave.endsWith("_tv")) {
            archivo = new File("logos", clave.substring(0, clave.length() - 3) + ".png");
        }
        try {
            if (archivo.exists()) {
                Image original = ImageIO.read(archivo);
                double escala = Math.min((double) ancho / original.getWidth(null),
                        (double) alto / original.getHeight(null));
                return new ImageIcon(original.getScaledInstance(
                        Math.max(1, (int) (original.getWidth(null) * escala)),
                        Math.max(1, (int) (original.getHeight(null) * escala)),
                        Image.SCALE_SMOOTH));
            }
        } catch (Exception e) {
            // Imagen dañada: se usa la etiqueta
        }
        return etiqueta(proveedor.trim(), ancho, alto);
    }

    private static Icon etiqueta(String nombre, int ancho, int alto) {
        return new Icon() {
            @Override public int getIconWidth() { return ancho; }
            @Override public int getIconHeight() { return alto; }

            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.getHSBColor((nombre.toUpperCase().hashCode() & 0xffff) / 65535f, 0.65f, 0.6f));
                g2.fillRoundRect(x, y, ancho, alto, 12, 12);
                String texto = ancho < 100
                        ? nombre.substring(0, Math.min(3, nombre.length())).toUpperCase()
                        : nombre.toUpperCase();
                float tam = ancho < 100 ? 11f : 20f;
                g2.setFont(NEGRITA.deriveFont(tam));
                while (g2.getFontMetrics().stringWidth(texto) > ancho - 12 && tam > 8) {
                    g2.setFont(NEGRITA.deriveFont(--tam));
                }
                FontMetrics m = g2.getFontMetrics();
                g2.setColor(Color.WHITE);
                g2.drawString(texto, x + (ancho - m.stringWidth(texto)) / 2,
                        y + (alto - m.getHeight()) / 2 + m.getAscent());
                g2.dispose();
            }
        };
    }

    // Banner superior de la ventana
    static JPanel banner() {
        JPanel banner = new JPanel(new GridLayout(2, 1));
        banner.setBackground(AZUL);
        banner.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, AMARILLO), new EmptyBorder(14, 20, 14, 20)));
        JLabel titulo = new JLabel("Servicios de Pagos");
        titulo.setFont(NEGRITA.deriveFont(22f));
        titulo.setForeground(Color.WHITE);
        JLabel sub = new JLabel("Recargas, internet, luz, agua y más");
        sub.setFont(NORMAL);
        sub.setForeground(new Color(200, 212, 232));
        banner.add(titulo);
        banner.add(sub);
        return banner;
    }
}
