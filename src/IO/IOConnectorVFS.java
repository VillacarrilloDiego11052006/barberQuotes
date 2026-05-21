/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package IO;

import java.io.File;
import java.net.URI;
import org.apache.commons.vfs2.FileObject;
import org.apache.commons.vfs2.FileSystemException;
import org.apache.commons.vfs2.FileSystemManager;
import org.apache.commons.vfs2.FileSystemOptions;
import org.apache.commons.vfs2.Selectors;
import org.apache.commons.vfs2.VFS;
import org.apache.commons.vfs2.impl.StandardFileSystemManager;
import org.apache.commons.vfs2.provider.UriParser;
import org.apache.commons.vfs2.provider.sftp.SftpFileSystemConfigBuilder;

/**
 *
 * @author jaime
 */
public class IOConnectorVFS extends IOConnector {

    private final StandardFileSystemManager manager = new StandardFileSystemManager();

    /**
     * Constructor de un conector VFS (SFTP)
     *
     * @param server IP o nombre del servidor
     * @param user usuario
     * @param password contraeña
     * @param port número de puerto a usar (SFTP)
     */
    IOConnectorVFS(java.lang.String server, java.lang.String user, java.lang.String password, int port) {
        this.server = server;
        this.password = password;
        this.user = user;
        this.port = port;
        this.tipo = IOConnector.TIPO_VFS;

    }

    @Override
    public void connect() throws Exception {
        manager.init();
        this.isConnected = true;

    }

    @Override
    public void close() throws Exception {
        manager.close();
        this.isConnected = false;
    }

    @Override
    public void upload(String rutaLocal, String rutaRemota) throws Exception {

        File ficheroLocal = new File(rutaLocal);
        FileObject local = manager.resolveFile(ficheroLocal.getAbsolutePath());

        String rutaRemotaNormalizada = rutaRemota.startsWith("/") ? rutaRemota : "/" + rutaRemota;
        String uri = new URI("sftp", user + ":" + password, server, port, rutaRemotaNormalizada, null, null).toString();

        FileObject remote = manager.resolveFile(uri, createDefaultOptions());

        remote.copyFrom(local, Selectors.SELECT_SELF);

        local.close();
        remote.close();
    }

    @Override
    public void download(String rutaRemota, String rutaLocal) throws Exception {

        File ficheroLocal = new File(rutaLocal);

        File carpetaPadre = ficheroLocal.getParentFile();
        if (carpetaPadre != null && !carpetaPadre.exists()) {
            carpetaPadre.mkdirs();
        }

        FileObject local = manager.resolveFile(ficheroLocal.getAbsolutePath());

        String rutaRemotaNormalizada = rutaRemota.startsWith("/") ? rutaRemota : "/" + rutaRemota;
        String uriRemota = "sftp://" + user + ":" + password + "@" + server + ":" + port + rutaRemotaNormalizada;

        FileObject remote = manager.resolveFile(uriRemota, createDefaultOptions());

        local.copyFrom(remote, Selectors.SELECT_SELF);

        local.close();
        remote.close();
    }

    public static String createConnectionString(String hostName, int port, String username, String password, String remoteFilePath) {
        return "sftp://" + username + ":" + password + "@" + hostName + ":" + port + "/" + remoteFilePath;
    }

    /**
     * Method to setup default SFTP config
     *
     * @return the FileSystemOptions object containing the specified
     * configuration options
     * @throws FileSystemException
     */
    public static FileSystemOptions createDefaultOptions() throws FileSystemException {
        // Create SFTP options
        FileSystemOptions opts = new FileSystemOptions();

        // SSH Key checking
        SftpFileSystemConfigBuilder.getInstance().setStrictHostKeyChecking(opts, "no");
        SftpFileSystemConfigBuilder.getInstance().setIdentities(opts, new File[0]);

        /*
         * Using the following line will cause VFS to choose File System's Root
         * as VFS's root. If I wanted to use User's home as VFS's root then set
         * 2nd method parameter to "true"
         */
        // Root directory set to user home
        SftpFileSystemConfigBuilder.getInstance().setUserDirIsRoot(opts, false);

        // Timeout is count by Milliseconds
        //SftpFileSystemConfigBuilder.getInstance().setTimeout(opts, Integer.valueOf(10000));
        return opts;
    }

}
