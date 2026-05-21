/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import BBDD.ConectorBD;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cita extends DBObject {

    public static final String TABLA = "cita";
    public static final String ID = "idCita";
    public static final String FECHA = "fecha";
    public static final String HORA_INICIO = "horaInicio";
    public static final String HORA_FIN = "horaFin";
    public static final String ESTADO_CITA = "estadoCita";
    public static final String ID_CLIENTE = "idCliente";
    public static final String ID_PELUQUERO = "idPeluquero";
    public static final String ID_SERVICIO = "idServicio";

    private int idCita;
    private Date fecha;
    private Time horaInicio;
    private Time horaFin;
    private String estadoCita;
    private int idCliente;
    private int idPeluquero;
    private int idServicio;

    public Cita() {
    }

    public Cita(int idCita, Date fecha, Time horaInicio, Time horaFin, String estadoCita,
            int idCliente, int idPeluquero, int idServicio) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estadoCita = estadoCita;
        this.idCliente = idCliente;
        this.idPeluquero = idPeluquero;
        this.idServicio = idServicio;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Time getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Time horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Time getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Time horaFin) {
        this.horaFin = horaFin;
    }

    public String getEstadoCita() {
        return estadoCita;
    }

    public void setEstadoCita(String estadoCita) {
        this.estadoCita = estadoCita;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdPeluquero() {
        return idPeluquero;
    }

    public void setIdPeluquero(int idPeluquero) {
        this.idPeluquero = idPeluquero;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    @Override
    public int readUObject(ConectorBD con) throws Exception {
        Map<String, Object> row = con.selectById(TABLA, ID, this.idCita);

        if (row == null) {
            return -1;
        }

        cargarDesdeMapa(row);
        return 0;
    }

    @Override
    public int writeUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();

        data.put(FECHA, formatearFechaBD(fecha));
        data.put(HORA_INICIO, formatearHoraBD(horaInicio));
        data.put(HORA_FIN, formatearHoraBD(horaFin));
        data.put(ESTADO_CITA, estadoCita);
        data.put(ID_CLIENTE, idCliente);
        data.put(ID_PELUQUERO, idPeluquero);
        data.put(ID_SERVICIO, idServicio);

        con.update(TABLA, ID, data, this.idCita);
        return 0;
    }

    @Override
    public int writeNewUObject(ConectorBD con) throws Exception {
        Map<String, Object> data = new HashMap<>();

        data.put(FECHA, formatearFechaBD(fecha));
        data.put(HORA_INICIO, formatearHoraBD(horaInicio));
        data.put(HORA_FIN, formatearHoraBD(horaFin));
        data.put(ESTADO_CITA, estadoCita);
        data.put(ID_CLIENTE, idCliente);
        data.put(ID_PELUQUERO, idPeluquero);
        data.put(ID_SERVICIO, idServicio);

        int nuevoId = con.insert(TABLA, ID, data);
        this.idCita = nuevoId;

        return 0;
    }

    @Override
    public Object readNewUObject(ConectorBD con) throws Exception {
        Cita cita = new Cita();
        cita.setIdCita(this.idCita);
        cita.readUObject(con);
        return cita;
    }

    @Override
    public List<Object> readUObjects(ConectorBD con) throws Exception {
        List<Object> citas = new ArrayList<>();
        List<Map<String, Object>> rows = con.selectAll(TABLA);

        for (Map<String, Object> row : rows) {
            Cita cita = new Cita();
            cita.cargarDesdeMapa(row);
            citas.add(cita);
        }

        return citas;
    }

    @Override
    public int deleteUObject(ConectorBD con) throws Exception {
        con.delete(TABLA, ID, this.idCita);
        return 0;
    }

    @Override
    public void setUValueAt(int index, Object value) throws Exception {
        switch (index) {
            case 1:
                this.fecha = convertirFecha(value);
                break;
            case 2:
                this.horaInicio = convertirHora(value);
                break;
            case 3:
                this.horaFin = convertirHora(value);
                break;
            case 4:
                this.estadoCita = value.toString();
                break;
            case 5:
                this.idCliente = Integer.parseInt(value.toString());
                break;
            case 6:
                this.idPeluquero = Integer.parseInt(value.toString());
                break;
            case 7:
                this.idServicio = Integer.parseInt(value.toString());
                break;
            default:
                throw new Exception("Columna no encontrada en Cita.");
        }
    }

    @Override
    public int getNextUId(ConectorBD con) throws Exception {
        return con.getNextId(TABLA, ID);
    }

    private void cargarDesdeMapa(Map<String, Object> row) {
        this.idCita = row.get(ID) != null ? Integer.parseInt(row.get(ID).toString()) : 0;
        this.fecha = convertirFecha(row.get(FECHA));
        this.horaInicio = convertirHora(row.get(HORA_INICIO));
        this.horaFin = convertirHora(row.get(HORA_FIN));
        this.estadoCita = row.get(ESTADO_CITA) != null ? row.get(ESTADO_CITA).toString() : null;
        this.idCliente = row.get(ID_CLIENTE) != null ? Integer.parseInt(row.get(ID_CLIENTE).toString()) : 0;
        this.idPeluquero = row.get(ID_PELUQUERO) != null ? Integer.parseInt(row.get(ID_PELUQUERO).toString()) : 0;
        this.idServicio = row.get(ID_SERVICIO) != null ? Integer.parseInt(row.get(ID_SERVICIO).toString()) : 0;
    }

    private Date convertirFecha(Object valor) {
        try {
            if (valor == null) {
                return null;
            }

            if (valor instanceof java.sql.Date) {
                return new Date(((java.sql.Date) valor).getTime());
            }

            if (valor instanceof java.sql.Timestamp) {
                return new Date(((java.sql.Timestamp) valor).getTime());
            }

            if (valor instanceof Date) {
                return (Date) valor;
            }

            String texto = valor.toString().trim();

            if (texto.isEmpty()) {
                return null;
            }

            try {
                return java.sql.Date.valueOf(texto);
            } catch (Exception e) {
            }

            try {
                return new SimpleDateFormat("yyyy-MM-dd").parse(texto);
            } catch (Exception e) {
            }

            try {
                return new SimpleDateFormat("dd/MM/yyyy").parse(texto);
            } catch (Exception e) {
            }

            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private Time convertirHora(Object valor) {
        try {
            if (valor == null) {
                return null;
            }

            if (valor instanceof Time) {
                return (Time) valor;
            }

            if (valor instanceof java.sql.Timestamp) {
                return new Time(((java.sql.Timestamp) valor).getTime());
            }

            if (valor instanceof java.util.Date) {
                return new Time(((java.util.Date) valor).getTime());
            }

            String texto = valor.toString().trim();

            if (texto.isEmpty()) {
                return null;
            }

            if (texto.contains(" ")) {
                texto = texto.substring(texto.indexOf(" ") + 1);
            }

            if (texto.contains(".")) {
                texto = texto.substring(0, texto.indexOf("."));
            }

            if (texto.length() == 5) {
                texto += ":00";
            }

            if (!texto.matches("\\d{2}:\\d{2}:\\d{2}")) {
                return null;
            }

            return Time.valueOf(texto);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String formatearFechaBD(Date fecha) {
        if (fecha == null) {
            return null;
        }

        return new SimpleDateFormat("yyyy-MM-dd").format(fecha);
    }

    private String formatearHoraBD(Time hora) {
        if (hora == null) {
            return null;
        }

        return new SimpleDateFormat("HH:mm:ss").format(hora);
    }
}
