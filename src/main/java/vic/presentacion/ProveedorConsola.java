package vic.presentacion;

import java.util.List;
import vic.dominio.Proveedor;

public class ProveedorConsola implements ProveedorSalida {

    @Override
    public void show(List<Proveedor> lista) {
        System.out.println("LISTA DE PROVEEDORES");
        int contador = 0;
        for (Proveedor proveedor : lista) {
            contador++;
            System.out.println(" " + contador + ": " + proveedor.getCodigo() +
                               ": " + proveedor.getNombre() +
                               " - " + proveedor.getTelefono() +
                               " - " + proveedor.getCiudad());
        }
    }
}
