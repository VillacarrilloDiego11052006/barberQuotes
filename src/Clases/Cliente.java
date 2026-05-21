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

public class Cliente extends DBObject {

    public static final String TABLA = "cliente";
    public static final String ID = "idCliente";
    public static final String NOMBRE = "nombre";
    public static final String APELLIDOS = "apellidos";
    public static final String DNI = "dni";
    public static final String TELEFONO = "telefono";
    public static final String EMAIL = "email";
    public static final String ID_USUARIO = "idUsuario";
    public static final String FOTO = "foto";

    private int idCliente;
    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int idUsuario;
    private String foto;

    private static final String FOTO_POR_DEFECTO_CLIENTE = "/var/www/html/dgaresc1105/barber/imagenes/imagenPorDefectoCliente.png";

    public Cliente() {
    }

    public Cliente(int idCliente, String nombre, String apellidos, String dni,
            String telefono, String email, int idUsuario) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.idUsuario = idUsuario;
        this.foto = FOTO_POR_DEFECTO_CLIENTE;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    @Override
    public int readUObject(ConectorBD con) throws Exception {
        Map<String, Object> row = con.selectById(TABLA, ID, this.idCliente);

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
        data.put(DNI, dni);
        data.put(TELEFONO, telefono);
        data.put(EMAIL, email);
        data.put(ID_USUARIO, idUsuario);
        data.put(FOTO, foto);

        con.update(TABLA, ID, data, this.idCliente);
        return 0;
    }

    @Override
    public int writeNewUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();

        data.put(NOMBRE, nombre);
        data.put(APELLIDOS, apellidos);
        data.put(DNI, dni);
        data.put(TELEFONO, telefono);
        data.put(EMAIL, email);
        data.put(ID_USUARIO, idUsuario);

        if (foto == null || foto.trim().isEmpty() || foto.equalsIgnoreCase("null")) {
            data.put(FOTO, FOTO_POR_DEFECTO_CLIENTE);
        } else {
            data.put(FOTO, foto);
        }

        int nuevoId = con.insert(TABLA, ID, data);

        /*
     * En SQLite puede ocurrir que el INSERT se haga bien,
     * pero el ConectorBD no devuelva el ID autogenerado.
     * Como idUsuario es UNIQUE en cliente, buscamos el cliente insertado por idUsuario.
         */
        if (nuevoId <= 0) {
            nuevoId = buscarIdClientePorUsuario(con, this.idUsuario);
        }

        if (nuevoId <= 0) {
            throw new Exception("El cliente se ha insertado, pero no se ha podido recuperar su ID.");
        }

        this.idCliente = nuevoId;

        return nuevoId;
    }

    @Override
    public Object readNewUObject(ConectorBD con) throws Exception {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(this.idCliente);
        cliente.readUObject(con);
        return cliente;
    }

    @Override
    public List<Object> readUObjects(ConectorBD con) throws Exception {
        List<Object> clientes = new ArrayList<>();
        List<Map<String, Object>> rows = con.selectAll(TABLA);

        for (Map<String, Object> row : rows) {
            Cliente cliente = new Cliente();
            cliente.cargarDesdeMapa(row);
            clientes.add(cliente);
        }

        return clientes;
    }

    @Override
    public int deleteUObject(ConectorBD con) throws Exception {
        con.delete(TABLA, ID, this.idCliente);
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
                this.dni = value.toString();
                break;
            case 4:
                this.telefono = value.toString();
                break;
            case 5:
                this.email = value.toString();
                break;
            case 6:
                this.foto = value != null ? value.toString() : FOTO_POR_DEFECTO_CLIENTE;
                break;
            case 7:
                this.idUsuario = Integer.parseInt(value.toString());
                break;
            default:
                throw new Exception("Columna no encontrada en Cliente.");
        }
    }

    @Override
    public int getNextUId(ConectorBD con) throws Exception {
        return con.getNextId(TABLA, ID);
    }

    private void cargarDesdeMapa(Map<String, Object> row) {
        this.idCliente = row.get(ID) != null ? Integer.parseInt(row.get(ID).toString()) : 0;
        this.nombre = row.get(NOMBRE) != null ? row.get(NOMBRE).toString() : null;
        this.apellidos = row.get(APELLIDOS) != null ? row.get(APELLIDOS).toString() : null;
        this.dni = row.get(DNI) != null ? row.get(DNI).toString() : null;
        this.telefono = row.get(TELEFONO) != null ? row.get(TELEFONO).toString() : null;
        this.email = row.get(EMAIL) != null ? row.get(EMAIL).toString() : null;
        this.idUsuario = row.get(ID_USUARIO) != null ? Integer.parseInt(row.get(ID_USUARIO).toString()) : 0;
        this.foto = row.get(FOTO) != null ? row.get(FOTO).toString() : FOTO_POR_DEFECTO_CLIENTE;
    }

    @Override
    public String toString() {
        return idCliente + " - " + nombre + " " + apellidos;
    }

    private int buscarIdClientePorUsuario(ConectorBD con, int idUsuarioBuscado) {
        try {
            List<Map<String, Object>> filas = con.selectAll(TABLA);

            for (Map<String, Object> fila : filas) {
                Object valorIdUsuario = fila.get(ID_USUARIO);

                if (valorIdUsuario != null
                        && Integer.parseInt(valorIdUsuario.toString()) == idUsuarioBuscado) {

                    Object valorIdCliente = fila.get(ID);

                    if (valorIdCliente != null) {
                        return Integer.parseInt(valorIdCliente.toString());
                    }
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return -1;
    }
}
