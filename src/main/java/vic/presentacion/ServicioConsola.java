package vic.presentacion;

import java.util.List;
import vic.dominio.Servicio;

public class ServicioConsola implements ServicioSalida {

    @Override
    public void show(List<Servicio> lista) {
        System.out.println("LISTA DE SERVICIOS");
        int contador = 0;
        for (Servicio servicio : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                               servicio.getCodigo() + ": " +
                               servicio.getNombre() + " " +
                               servicio.getProveedor());
        }
    }
}
