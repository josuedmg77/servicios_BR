package vic.infraestructura;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import vic.dominio.Pago;

public class PagoRepositorioDB implements PagoRepositorio {
    // Atributos
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    // Constructor
    public PagoRepositorioDB(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Métodos
    @Override
    public List<Pago> getAll() {
        try (Connection conexion = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
             Statement sentencia = conexion.createStatement();
             ResultSet rs = sentencia.executeQuery("SELECT * FROM pagos")) {

            List<Pago> lista = new ArrayList<>();
            while (rs.next()) {
                lista.add(new Pago(
                        rs.getString("codigo"),
                        rs.getString("codigo_cliente"),
                        rs.getString("codigo_servicio"),
                        rs.getString("codigo_metodo_pago"),
                        rs.getDouble("monto"),
                        rs.getString("fecha"),
                        rs.getString("estado")));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura base de datos: ", e);
        }
    }
}
