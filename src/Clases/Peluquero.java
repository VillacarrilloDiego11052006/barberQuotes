/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import BBDD.ConectorBD;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Peluquero extends DBObject {

    public static final String TABLA = "peluquero";
    public static final String ID = "idPeluquero";
    public static final String NOMBRE = "nombre";
    public static final String APELLIDOS = "apellidos";
    public static final String TELEFONO = "telefono";
    public static final String EMAIL = "email";
    public static final String ESPECIALIDAD = "especialidad";
    public static final String FOTO = "foto";
    public static final String ID_USUARIO = "idUsuario";

    private int idPeluquero;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String email;
    private String especialidad;
    private String foto;
    private int idUsuario;

    public Peluquero() {
    }

    public Peluquero(int idPeluquero, String nombre, String apellidos, String telefono,
            String email, String especialidad, String foto, int idUsuario) {
        this.idPeluquero = idPeluquero;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.email = email;
        this.especialidad = especialidad;
        this.foto = foto;
        this.idUsuario = idUsuario;
    }

    public int getIdPeluquero() {
        return idPeluquero;
    }

    public void setIdPeluquero(int idPeluquero) {
        this.idPeluquero = idPeluquero;
    }
    
    public void setNombre(String nombre) {
    this.nombre = nombre;
}

public void setApellidos(String apellidos) {
    this.apellidos = apellidos;
}

public void setTelefono(String telefono) {
    this.telefono = telefono;
}

public void setEmail(String email) {
    this.email = email;
}

public void setEspecialidad(String especialidad) {
    this.especialidad = especialidad;
}

public void setFoto(String foto) {
    this.foto = foto;
}

public void setIdUsuario(int idUsuario) {
    this.idUsuario = idUsuario;
}

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getFoto() {
        return foto;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    @Override
    public int readUObject(ConectorBD con) throws Exception {
        Map<String, Object> row = con.selectById(TABLA, ID, this.idPeluquero);

        if (row == null) {
            return -1;
        }

        cargarDesdeMapa(row);
        return 0;
    }

    @Override
    public int writeUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put(NOMBRE, nombre);
        data.put(APELLIDOS, apellidos);
        data.put(TELEFONO, telefono);
        data.put(EMAIL, email);
        data.put(ESPECIALIDAD, especialidad);
        data.put(FOTO, foto);
        data.put(ID_USUARIO, idUsuario);

        con.update(TABLA, ID, data, this.idPeluquero);
        return 0;
    }

    @Override
    public int writeNewUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put(ID, idPeluquero);
        data.put(NOMBRE, nombre);
        data.put(APELLIDOS, apellidos);
        data.put(TELEFONO, telefono);
        data.put(EMAIL, email);
        data.put(ESPECIALIDAD, especialidad);
        data.put(FOTO, foto);
        data.put(ID_USUARIO, idUsuario);

        int nuevoId = con.insert(TABLA, ID, data);
        this.idPeluquero = nuevoId;

        return 0;
    }

    @Override
    public Object readNewUObject(ConectorBD con) throws Exception {
        Peluquero peluquero = new Peluquero();
        peluquero.setIdPeluquero(this.idPeluquero);
        peluquero.readUObject(con);
        return peluquero;
    }

    @Override
    public List<Object> readUObjects(ConectorBD con) throws Exception {
        List<Object> peluqueros = new ArrayList<>();
        List<Map<String, Object>> rows = con.selectAll(TABLA);

        for (Map<String, Object> row : rows) {
            Peluquero peluquero = new Peluquero();
            peluquero.cargarDesdeMapa(row);
            peluqueros.add(peluquero);
        }

        return peluqueros;
    }

    @Override
    public int deleteUObject(ConectorBD con) throws Exception {
        con.delete(TABLA, ID, this.idPeluquero);
        return 0;
    }

    @Override
    public void setUValueAt(int index, Object value) throws Exception {
        switch (index) {
            case 1:
                this.nombre = value.toString();
                break;
            case 2:
                this.apellidos = value.toString();
                break;
            case 3:
                this.telefono = value.toString();
                break;
            case 4:
                this.email = value.toString();
                break;
            case 5:
                this.especialidad = value.toString();
                break;
            case 6:
                this.foto = value != null ? value.toString() : null;
                break;
            case 7:
                this.idUsuario = Integer.parseInt(value.toString());
                break;
            default:
                throw new Exception("Columna no encontrada en Peluquero.");
        }
    }

    @Override
    public int getNextUId(ConectorBD con) throws Exception {
        return con.getNextId(TABLA, ID);
    }

    private void cargarDesdeMapa(Map<String, Object> row) {
        this.idPeluquero = row.get(ID) != null ? Integer.parseInt(row.get(ID).toString()) : 0;
        this.nombre = row.get(NOMBRE) != null ? row.get(NOMBRE).toString() : null;
        this.apellidos = row.get(APELLIDOS) != null ? row.get(APELLIDOS).toString() : null;
        this.telefono = row.get(TELEFONO) != null ? row.get(TELEFONO).toString() : null;
        this.email = row.get(EMAIL) != null ? row.get(EMAIL).toString() : null;
        this.especialidad = row.get(ESPECIALIDAD) != null ? row.get(ESPECIALIDAD).toString() : null;
        this.foto = row.get(FOTO) != null ? row.get(FOTO).toString() : null;
        this.idUsuario = row.get(ID_USUARIO) != null ? Integer.parseInt(row.get(ID_USUARIO).toString()) : 0;
    }

    @Override
    public String toString() {
        return idPeluquero + " - " + nombre + " " + apellidos;
    }
}
