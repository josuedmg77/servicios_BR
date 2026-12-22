package vic.dominio;

public class Pago {

    // Atributos
    private String codigo;
    private String codigoCliente;
    private String codigoServicio;
    private String codigoMetodoPago;
    private double monto;
    private String fecha;
    private String estado;

    // Constructor
    public Pago(
            String codigo,
            String codigoCliente,
            String codigoServicio,
            String codigoMetodoPago,
            double monto,
            String fecha,
            String estado) {

        this.codigo = codigo;
        this.codigoCliente = codigoCliente;
        this.codigoServicio = codigoServicio;
        this.codigoMetodoPago = codigoMetodoPago;
        this.monto = monto;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public String getCodigoServicio() {
        return codigoServicio;
    }

    public String getCodigoMetodoPago() {
        return codigoMetodoPago;
    }

    public double getMonto() {
        return monto;
    }

    public String getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }
}
