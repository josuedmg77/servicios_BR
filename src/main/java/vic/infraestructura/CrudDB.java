package vic.infraestructura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import vic.dominio.Configuracion;

// Grabar, actualizar, borrar y leer en cualquiera de las 6 tablas.
// La primera columna de cada tabla es la clave (código o cédula).
public class CrudDB {
    private final Configuracion config;
    private final String tabla;
    private final List<String> columnas = new ArrayList<>();

    public CrudDB(Configuracion config, String tabla) throws SQLException {
        this.config = config;
        this.tabla = tabla;
        try (Connection c = abrir();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM " + tabla + " LIMIT 0")) {
            ResultSetMetaData datos = rs.getMetaData();
            for (int i = 1; i <= datos.getColumnCount(); i++) {
                columnas.add(datos.getColumnName(i));
            }
        }
    }

    private Connection abrir() throws SQLException {
        return DriverManager.getConnection(
                config.getDB_Database(), config.getDB_User(), config.getDB_Password());
    }

    private int ejecutar(String sql, List<String> valores) throws SQLException {
        try (Connection c = abrir(); PreparedStatement p = c.prepareStatement(sql)) {
            for (int i = 0; i < valores.size(); i++) {
                p.setString(i + 1, valores.get(i));
            }
            return p.executeUpdate();
        }
    }

    public List<String[]> listar() throws SQLException {
        List<String[]> filas = new ArrayList<>();
        try (Connection c = abrir();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM " + tabla + " ORDER BY " + columnas.get(0))) {
            while (rs.next()) {
                String[] fila = new String[columnas.size()];
                for (int i = 0; i < fila.length; i++) {
                    fila[i] = rs.getString(i + 1);
                }
                filas.add(fila);
            }
        }
        return filas;
    }

    // Devuelve false si no existe un registro con esa clave
    public boolean actualizar(List<String> valores) throws SQLException {
        List<String> cambios = new ArrayList<>();
        for (int i = 1; i < columnas.size(); i++) {
            cambios.add(columnas.get(i) + " = ?");
        }
        List<String> orden = new ArrayList<>(valores.subList(1, valores.size()));
        orden.add(valores.get(0));
        return ejecutar("UPDATE " + tabla + " SET " + String.join(", ", cambios)
                + " WHERE " + columnas.get(0) + " = ?", orden) > 0;
    }

    // Si la clave ya existe actualiza; si no, crea el registro
    public void grabar(List<String> valores) throws SQLException {
        if (!actualizar(valores)) {
            ejecutar("INSERT INTO " + tabla + " VALUES ("
                    + String.join(", ", java.util.Collections.nCopies(valores.size(), "?")) + ")", valores);
        }
    }

    public boolean borrar(String clave) throws SQLException {
        return ejecutar("DELETE FROM " + tabla + " WHERE " + columnas.get(0) + " = ?",
                List.of(clave)) > 0;
    }
}
