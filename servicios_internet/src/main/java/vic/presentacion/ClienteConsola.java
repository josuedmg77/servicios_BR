package vic.presentacion;

import java.util.List;
import vic.dominio.Cliente;

public class ClienteConsola implements ClienteSalida {

    @Override
    public void show(List<Cliente> lista) {
        System.out.println("LISTA DE CLIENTES");
        int contador = 0;
        for (Cliente cliente : lista) {
            contador++;
            System.out.println(" " + contador + ": " + cliente.getCedula() +
                               ": " + cliente.getNombre() +
                               " - " + cliente.getApellido() +
                               " - " + cliente.getTelefono() +
                               " - " + cliente.getCorreo());
        }
    }
}
