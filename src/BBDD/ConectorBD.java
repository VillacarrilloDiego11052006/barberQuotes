package BBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class ConectorBD {

    public static final String TIPO_MYSQL = "MySQL";
    public static final String TIPO_SQLITE = "SQLITE";
    public static final String[] TIPOS = {TIPO_MYSQL, TIPO_SQLITE};

    protected String nombreBD = null;
    protected Connection con;
    public Statement consulta;
    protected String tipo;

    public static ConectorBD crearConectorBD(String tipo, String nombreBD, String urlServidor, int puerto, String usuario, String password) {
        ConectorBD conector = null;

        try {
            switch (tipo) {
                case TIPO_MYSQL:
                    conector = new ConectorBD_MySQL(nombreBD, urlServidor, puerto, usuario, password);
                    break;
                case TIPO_SQLITE:
                    conector = new ConectorBD_SQLite(nombreBD);
                    break;
                default:
                    System.out.println("Tipo no reconocido: " + tipo);
                    break;
            }
        } catch (Exception e) {
            System.out.println(e);
            conector = null;
        }

        return conector;
    }

    public void cerrar() {
        try {
            if (this.consulta != null && !this.consulta.isClosed()) {
                this.consulta.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(ConectorBD.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            if (this.con != null && !this.con.isClosed()) {
                this.con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(ConectorBD.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public abstract void crearBD() throws Exception;

    public abstract void borrarBD() throws Exception;

    public void reiniciarBD() throws Exception {
        this.borrarBD();
        this.crearBD();
    }

    public Connection getCon() {
        return this.con;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void clear() throws SQLException {
        if (this.consulta != null && !this.consulta.isClosed()) {
            this.consulta.close();
        }
    }

    public int insert(String tabla, String campoId, Map<String, Object> data) throws Exception {
        StringJoiner campos = new StringJoiner(", ");
        StringJoiner parametros = new StringJoiner(", ");

        for (String key : data.keySet()) {
            campos.add(key);
            parametros.add("?");
        }

        String sql = "INSERT INTO " + tabla + " (" + campos + ") VALUES (" + parametros + ")";
        int idGenerado = -1;

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            con.setAutoCommit(false);

            int index = 1;
            for (Map.Entry<String, Object> kv : data.entrySet()) {
                Object value;

                if (kv.getKey().equals(campoId)) {
                    value = getNextId(tabla, campoId);
                    idGenerado = (int) value;
                } else {
                    value = kv.getValue();
                }

                stmt.setObject(index++, value);
            }

            stmt.executeUpdate();
            con.commit();

        } catch (SQLException ex) {
            con.rollback();
            throw ex;
        } finally {
            con.setAutoCommit(true);
        }

        return idGenerado;
    }

    public int update(String tabla, String campoId, Map<String, Object> data, int id) throws Exception {
        StringJoiner setClause = new StringJoiner(", ");

        for (String key : data.keySet()) {
            setClause.add(key + "=?");
        }

        String sql = "UPDATE " + tabla + " SET " + setClause + " WHERE " + campoId + "=?";
        int filasAfectadas;

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            int index = 1;

            for (Map.Entry<String, Object> kv : data.entrySet()) {
                stmt.setObject(index++, kv.getValue());
            }

            stmt.setObject(index, id);
            filasAfectadas = stmt.executeUpdate();
        }

        return filasAfectadas;
    }

    public int delete(String tabla, String campoId, int id) throws Exception {
        String sql = "DELETE FROM " + tabla + " WHERE " + campoId + "=?";
        int filasAfectadas;

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            filasAfectadas = stmt.executeUpdate();
        }

        return filasAfectadas;
    }

    public Map<String, Object> selectById(String tabla, String campoId, int id) throws Exception {
        String sql = "SELECT * FROM " + tabla + " WHERE " + campoId + "=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> fila = new HashMap<>();
                    ResultSetMetaData metaData = rs.getMetaData();
                    int columnCount = metaData.getColumnCount();

                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = metaData.getColumnName(i);
                        Object value = rs.getObject(i);
                        fila.put(columnName, value);
                    }

                    return fila;
                }
            }
        }

        return null;
    }

    public List<Map<String, Object>> selectAll(String tabla) throws Exception {
        String sql = "SELECT * FROM " + tabla;
        List<Map<String, Object>> lista = new ArrayList<>();

        try (PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> fila = new HashMap<>();

                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object value = rs.getObject(i);
                    fila.put(columnName, value);
                }

                lista.add(fila);
            }
        }

        return lista;
    }

    public ArrayList<Object> selectGroupBy(String tabla, String columna) throws Exception {
        String sql = "SELECT " + columna + " FROM " + tabla + " GROUP BY " + columna;
        ArrayList<Object> lista = new ArrayList<>();

        try (PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    lista.add(value);
                }
            }
        }

        return lista;
    }

    public int getNextId(String tabla, String campoId) throws Exception {
        int id = 1;
        String sql = "SELECT IFNULL(MAX(" + campoId + "),0)+1 AS nextId FROM " + tabla;

        try (PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                id = rs.getInt("nextId");
            }
        }

        return id;
    }

    public List<Map<String, Object>> executeQuery(String sql) throws Exception {
        List<Map<String, Object>> lista = new ArrayList<>();

        if (sql == null || !sql.trim().toUpperCase().startsWith("SELECT")) {
            throw new Exception("Solo se permiten consultas SELECT");
        }

        try (PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> fila = new HashMap<>();

                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnLabel(i);
                    Object value = rs.getObject(i);
                    fila.put(columnName, value);
                }

                lista.add(fila);
            }
        }

        return lista;
    }
}
