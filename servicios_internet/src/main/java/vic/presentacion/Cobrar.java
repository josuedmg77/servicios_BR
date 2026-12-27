package vic.presentacion;

import java.awt.*;
import java.math.BigDecimal;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import vic.aplicacion.ConfiguracionFactory;
import vic.dominio.Configuracion;

// Ventanilla de cobro (simulación): planillas, recargas, depósitos y retiros
class Cobrar {
    private final Configuracion config;
    private final JComboBox<String> operacion = new JComboBox<>(
            new String[] {"Agua", "Luz", "Internet", "Recarga", "Depósito", "Retiro"});
    private final JComboBox<String> empresa = new JComboBox<>();
    private final JLabel etiquetaRef = new JLabel();
    private final JLabel logo = new JLabel("", SwingConstants.CENTER);
    private final JTextField cedula = new JTextField(14), referencia = new JTextField(14), valor = new JTextField(14);
    private final JButton buscar = new JButton("Consultar"), pagar = new JButton("Grabar");
    private final DefaultTableModel historial = new DefaultTableModel(
            new String[] {"N°", "Fecha", "Operación", "Empresa", "Cédula", "Referencia", "Valor"}, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private final JPanel panel = new JPanel(new BorderLayout(16, 0));

    static void agregar(JTabbedPane pestanas) {
        try {
            Configuracion config = ConfiguracionFactory.get();
            if (config.getTipoArchivo().trim().equalsIgnoreCase("DB")) {
                pestanas.addTab("Cobrar", new Cobrar(config).panel);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(pestanas, "No se pudo abrir Cobrar: " + e.getMessage());
        }
    }

    private Cobrar(Configuracion config) throws SQLException {
        this.config = config;
        prepararTablas();

        JPanel campos = new JPanel(new GridLayout(0, 2, 8, 10));
        campos.add(new JLabel("Operación:"));   campos.add(operacion);
        campos.add(new JLabel("Empresa:"));     campos.add(empresa);
        campos.add(etiquetaRef);                campos.add(referencia);
        campos.add(new JLabel("Cédula:"));      campos.add(cedula);
        campos.add(new JLabel("Valor ($):"));   campos.add(valor);
        campos.add(buscar);                     campos.add(pagar);
        Tema.estilizar(campos);
        buscar.setText("Buscar deuda");
        pagar.setText("Pagar");
        logo.setPreferredSize(new Dimension(300, 110));

        JPanel izquierda = new JPanel(new BorderLayout(0, 12));
        izquierda.setBackground(Color.WHITE);
        izquierda.setBorder(new EmptyBorder(16, 16, 16, 16));
        izquierda.add(campos, BorderLayout.NORTH);
        izquierda.add(logo, BorderLayout.CENTER);

        JTable tabla = new JTable(historial);
        tabla.setRowHeight(28);
        panel.setBackground(Tema.FONDO);
        panel.setBorder(new EmptyBorder(16, 16, 16, 16));
        panel.add(izquierda, BorderLayout.WEST);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        operacion.addActionListener(e -> cambiarOperacion());
        empresa.addActionListener(e -> {
            Object nombre = empresa.getSelectedItem();
            logo.setIcon(nombre == null ? null : Tema.logo(nombre.toString(), 220, 90));
            if (esPlanilla()) valor.setText("");
        });
        buscar.addActionListener(e -> intentar(this::buscarDeuda));
        pagar.addActionListener(e -> intentar(this::pagar));
        cambiarOperacion();
        refrescar();
    }

    private boolean esPlanilla() {
        return operacion.getSelectedIndex() < 3;
    }

    private void cambiarOperacion() {
        String[] empresas = switch (operacion.getSelectedIndex()) {
            case 0 -> new String[] {"EPMAPS"};
            case 1 -> new String[] {"EMPRESA ELÉCTRICA QUITO"};
            case 2 -> new String[] {"NETLIFE", "CLARO", "CNT", "XTRIM", "ETAPA"};
            case 3 -> new String[] {"CLARO", "MOVISTAR", "CNT", "TUENTI"};
            default -> new String[] {"BANCO PICHINCHA"};
        };
        empresa.setModel(new DefaultComboBoxModel<>(empresas));
        empresa.setSelectedIndex(0);
        etiquetaRef.setText(switch (operacion.getSelectedIndex()) {
            case 0, 1 -> "N° de medidor:";
            case 2 -> "N° de contrato:";
            case 3 -> "N° de celular:";
            default -> "N° de cuenta:";
        });
        referencia.setText("");
        valor.setText("");
        valor.setEditable(!esPlanilla());
        buscar.setEnabled(esPlanilla());
    }

    private Connection abrir() throws SQLException {
        return DriverManager.getConnection(config.getDB_Database(), config.getDB_User(), config.getDB_Password());
    }

    private void prepararTablas() throws SQLException {
        String[] sql = {
            "CREATE TABLE IF NOT EXISTS planilla (referencia VARCHAR(20), empresa VARCHAR(50), cedula VARCHAR(10), "
                + "mes VARCHAR(7), valor DECIMAL(10,2), estado VARCHAR(10), PRIMARY KEY (referencia, empresa, mes))",
            "CREATE TABLE IF NOT EXISTS cuenta (numero VARCHAR(20) PRIMARY KEY, cedula VARCHAR(10), saldo DECIMAL(10,2))",
            "CREATE TABLE IF NOT EXISTS transaccion (id INT AUTO_INCREMENT PRIMARY KEY, fecha DATETIME DEFAULT CURRENT_TIMESTAMP, "
                + "operacion VARCHAR(20), empresa VARCHAR(50), cedula VARCHAR(10), referencia VARCHAR(20), valor DECIMAL(10,2))",
            "INSERT IGNORE INTO planilla VALUES ('AG-1001','EPMAPS','1700000001','2026-12',12.40,'PENDIENTE'),"
                + "('LZ-2001','EMPRESA ELÉCTRICA QUITO','1700000002','2026-12',18.75,'PENDIENTE'),"
                + "('NT-3001','NETLIFE','1700000003','2026-12',25.50,'PENDIENTE'),"
                + "('CL-3002','CLARO','1700000004','2026-12',22.00,'PENDIENTE')",
            "INSERT IGNORE INTO cuenta VALUES ('1001','1700000001',200.00),('1002','1700000002',50.00)"
        };
        try (Connection c = abrir(); Statement s = c.createStatement()) {
            for (String orden : sql) s.executeUpdate(orden);
        }
    }

    private void buscarDeuda() throws SQLException {
        valor.setText("");
        try (Connection c = abrir(); PreparedStatement p = c.prepareStatement(
                "SELECT cedula, valor, mes FROM planilla WHERE referencia=? AND empresa=? AND estado='PENDIENTE' ORDER BY mes")) {
            p.setString(1, referencia.getText().trim());
            p.setString(2, empresa.getSelectedItem().toString());
            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) {
                    avisar("No hay deuda pendiente para ese número");
                    return;
                }
                cedula.setText(r.getString("cedula"));
                valor.setText(r.getString("valor"));
                avisar("Mes " + r.getString("mes") + ": debe $" + r.getString("valor"));
            }
        }
    }

