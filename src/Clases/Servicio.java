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

public class Servicio extends DBObject {

    public static final String TABLA = "servicio";
    public static final String ID = "idServicio";
    public static final String NOMBRE_SERVICIO = "nombreServicio";
    public static final String DURACION = "duracion";
    public static final String PRECIO = "precio";

    private int idServicio;
    private String nombreServicio;
    private int duracion;
    private double precio;

    public Servicio() {
    }

    public Servicio(int idServicio, String nombreServicio, int duracion, double precio) {
        this.idServicio = idServicio;
        this.nombreServicio = nombreServicio;
        this.duracion = duracion;
        this.precio = precio;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public int readUObject(ConectorBD con) throws Exception {
        Map<String, Object> row = con.selectById(TABLA, ID, this.idServicio);

        if (row == null) {
            return -1;
        }

        cargarDesdeMapa(row);
        return 0;
    }

    @Override
    public int writeUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put(NOMBRE_SERVICIO, nombreServicio);
        data.put(DURACION, duracion);
        data.put(PRECIO, precio);

        con.update(TABLA, ID, data, this.idServicio);
        return 0;
    }

    @Override
    public int writeNewUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put(ID, idServicio);
        data.put(NOMBRE_SERVICIO, nombreServicio);
        data.put(DURACION, duracion);
        data.put(PRECIO, precio);

        int nuevoId = con.insert(TABLA, ID, data);
        this.idServicio = nuevoId;

        return 0;
    }

    @Override
    public Object readNewUObject(ConectorBD con) throws Exception {
        Servicio servicio = new Servicio();
        servicio.setIdServicio(this.idServicio);
        servicio.readUObject(con);
        return servicio;
    }

    @Override
    public List<Object> readUObjects(ConectorBD con) throws Exception {
        List<Object> servicios = new ArrayList<>();
        List<Map<String, Object>> rows = con.selectAll(TABLA);

        for (Map<String, Object> row : rows) {
            Servicio servicio = new Servicio();
            servicio.cargarDesdeMapa(row);
            servicios.add(servicio);
        }

        return servicios;
    }

    @Override
    public int deleteUObject(ConectorBD con) throws Exception {
        con.delete(TABLA, ID, this.idServicio);
        return 0;
    }

    @Override
    public void setUValueAt(int index, Object value) throws Exception {
        switch (index) {
            case 1:
                this.nombreServicio = value.toString();
                break;
            case 2:
                this.duracion = Integer.parseInt(value.toString());
                break;
            case 3:
                this.precio = Double.parseDouble(value.toString());
                break;
            default:
                throw new Exception("Columna no encontrada en Servicio.");
        }
    }

    @Override
    public int getNextUId(ConectorBD con) throws Exception {
        return con.getNextId(TABLA, ID);
    }

    private void cargarDesdeMapa(Map<String, Object> row) {
        this.idServicio = row.get(ID) != null ? Integer.parseInt(row.get(ID).toString()) : 0;
        this.nombreServicio = row.get(NOMBRE_SERVICIO) != null ? row.get(NOMBRE_SERVICIO).toString() : null;
        this.duracion = row.get(DURACION) != null ? Integer.parseInt(row.get(DURACION).toString()) : 0;
        this.precio = row.get(PRECIO) != null ? Double.parseDouble(row.get(PRECIO).toString()) : 0.0;
    }

    @Override
    public String toString() {
        return idServicio + " - " + nombreServicio + " (" + duracion + " min)";
    }
}
