package vic.dominio;

public class MetodoPago {

    // Atributos
    private String codigo;
    private String nombre;
    private String descripcion;

    // Constructor
    public MetodoPago(
            String codigo,
            String nombre,
            String descripcion) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
