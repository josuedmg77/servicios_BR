package vic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import org.junit.jupiter.api.Test;

import vic.aplicacion.CategoriaSalidaFactory;
import vic.aplicacion.ClienteSalidaFactory;
import vic.aplicacion.MetodoPagoSalidaFactory;
import vic.aplicacion.PagoSalidaFactory;
import vic.aplicacion.ProveedorSalidaFactory;
import vic.aplicacion.ServicioSalidaFactory;
import vic.dominio.Categoria;
import vic.dominio.Cliente;
import vic.dominio.Configuracion;
import vic.dominio.MetodoPago;
import vic.dominio.Pago;
import vic.dominio.Proveedor;
import vic.dominio.Servicio;
import vic.presentacion.CategoriaConsola;
import vic.presentacion.CategoriaFormulario;
import vic.presentacion.CategoriaTabla;
import vic.presentacion.CategoriaVentana;
import vic.presentacion.ClienteConsola;
import vic.presentacion.ClienteFormulario;
import vic.presentacion.ClienteTabla;
import vic.presentacion.ClienteVentana;
import vic.presentacion.MetodoPagoConsola;
import vic.presentacion.MetodoPagoFormulario;
import vic.presentacion.MetodoPagoTabla;
import vic.presentacion.MetodoPagoVentana;
import vic.presentacion.PagoConsola;
import vic.presentacion.PagoFormulario;
import vic.presentacion.PagoTabla;
import vic.presentacion.PagoVentana;
import vic.presentacion.ProveedorConsola;
import vic.presentacion.ProveedorFormulario;
import vic.presentacion.ProveedorTabla;
import vic.presentacion.ProveedorVentana;
import vic.presentacion.ServicioConsola;
import vic.presentacion.ServicioFormulario;
import vic.presentacion.ServicioSalida;
import vic.presentacion.ServicioTabla;
import vic.presentacion.ServicioVentana;

public class VentanasTest {

    // Devuelve la JTable que esta dentro del JScrollPane
    private JTable tabla(JScrollPane panel) {
        return (JTable) panel.getViewport().getView();
    }

    // Busca dentro de un panel todos los componentes de un tipo (campos, botones)
    private <T> List<T> buscar(Container panel, Class<T> tipo) {
        List<T> encontrados = new ArrayList<>();
        for (Component c : panel.getComponents()) {
            if (tipo.isInstance(c)) {
                encontrados.add(tipo.cast(c));
            }
            if (c instanceof Container) {
                encontrados.addAll(buscar((Container) c, tipo));
            }
        }
        return encontrados;
    }

    @Test
    public void tablaDeServicioMuestraLasFilas() {
        List<Servicio> lista = List.of(
            new Servicio("REC01", "Recarga de saldo", "CLARO"),
            new Servicio("AGU01", "Pago de agua potable", "EMPRESA DE AGUA"));

        JTable t = tabla(new ServicioTabla(lista).getPane());

        assertEquals(2, t.getRowCount());
        assertEquals(3, t.getColumnCount());
        assertTrue(!t.isCellEditable(0, 0));
        assertTrue(!t.isCellEditable(1, 2));
        assertEquals("REC01", String.valueOf(t.getValueAt(0, 0)));
        assertEquals("Recarga de saldo", String.valueOf(t.getValueAt(0, 1)));
        assertEquals("CLARO", String.valueOf(t.getValueAt(0, 2)));
    }

    @Test
    public void formularioDeServicioTieneCamposYBotones() {
        JPanel panel = new ServicioFormulario().getPanel();

        assertEquals(3, buscar(panel, JTextField.class).size());
        assertEquals(3, buscar(panel, JButton.class).size());
    }

    @Test
    public void factoriaDeServicioEligeLaSalida() {
        Configuracion ventana = new Configuracion(
            "JSON", "datos.json", "VENTANA", "lista.html", "plantillaHTML.txt");
        Configuracion consola = new Configuracion(
            "JSON", "datos.json", "CONSOLA", "lista.html", "plantillaHTML.txt");

        ServicioSalida salidaVentana = ServicioSalidaFactory.get(ventana);
        ServicioSalida salidaConsola = ServicioSalidaFactory.get(consola);

        assertTrue(salidaVentana instanceof ServicioVentana);
        assertTrue(salidaConsola instanceof ServicioConsola);
    }

