package vic.infraestructura;

import java.util.List;
import vic.dominio.MetodoPago;

public interface MetodoPagoRepositorio {

    public List<MetodoPago> getAll();

}
