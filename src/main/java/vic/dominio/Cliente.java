package vic.dominio;

public class Cliente {

    // Atributos
    private String cedula;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;

    // Constructor
    public Cliente(
            String cedula,
            String nombre,
            String apellido,
            String telefono,
            String correo) {

        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Getters
    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }
}
