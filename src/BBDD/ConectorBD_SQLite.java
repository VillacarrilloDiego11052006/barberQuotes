package BBDD;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Reader;
import java.sql.*;
import org.apache.ibatis.jdbc.ScriptRunner;

public class ConectorBD_SQLite extends ConectorBD {

    private static final String SCRIPT_BORRAR = "scripts/borrarBarber.sqlite";
    private static final String SCRIPT_CREAR = "scripts/crearBarber.sqlite";

    protected ConectorBD_SQLite(String nombreBD) throws Exception {
        this.nombreBD = nombreBD;

        java.io.File archivoSQLite = new java.io.File(this.nombreBD);
        System.out.println("SQLITE USADA EN ESTA CONEXIÓN: " + archivoSQLite.getAbsolutePath());

        Class.forName("org.sqlite.JDBC");

        this.con = DriverManager.getConnection("jdbc:sqlite:" + this.nombreBD);
        this.con.setAutoCommit(true);
        this.consulta = con.createStatement();

        // Si la base de datos está ocupada o bloqueada, espera hasta 10 segundos antes de dar error
        this.consulta.execute("PRAGMA busy_timeout = 10000");
        // Hace que SQLite respete las relaciones entre tablas
        this.consulta.execute("PRAGMA foreign_keys = ON");

        this.tipo = ConectorBD.TIPO_SQLITE;
    }

    @Override
    public void crearBD() throws Exception {
        System.out.println("Working Directory = " + System.getProperty("user.dir"));

        ScriptRunner sr = new ScriptRunner(con);

        System.out.println("Script a ejecutar SQLite: " + System.getProperty("user.dir") + "/" + SCRIPT_CREAR);

        Reader reader = new BufferedReader(
                new FileReader(System.getProperty("user.dir") + "/" + SCRIPT_CREAR)
        );

        sr.runScript(reader);
    }

    @Override
    public void borrarBD() throws Exception {
        System.out.println("Working Directory = " + System.getProperty("user.dir"));

        ScriptRunner sr = new ScriptRunner(con);

        System.out.println("Script a ejecutar SQLite: " + System.getProperty("user.dir") + "/" + SCRIPT_BORRAR);

        Reader reader = new BufferedReader(
                new FileReader(System.getProperty("user.dir") + "/" + SCRIPT_BORRAR)
        );

        sr.runScript(reader);
    }

    @Override
    public String toString() {
        return "ConectorBD tipo " + ConectorBD.TIPO_SQLITE + ". BD: " + this.nombreBD;
    }
}