    @Test
    public void tablaDeProveedorMuestraLasFilas() {
        List<Proveedor> lista = List.of(
            new Proveedor("PRV01", "CLARO", "1800-100-001", "Quito"),
            new Proveedor("PRV02", "MOVISTAR", "1800-100-002", "Quito"));

        JTable t = tabla(new ProveedorTabla(lista).getPane());

        assertEquals(2, t.getRowCount());
        assertEquals(4, t.getColumnCount());
        assertTrue(!t.isCellEditable(0, 0));
        assertTrue(!t.isCellEditable(1, 4 - 1));
        assertEquals("PRV01", String.valueOf(t.getValueAt(0, 0)));
        assertEquals("CLARO", String.valueOf(t.getValueAt(0, 1)));
        assertEquals("1800-100-001", String.valueOf(t.getValueAt(0, 2)));
        assertEquals("Quito", String.valueOf(t.getValueAt(0, 3)));
    }

    @Test
    public void formularioDeProveedorTieneCamposYBotones() {
        JPanel panel = new ProveedorFormulario().getPanel();

        assertEquals(4, buscar(panel, JTextField.class).size());
        assertEquals(3, buscar(panel, JButton.class).size());
    }

    @Test
    public void factoriaDeProveedorEligeLaSalida() {
        assertTrue(ProveedorSalidaFactory.get("VENTANA") instanceof ProveedorVentana);
        assertTrue(ProveedorSalidaFactory.get("CONSOLA") instanceof ProveedorConsola);
        assertTrue(ProveedorSalidaFactory.get("HTML") instanceof ProveedorConsola);
    }

    @Test
    public void tablaDeCategoriaMuestraLasFilas() {
        List<Categoria> lista = List.of(
            new Categoria("CAT01", "Telefonía móvil", "Recargas y planes de celular"),
            new Categoria("CAT02", "Internet y televisión", "Pagos de internet y televisión por cable"));

        JTable t = tabla(new CategoriaTabla(lista).getPane());

        assertEquals(2, t.getRowCount());
        assertEquals(3, t.getColumnCount());
        assertTrue(!t.isCellEditable(0, 0));
        assertTrue(!t.isCellEditable(1, 3 - 1));
        assertEquals("CAT01", String.valueOf(t.getValueAt(0, 0)));
        assertEquals("Telefonía móvil", String.valueOf(t.getValueAt(0, 1)));
        assertEquals("Recargas y planes de celular", String.valueOf(t.getValueAt(0, 2)));
    }

    @Test
    public void formularioDeCategoriaTieneCamposYBotones() {
        JPanel panel = new CategoriaFormulario().getPanel();

        assertEquals(3, buscar(panel, JTextField.class).size());
        assertEquals(3, buscar(panel, JButton.class).size());
    }

    @Test
    public void factoriaDeCategoriaEligeLaSalida() {
        assertTrue(CategoriaSalidaFactory.get("VENTANA") instanceof CategoriaVentana);
        assertTrue(CategoriaSalidaFactory.get("CONSOLA") instanceof CategoriaConsola);
        assertTrue(CategoriaSalidaFactory.get("HTML") instanceof CategoriaConsola);
    }

    @Test
    public void tablaDeClienteMuestraLasFilas() {
        List<Cliente> lista = List.of(
            new Cliente("1700000001", "Juan", "Pérez", "0990000001", "juan.perez@example.com"),
            new Cliente("1700000002", "María", "Gómez", "0990000002", "maria.gomez@example.com"));

        JTable t = tabla(new ClienteTabla(lista).getPane());

        assertEquals(2, t.getRowCount());
        assertEquals(5, t.getColumnCount());
        assertTrue(!t.isCellEditable(0, 0));
        assertTrue(!t.isCellEditable(1, 5 - 1));
        assertEquals("1700000001", String.valueOf(t.getValueAt(0, 0)));
        assertEquals("Juan", String.valueOf(t.getValueAt(0, 1)));
        assertEquals("Pérez", String.valueOf(t.getValueAt(0, 2)));
        assertEquals("0990000001", String.valueOf(t.getValueAt(0, 3)));
        assertEquals("juan.perez@example.com", String.valueOf(t.getValueAt(0, 4)));
    }

