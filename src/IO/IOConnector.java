package IO;

import java.util.ArrayList;

/**
 * Esta clase permite leer y escribir ficheros de manera remota
 *
 * @author jaime
 */
public abstract class IOConnector {

    public static final String TIPO_SFTP_JSCH = "JSCH";
    public static final String TIPO_VFS = "VFS";
    public static final String[] TIPOS = {TIPO_SFTP_JSCH, TIPO_VFS};

    protected String server;
    protected String user;
    protected String password;
    protected int port;
    protected boolean isConnected = false;
    protected String tipo;

    /**
     * Método factoría para crear objetos IOConnector
     *
     * @param type Debe ser un tipo soportado por esta clase
     * @param server IP o nombre del servidor.
     * @param user Usuario
     * @param password Contraseña
     * @param port Puerto de la conexión
     * @return Devuelve un objetos instanciado con el tipo de conector correcto.
     * Polimorfismo.
     */
    public static IOConnector Factory(String type, String server, String user, String password, int port) {
        IOConnector con = null;
        switch (type) {
            case TIPO_SFTP_JSCH:
                con = new IOConnectorJsch(server, user, password, port);
                break;
            case TIPO_VFS:
                con = new IOConnectorVFS(server, user, password, port);
                break;
            default:
                System.out.println("IOConnector: Tipo no soportado: " + type);
                break;
        }
        return con;
    }

    public String getType() {
        return tipo;
    }

    /**
     * Sube un fichero al servidor remoto.
     *
     * @param rutaLocal Ruta local del fichero
     * @param rutaRemota Ruta remota del fichero
     * @throws java.lang.Exception
     */
    abstract public void upload(String rutaLocal, String rutaRemota) throws Exception;

    /**
     * Desgarga un fichero del servidor remoto.
     *
     * @param rutaRemota Ruta remota del fichero
     * @param rutaLocal Ruta local del fichero
     * @throws java.lang.Exception
     */
    abstract public void download(String rutaRemota, String rutaLocal) throws Exception;

    /**
     * Subida masiva de archivos a un servidor.
     *
     * @param rutasLocales Array con todas las rutas locales
     * @param rutasRemotas Array con todas las rutas remotas
     * @throws Exception
     */
    public void masiveUpload(ArrayList<String> rutasLocales, ArrayList<String> rutasRemotas) throws Exception {
        if (rutasLocales == null || rutasRemotas == null) {
            throw new Exception("Algún array es nulo");
        }
        if (rutasLocales.size() != rutasRemotas.size()) {
            throw new Exception("Los tamaños de los array de rutas difiere");
        }
        for (int i = 0; i < rutasLocales.size(); i++) {
            this.upload(rutasLocales.get(i), rutasRemotas.get(i));
        }
    }

    /**
     * Descarga masiva de archivos de un servidor
     *
     * @param rutasRemotas Array con todas las rutas remotas
     * @param rutasLocales Array con todas las rutas locales
     * @throws Exception
     */
    public void masiveDownload(ArrayList<String> rutasRemotas, ArrayList<String> rutasLocales) throws Exception {
        if (rutasLocales == null || rutasRemotas == null) {
            throw new Exception("Algún array es nulo");
        }
        if (rutasLocales.size() != rutasRemotas.size()) {
            throw new Exception("Los tamaños de los array de rutas difiere");
        }
        for (int i = 0; i < rutasLocales.size(); i++) {
            this.download(rutasRemotas.get(i), rutasLocales.get(i));
        }
    }

    /**
     * Inicializa la conexión
     *
     * @throws Exception
     */
    abstract public void connect() throws Exception;

    /**
     * Cierra las conexiones.
     *
     * @throws Exception
     */
    abstract public void close() throws Exception;

    /**
     * Comprueba si la conexión está establecida o no.
     *
     * @return Devuelve true si la conexión está activa o false en caso
     * contrario.
     */
    public boolean isIsConnected() {
        return isConnected;
    }

}
