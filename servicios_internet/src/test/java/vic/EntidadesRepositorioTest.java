package vic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import vic.aplicacion.CategoriaRepositorioFactory;
import vic.aplicacion.ClienteRepositorioFactory;
import vic.aplicacion.MetodoPagoRepositorioFactory;
import vic.aplicacion.PagoRepositorioFactory;
import vic.aplicacion.ProveedorRepositorioFactory;
import vic.dominio.Categoria;
import vic.dominio.Cliente;
import vic.dominio.MetodoPago;
import vic.dominio.Pago;
import vic.dominio.Proveedor;
import vic.infraestructura.CategoriaRepositorio;
import vic.infraestructura.ClienteRepositorio;
import vic.infraestructura.MetodoPagoRepositorio;
import vic.infraestructura.PagoRepositorio;
import vic.infraestructura.ProveedorRepositorio;

public class EntidadesRepositorioTest {

    @Test
    public void leeProveedorDesdeJSON(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("proveedores.json");
        Files.writeString(archivo, """
            [{"codigo":"PRV01","nombre":"CLARO","telefono":"1800-100-001","ciudad":"Quito"}]
            """);

        ProveedorRepositorio repo = ProveedorRepositorioFactory.get("JSON", archivo.toString());
        List<Proveedor> lista = repo.getAll();

        assertEquals(1, lista.size());
        assertEquals("PRV01", lista.get(0).getCodigo());
        assertEquals("CLARO", lista.get(0).getNombre());
        assertEquals("1800-100-001", lista.get(0).getTelefono());
        assertEquals("Quito", lista.get(0).getCiudad());
    }

    @Test
    public void leeProveedorDesdeTXT(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("proveedores.txt");
        Files.writeString(archivo,
            "PRV01;CLARO;1800-100-001;Quito\n" +
            "\n" +
            "PRV02;MOVISTAR;1800-100-002;Quito\n");

        ProveedorRepositorio repo = ProveedorRepositorioFactory.get("TXT", archivo.toString());
        List<Proveedor> lista = repo.getAll();

        assertEquals(2, lista.size());
        assertEquals("PRV01", lista.get(0).getCodigo());
        assertEquals("CLARO", lista.get(0).getNombre());
        assertEquals("1800-100-001", lista.get(0).getTelefono());
        assertEquals("Quito", lista.get(0).getCiudad());
    }

    @Test
    public void leeCategoriaDesdeJSON(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("categorias.json");
        Files.writeString(archivo, """
            [{"codigo":"CAT01","nombre":"Telefonía móvil","descripcion":"Recargas y planes de celular"}]
            """);

        CategoriaRepositorio repo = CategoriaRepositorioFactory.get("JSON", archivo.toString());
        List<Categoria> lista = repo.getAll();

        assertEquals(1, lista.size());
        assertEquals("CAT01", lista.get(0).getCodigo());
        assertEquals("Telefonía móvil", lista.get(0).getNombre());
        assertEquals("Recargas y planes de celular", lista.get(0).getDescripcion());
    }

    @Test
    public void leeCategoriaDesdeTXT(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("categorias.txt");
        Files.writeString(archivo,
            "CAT01;Telefonía móvil;Recargas y planes de celular\n" +
            "\n" +
            "CAT02;Internet y televisión;Pagos de internet y televisión por cable\n");

        CategoriaRepositorio repo = CategoriaRepositorioFactory.get("TXT", archivo.toString());
        List<Categoria> lista = repo.getAll();

        assertEquals(2, lista.size());
        assertEquals("CAT01", lista.get(0).getCodigo());
        assertEquals("Telefonía móvil", lista.get(0).getNombre());
        assertEquals("Recargas y planes de celular", lista.get(0).getDescripcion());
    }

    @Test
    public void leeClienteDesdeJSON(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("clientes.json");
        Files.writeString(archivo, """
            [{"cedula":"1700000001","nombre":"Juan","apellido":"Pérez","telefono":"0990000001","correo":"juan.perez@example.com"}]
            """);

        ClienteRepositorio repo = ClienteRepositorioFactory.get("JSON", archivo.toString());
        List<Cliente> lista = repo.getAll();

        assertEquals(1, lista.size());
        assertEquals("1700000001", lista.get(0).getCedula());
        assertEquals("Juan", lista.get(0).getNombre());
        assertEquals("Pérez", lista.get(0).getApellido());
        assertEquals("0990000001", lista.get(0).getTelefono());
        assertEquals("juan.perez@example.com", lista.get(0).getCorreo());
    }

