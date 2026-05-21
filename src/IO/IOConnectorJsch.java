/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package IO;

import com.jcraft.jsch.*;

/**
 *
 * @author jaime
 */
public class IOConnectorJsch extends IOConnector {

    private Session session = null; //sesión de la conexión.
    private ChannelSftp c = null; //canal SFTP

    /**
     * Constructor de un conector JSCH (SFTP)
     *
     * @param server IP o nombre del servidor
     * @param user usuario
     * @param password contraeña
     * @param port número de puerto a usar (SFTP
     */
    IOConnectorJsch(java.lang.String server, java.lang.String user, java.lang.String password, int port) {
        this.server = server;
        this.password = password;
        this.user = user;
        this.port = port;
        this.tipo = IOConnector.TIPO_SFTP_JSCH;

    }

    @Override
    public void connect() throws Exception {
        String khfile = "~/.ssh/known_hosts";
        //String identityfile = "~/.ssh/id_rsa";
        JSch jsch = new JSch();
        session = jsch.getSession(this.user, this.server, this.port);
        session.setPassword(this.password);
        jsch.setKnownHosts(khfile);
        // jsch.addIdentity(identityfile);
        java.util.Properties config = new java.util.Properties();
        config.put("StrictHostKeyChecking", "no");
        session.setConfig(config);
        session.connect();

        Channel channel = session.openChannel("sftp");
        channel.connect();
        c = (ChannelSftp) channel;
        this.isConnected=true;

    }

    @Override
    public void close() throws Exception {
        c.disconnect();
        session.disconnect();
        this.isConnected=false;
    }

    @Override
    public void upload(String rutaLocal, String rutaRemota) throws Exception {
        c.put(rutaLocal, rutaRemota);
        System.out.println("File Uploaded");
    }

    @Override
    public void download(String rutaRemota, String rutaLocal) throws Exception {
        c.get(rutaRemota, rutaLocal);
        System.out.println("File downloaded");
    }

}
