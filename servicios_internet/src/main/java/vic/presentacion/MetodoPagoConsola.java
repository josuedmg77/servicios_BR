package vic.presentacion;

import java.util.List;
import vic.dominio.MetodoPago;

public class MetodoPagoConsola implements MetodoPagoSalida {

    @Override
    public void show(List<MetodoPago> lista) {
        System.out.println("LISTA DE METODOS DE PAGO");
        int contador = 0;
        for (MetodoPago metodoPago : lista) {
            contador++;
            System.out.println(" " + contador + ": " + metodoPago.getCodigo() +
                               ": " + metodoPago.getNombre() +
                               " - " + metodoPago.getDescripcion());
        }
    }
}
