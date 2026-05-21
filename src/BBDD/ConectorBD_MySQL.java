package BBDD;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Reader;
import java.sql.DriverManager;
import org.apache.ibatis.jdbc.ScriptRunner;

public class ConectorBD_MySQL extends ConectorBD {

    private static final String SCRIPT_BORRAR = "scripts/borrarBarber.sql";
    private static final String SCRIPT_CREAR = "scripts/crearBarber.sql";

    protected ConectorBD_MySQL(String nombreBD, String urlServidor, int puerto, String usuario, String password) throws Exception {

        this.nombreBD = nombreBD;

        String sURL = "jdbc:mysql://" + urlServidor + ":" + puerto + "/" + nombreBD;

        System.out.println("ConectorBD_MySQL: Cadena conexión: " + sURL);

        con = DriverManager.getConnection(sURL, usuario, password);
        System.out.println("BD conectada realmente: " + con.getCatalog());
        this.consulta = con.createStatement();
        this.tipo = ConectorBD.TIPO_MYSQL;
    }

    @Override
    public void crearBD() throws Exception {
        System.out.println("Working Directory = " + System.getProperty("user.dir"));

        ScriptRunner sr = new ScriptRunner(con);
        sr.setLogWriter(null);

        String ruta = System.getProperty("user.dir") + "/" + SCRIPT_CREAR;
        System.out.println("Script a ejecutar MySQL: " + ruta);

        Reader reader = new BufferedReader(new FileReader(ruta));
        sr.runScript(reader);
    }

    @Override
    public void borrarBD() throws Exception {
        System.out.println("Working Directory = " + System.getProperty("user.dir"));

        ScriptRunner sr = new ScriptRunner(con);
        sr.setLogWriter(null);

        String ruta = System.getProperty("user.dir") + "/" + SCRIPT_BORRAR;
        System.out.println("Script a ejecutar MySQL: " + ruta);

        Reader reader = new BufferedReader(new FileReader(ruta));
        sr.runScript(reader);
    }
}
