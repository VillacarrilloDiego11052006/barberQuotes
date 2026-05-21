package Clases;

import BBDD.ConectorBD;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Usuario extends DBObject {

    public static final String TABLA = "usuario";
    public static final String ID = "idUsuario";
    public static final String NOMBRE_USUARIO = "nombreUsuario";
    public static final String CONTRASENA = "contrasena";
    public static final String ROL = "rol";
    public static final String FOTO_PERFIL = "fotoPerfil";

    private int idUsuario;
    private String nombreUsuario;
    private String contrasena;
    private String rol;
    private String fotoPerfil;

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombreUsuario, String contrasena, String rol, String fotoPerfil) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.fotoPerfil = fotoPerfil;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    @Override
    public int readUObject(ConectorBD con) throws Exception {
        Map<String, Object> row = con.selectById(TABLA, ID, this.idUsuario);

        if (row == null) {
            return -1;
        }

        cargarDesdeMapa(row);
        return 0;
    }

    @Override
    public int writeUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put(NOMBRE_USUARIO, nombreUsuario);
        data.put(CONTRASENA, contrasena);
        data.put(ROL, rol);
        data.put(FOTO_PERFIL, fotoPerfil);

        con.update(TABLA, ID, data, this.idUsuario);
        return 0;
    }

    @Override
    public int writeNewUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put(ID, idUsuario);
        data.put(NOMBRE_USUARIO, nombreUsuario);
        data.put(CONTRASENA, contrasena);
        data.put(ROL, rol);
        data.put(FOTO_PERFIL, fotoPerfil);

        int nuevoId = con.insert(TABLA, ID, data);
        this.idUsuario = nuevoId;

        return 0;
    }

    @Override
    public Object readNewUObject(ConectorBD con) throws Exception {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(this.idUsuario);
        usuario.readUObject(con);
        return usuario;
    }

    @Override
    public List<Object> readUObjects(ConectorBD con) throws Exception {
        List<Object> usuarios = new ArrayList<>();
        List<Map<String, Object>> rows = con.selectAll(TABLA);

        for (Map<String, Object> row : rows) {
            Usuario usuario = new Usuario();
            usuario.cargarDesdeMapa(row);
            usuarios.add(usuario);
        }

        return usuarios;
    }

    @Override
    public int deleteUObject(ConectorBD con) throws Exception {
        con.delete(TABLA, ID, this.idUsuario);
        return 0;
    }

    @Override
    public void setUValueAt(int index, Object value) throws Exception {
        switch (index) {
            case 1:
                this.nombreUsuario = value.toString();
                break;
            case 2:
                this.contrasena = value.toString();
                break;
            case 3:
                this.rol = value.toString();
                break;
            case 4:
                this.fotoPerfil = value != null ? value.toString() : null;
                break;
            default:
                throw new Exception("Columna no encontrada en Usuario.");
        }
    }

    @Override
    public int getNextUId(ConectorBD con) throws Exception {
        return con.getNextId(TABLA, ID);
    }

    private void cargarDesdeMapa(Map<String, Object> row) {
        this.idUsuario = row.get(ID) != null ? Integer.parseInt(row.get(ID).toString()) : 0;
        this.nombreUsuario = row.get(NOMBRE_USUARIO) != null ? row.get(NOMBRE_USUARIO).toString() : null;
        this.contrasena = row.get(CONTRASENA) != null ? row.get(CONTRASENA).toString() : null;
        this.rol = row.get(ROL) != null ? row.get(ROL).toString() : null;
        this.fotoPerfil = row.get(FOTO_PERFIL) != null ? row.get(FOTO_PERFIL).toString() : null;
    }

    @Override
    public String toString() {
        return idUsuario + " - " + nombreUsuario + " (" + rol + ")";
    }
}
