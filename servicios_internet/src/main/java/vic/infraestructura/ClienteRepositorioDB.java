package vic.infraestructura;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import vic.dominio.Cliente;

public class ClienteRepositorioDB implements ClienteRepositorio {
    // Atributos
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    // Constructor
    public ClienteRepositorioDB(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Métodos
    @Override
    public List<Cliente> getAll() {
        try (Connection conexion = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
             Statement sentencia = conexion.createStatement();
             ResultSet rs = sentencia.executeQuery("SELECT * FROM clientes")) {

            List<Cliente> lista = new ArrayList<>();
            while (rs.next()) {
                lista.add(new Cliente(
                        rs.getString("cedula"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("telefono"),
                        rs.getString("correo")));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura base de datos: ", e);
        }
    }
}