    @Test
    public void formularioDeClienteTieneCamposYBotones() {
        JPanel panel = new ClienteFormulario().getPanel();

        assertEquals(5, buscar(panel, JTextField.class).size());
        assertEquals(3, buscar(panel, JButton.class).size());
    }

    @Test
    public void factoriaDeClienteEligeLaSalida() {
        assertTrue(ClienteSalidaFactory.get("VENTANA") instanceof ClienteVentana);
        assertTrue(ClienteSalidaFactory.get("CONSOLA") instanceof ClienteConsola);
        assertTrue(ClienteSalidaFactory.get("HTML") instanceof ClienteConsola);
    }

    @Test
    public void tablaDeMetodoPagoMuestraLasFilas() {
        List<MetodoPago> lista = List.of(
            new MetodoPago("MET01", "Efectivo", "Pago en ventanilla con dinero en efectivo"),
            new MetodoPago("MET02", "Tarjeta de crédito", "Pago con tarjeta de crédito"));

        JTable t = tabla(new MetodoPagoTabla(lista).getPane());

        assertEquals(2, t.getRowCount());
        assertEquals(3, t.getColumnCount());
        assertTrue(!t.isCellEditable(0, 0));
        assertTrue(!t.isCellEditable(1, 3 - 1));
        assertEquals("MET01", String.valueOf(t.getValueAt(0, 0)));
        assertEquals("Efectivo", String.valueOf(t.getValueAt(0, 1)));
        assertEquals("Pago en ventanilla con dinero en efectivo", String.valueOf(t.getValueAt(0, 2)));
    }

    @Test
    public void formularioDeMetodoPagoTieneCamposYBotones() {
        JPanel panel = new MetodoPagoFormulario().getPanel();

        assertEquals(3, buscar(panel, JTextField.class).size());
        assertEquals(3, buscar(panel, JButton.class).size());
    }

    @Test
    public void factoriaDeMetodoPagoEligeLaSalida() {
        assertTrue(MetodoPagoSalidaFactory.get("VENTANA") instanceof MetodoPagoVentana);
        assertTrue(MetodoPagoSalidaFactory.get("CONSOLA") instanceof MetodoPagoConsola);
        assertTrue(MetodoPagoSalidaFactory.get("HTML") instanceof MetodoPagoConsola);
    }

    @Test
    public void tablaDePagoMuestraLasFilas() {
        List<Pago> lista = List.of(
            new Pago("PAG01", "1700000001", "INT01", "MET02", 25.5, "2026-12-01", "PAGADO"),
            new Pago("PAG02", "1700000002", "LUZ02", "MET04", 18.75, "2026-12-03", "PAGADO"));

        JTable t = tabla(new PagoTabla(lista).getPane());

        assertEquals(2, t.getRowCount());
        assertEquals(7, t.getColumnCount());
        assertTrue(!t.isCellEditable(0, 0));
        assertTrue(!t.isCellEditable(1, 7 - 1));
        assertEquals("PAG01", String.valueOf(t.getValueAt(0, 0)));
        assertEquals("1700000001", String.valueOf(t.getValueAt(0, 1)));
        assertEquals("INT01", String.valueOf(t.getValueAt(0, 2)));
        assertEquals("MET02", String.valueOf(t.getValueAt(0, 3)));
        assertEquals("25.5", String.valueOf(t.getValueAt(0, 4)));
        assertEquals("2026-12-01", String.valueOf(t.getValueAt(0, 5)));
        assertEquals("PAGADO", String.valueOf(t.getValueAt(0, 6)));
    }

    @Test
    public void formularioDePagoTieneCamposYBotones() {
        JPanel panel = new PagoFormulario().getPanel();

        assertEquals(7, buscar(panel, JTextField.class).size());
        assertEquals(3, buscar(panel, JButton.class).size());
    }

    @Test
    public void factoriaDePagoEligeLaSalida() {
        assertTrue(PagoSalidaFactory.get("VENTANA") instanceof PagoVentana);
        assertTrue(PagoSalidaFactory.get("CONSOLA") instanceof PagoConsola);
        assertTrue(PagoSalidaFactory.get("HTML") instanceof PagoConsola);
    }
}
