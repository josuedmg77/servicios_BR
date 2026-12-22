
package vic.dominio;

public class Configuracion {

    // Atributos
    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    // Constructor sin base de datos (lo usan las pruebas)
    public Configuracion(String tipoArchivo, String nombreArchivo, String tipoSalida,
            String nombreArchivoHTML, String nombrePlantillaHTML) {
        this(tipoArchivo, nombreArchivo, tipoSalida, nombreArchivoHTML, nombrePlantillaHTML, "", "", "");
    }

    // Constructor
    public Configuracion(
            String tipoArchivo,
            String nombreArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML,
            String DB_Database,
            String DB_User,
            String DB_Password) {

        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Getters
    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoSalida() {
        return tipoSalida;
    }

    public String getNombreArchivoHTML() {
        return nombreArchivoHTML;
    }

    public String getNombrePlantillaHTML() {
        return nombrePlantillaHTML;
    }

    public String getDB_Database() {
        return DB_Database;
    }

    public String getDB_User() {
        return DB_User;
    }

    public String getDB_Password() {
        return DB_Password;
    }
}
