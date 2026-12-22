package vic;

import java.util.List;

import vic.aplicacion.CategoriaRepositorioFactory;
import vic.aplicacion.CategoriaSalidaFactory;
import vic.aplicacion.ClienteRepositorioFactory;
import vic.aplicacion.ClienteSalidaFactory;
import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.MetodoPagoRepositorioFactory;
import vic.aplicacion.MetodoPagoSalidaFactory;
import vic.aplicacion.PagoRepositorioFactory;
import vic.aplicacion.PagoSalidaFactory;
import vic.aplicacion.ProveedorRepositorioFactory;
import vic.aplicacion.ProveedorSalidaFactory;
import vic.aplicacion.ServicioRepositorioFactory;
import vic.aplicacion.ServicioSalidaFactory;
import vic.dominio.Configuracion;
import vic.dominio.Servicio;
import vic.infraestructura.CategoriaRepositorio;
import vic.infraestructura.ClienteRepositorio;
import vic.infraestructura.MetodoPagoRepositorio;
import vic.infraestructura.PagoRepositorio;
import vic.infraestructura.ProveedorRepositorio;
import vic.infraestructura.ServicioRepositorio;
import vic.presentacion.CategoriaSalida;
import vic.presentacion.ClienteSalida;
import vic.presentacion.MetodoPagoSalida;
import vic.presentacion.PagoSalida;
import vic.presentacion.ProveedorSalida;
import vic.presentacion.ServicioSalida;

public class App {

    public static void main(String[] args) {
        try {
            Configuracion config = ConfiguracionFactory.get();

            ServicioRepositorio repositorio = ServicioRepositorioFactory.get(config,
                    config.getNombreArchivo());
            List<Servicio> lista = repositorio.getAll();

            ServicioSalida salida = ServicioSalidaFactory.get(config);
            salida.show(lista);

            mostrarEntidades(config);
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // Lee y muestra las demas entidades.
    // El archivo se llama igual al tipo de archivo de config.json:
    // si tipoArchivo es JSON lee proveedores.json, si es TXT lee proveedores.txt
    // La salida la decide tipoSalida: VENTANA abre una ventana por entidad,
    // CONSOLA (o HTML) las imprime en la consola
    private static void mostrarEntidades(Configuracion config) {
        String tipo = config.getTipoArchivo();
        String extension = tipo.trim().toLowerCase();
        String tipoSalida = config.getTipoSalida();

        ProveedorRepositorio proveedores = ProveedorRepositorioFactory.get(config, "proveedores." + extension);
        ProveedorSalida salidaProveedores = ProveedorSalidaFactory.get(tipoSalida);
        salidaProveedores.show(proveedores.getAll());

        CategoriaRepositorio categorias = CategoriaRepositorioFactory.get(config, "categorias." + extension);
        CategoriaSalida salidaCategorias = CategoriaSalidaFactory.get(tipoSalida);
        salidaCategorias.show(categorias.getAll());

        ClienteRepositorio clientes = ClienteRepositorioFactory.get(config, "clientes." + extension);
        ClienteSalida salidaClientes = ClienteSalidaFactory.get(tipoSalida);
        salidaClientes.show(clientes.getAll());

        MetodoPagoRepositorio metodosPago = MetodoPagoRepositorioFactory.get(config, "metodos_pago." + extension);
        MetodoPagoSalida salidaMetodosPago = MetodoPagoSalidaFactory.get(tipoSalida);
        salidaMetodosPago.show(metodosPago.getAll());

        PagoRepositorio pagos = PagoRepositorioFactory.get(config, "pagos." + extension);
        PagoSalida salidaPagos = PagoSalidaFactory.get(tipoSalida);
        salidaPagos.show(pagos.getAll());
    }

    private static void mostrarError(Exception e) {
        System.err.println("ERROR: " + e.getMessage());
        if (e.getCause() != null) {
            System.err.println("CAUSA: " + e.getCause().getMessage());
        }
    }
}