    private void pagar() throws SQLException {
        String tipo = operacion.getSelectedItem().toString();
        String emp = empresa.getSelectedItem().toString();
        String ref = referencia.getText().trim(), ci = cedula.getText().trim();
        if (!ci.matches("\\d{10}")) throw new IllegalArgumentException("La cédula debe tener 10 dígitos");
        if (tipo.equals("Recarga") && !ref.matches("09\\d{8}"))
            throw new IllegalArgumentException("El celular debe tener 10 dígitos y empezar con 09");
        String texto = valor.getText().trim().replace(',', '.');
        if (!texto.matches("\\d{1,6}(\\.\\d{1,2})?") || new BigDecimal(texto).signum() == 0)
            throw new IllegalArgumentException(esPlanilla() ? "Primero busque la deuda" : "Escriba un valor válido");
        BigDecimal monto = new BigDecimal(texto);
        String resumen = tipo + " " + emp + "\nReferencia: " + ref + "\nCédula: " + ci + "\nValor: $" + monto;
        if (JOptionPane.showConfirmDialog(panel, resumen, "Confirmar",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;

        String extra = "";
        try (Connection c = abrir()) {
            c.setAutoCommit(false); // o se guarda todo o no se guarda nada
            if (esPlanilla()) {
                if (cambiar(c, "UPDATE planilla SET estado='PAGADO' WHERE referencia=? AND empresa=? AND cedula=? "
                        + "AND valor=? AND estado='PENDIENTE' ORDER BY mes LIMIT 1", ref, emp, ci, monto) == 0)
                    throw new IllegalArgumentException("No hay deuda con esos datos");
            } else if (tipo.equals("Depósito") || tipo.equals("Retiro")) {
                boolean retiro = tipo.equals("Retiro");
                BigDecimal cambio = retiro ? monto.negate() : monto;
                if (cambiar(c, "UPDATE cuenta SET saldo=saldo+? WHERE numero=? AND cedula=? AND saldo+?>=0",
                        cambio, ref, ci, cambio) == 0)
                    throw new IllegalArgumentException(retiro ? "Cuenta no válida o saldo insuficiente" : "Cuenta no válida");
                try (PreparedStatement p = c.prepareStatement("SELECT saldo FROM cuenta WHERE numero=?")) {
                    p.setString(1, ref);
                    try (ResultSet r = p.executeQuery()) {
                        if (r.next()) extra = "\nSaldo actual: $" + r.getString(1);
                    }
                }
            }
            cambiar(c, "INSERT INTO transaccion (operacion, empresa, cedula, referencia, valor) VALUES (?,?,?,?,?)",
                    tipo, emp, ci, ref, monto);
            c.commit();
        }
        refrescar();
        avisar("COMPROBANTE\n\n" + resumen + extra);
        referencia.setText("");
        valor.setText("");
    }

    private int cambiar(Connection c, String sql, Object... datos) throws SQLException {
        try (PreparedStatement p = c.prepareStatement(sql)) {
            for (int i = 0; i < datos.length; i++) p.setObject(i + 1, datos[i]);
            return p.executeUpdate();
        }
    }

    private void refrescar() throws SQLException {
        historial.setRowCount(0);
        try (Connection c = abrir(); Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT * FROM transaccion ORDER BY id DESC LIMIT 100")) {
            while (r.next()) {
                Object[] fila = new Object[7];
                for (int i = 0; i < 7; i++) fila[i] = r.getString(i + 1);
                historial.addRow(fila);
            }
        }
    }

    private interface Accion { void ejecutar() throws SQLException; }

    private void intentar(Accion accion) {
        try {
            accion.ejecutar();
        } catch (Exception e) {
            avisar(e.getMessage());
        }
    }

    private void avisar(String mensaje) {
        JOptionPane.showMessageDialog(panel, mensaje);
    }
}
