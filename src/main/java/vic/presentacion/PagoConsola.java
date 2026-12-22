package vic.presentacion;

import java.util.List;
import vic.dominio.Pago;

public class PagoConsola implements PagoSalida {

    @Override
    public void show(List<Pago> lista) {
        System.out.println("LISTA DE PAGOS");
        int contador = 0;
        for (Pago pago : lista) {
            contador++;
            System.out.println(" " + contador + ": " + pago.getCodigo() +
                               ": " + pago.getCodigoCliente() +
                               " - " + pago.getCodigoServicio() +
                               " - " + pago.getCodigoMetodoPago() +
                               " - " + pago.getMonto() +
                               " - " + pago.getFecha() +
                               " - " + pago.getEstado());
        }
    }
}
