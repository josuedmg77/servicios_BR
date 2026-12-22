package vic.dominio;

public class Proveedor {

    // Atributos
    private String codigo;
    private String nombre;
    private String telefono;
    private String ciudad;

    // Constructor
    public Proveedor(
            String codigo,
            String nombre,
            String telefono,
            String ciudad) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.telefono = telefono;
        this.ciudad = ciudad;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCiudad() {
        return ciudad;
    }
}