    @Test
    public void leeClienteDesdeTXT(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("clientes.txt");
        Files.writeString(archivo,
            "1700000001;Juan;Pérez;0990000001;juan.perez@example.com\n" +
            "\n" +
            "1700000002;María;Gómez;0990000002;maria.gomez@example.com\n");

        ClienteRepositorio repo = ClienteRepositorioFactory.get("TXT", archivo.toString());
        List<Cliente> lista = repo.getAll();

        assertEquals(2, lista.size());
        assertEquals("1700000001", lista.get(0).getCedula());
        assertEquals("Juan", lista.get(0).getNombre());
        assertEquals("Pérez", lista.get(0).getApellido());
        assertEquals("0990000001", lista.get(0).getTelefono());
        assertEquals("juan.perez@example.com", lista.get(0).getCorreo());
    }

    @Test
    public void leeMetodoPagoDesdeJSON(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("metodos_pago.json");
        Files.writeString(archivo, """
            [{"codigo":"MET01","nombre":"Efectivo","descripcion":"Pago en ventanilla con dinero en efectivo"}]
            """);

        MetodoPagoRepositorio repo = MetodoPagoRepositorioFactory.get("JSON", archivo.toString());
        List<MetodoPago> lista = repo.getAll();

        assertEquals(1, lista.size());
        assertEquals("MET01", lista.get(0).getCodigo());
        assertEquals("Efectivo", lista.get(0).getNombre());
        assertEquals("Pago en ventanilla con dinero en efectivo", lista.get(0).getDescripcion());
    }

    @Test
    public void leeMetodoPagoDesdeTXT(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("metodos_pago.txt");
        Files.writeString(archivo,
            "MET01;Efectivo;Pago en ventanilla con dinero en efectivo\n" +
            "\n" +
            "MET02;Tarjeta de crédito;Pago con tarjeta de crédito\n");

        MetodoPagoRepositorio repo = MetodoPagoRepositorioFactory.get("TXT", archivo.toString());
        List<MetodoPago> lista = repo.getAll();

        assertEquals(2, lista.size());
        assertEquals("MET01", lista.get(0).getCodigo());
        assertEquals("Efectivo", lista.get(0).getNombre());
        assertEquals("Pago en ventanilla con dinero en efectivo", lista.get(0).getDescripcion());
    }

    @Test
    public void leePagoDesdeJSON(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("pagos.json");
        Files.writeString(archivo, """
            [{"codigo":"PAG01","codigoCliente":"1700000001","codigoServicio":"INT01","codigoMetodoPago":"MET02","monto":25.5,"fecha":"2026-12-01","estado":"PAGADO"}]
            """);

        PagoRepositorio repo = PagoRepositorioFactory.get("JSON", archivo.toString());
        List<Pago> lista = repo.getAll();

        assertEquals(1, lista.size());
        assertEquals("PAG01", lista.get(0).getCodigo());
        assertEquals("1700000001", lista.get(0).getCodigoCliente());
        assertEquals("INT01", lista.get(0).getCodigoServicio());
        assertEquals("MET02", lista.get(0).getCodigoMetodoPago());
        assertEquals(25.5, lista.get(0).getMonto(), 0.001);
        assertEquals("2026-12-01", lista.get(0).getFecha());
        assertEquals("PAGADO", lista.get(0).getEstado());
    }

    @Test
    public void leePagoDesdeTXT(@TempDir Path dir) throws Exception {
        Path archivo = dir.resolve("pagos.txt");
        Files.writeString(archivo,
            "PAG01;1700000001;INT01;MET02;25.5;2026-12-01;PAGADO\n" +
            "\n" +
            "PAG02;1700000002;LUZ02;MET04;18.75;2026-12-03;PAGADO\n");

        PagoRepositorio repo = PagoRepositorioFactory.get("TXT", archivo.toString());
        List<Pago> lista = repo.getAll();

        assertEquals(2, lista.size());
        assertEquals("PAG01", lista.get(0).getCodigo());
        assertEquals("1700000001", lista.get(0).getCodigoCliente());
        assertEquals("INT01", lista.get(0).getCodigoServicio());
        assertEquals("MET02", lista.get(0).getCodigoMetodoPago());
        assertEquals(25.5, lista.get(0).getMonto(), 0.001);
        assertEquals("2026-12-01", lista.get(0).getFecha());
        assertEquals("PAGADO", lista.get(0).getEstado());
    }

    @Test
    public void tipoDeArchivoInvalidoLanzaError() {
        assertThrows(RuntimeException.class,
            () -> ProveedorRepositorioFactory.get("XML", "proveedores.xml"));
        assertThrows(RuntimeException.class,
            () -> CategoriaRepositorioFactory.get("XML", "categorias.xml"));
        assertThrows(RuntimeException.class,
            () -> ClienteRepositorioFactory.get("XML", "clientes.xml"));
        assertThrows(RuntimeException.class,
            () -> MetodoPagoRepositorioFactory.get("XML", "metodos_pago.xml"));
        assertThrows(RuntimeException.class,
            () -> PagoRepositorioFactory.get("XML", "pagos.xml"));
    }
}
