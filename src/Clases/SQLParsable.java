/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
/**
 * Interfaz MySQLParsable. Permite que la clase que la implemente pueda leer y escribir
 * en una base de datos MySQL
 */
package Clases;

import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author jaime
 */
public interface SQLParsable {

    /**
     * Lee los valores de un registro del resultset y se los asigna al objeto
     * actual
     *
     * @param rs ResultSet a utilizar. Debe estar inicializado (rs.next())
     * @return Devuelve 0 si todo es correcto o un valor negativo en caso de
     * error.
     * @throws SQLException Si hay error lanza la excepción pertinente
     */
    abstract int readObject(ResultSet rs) throws Exception;

    /**
     * Modifica el registro correspondiente de la BD con lo valores de este
     * objeto. Update.
     *
     * @param con Conexión a utilizar.
     * @return Devuelve 0 si todo es correcto o un valor negativo en caso de
     * error.
     * @throws SQLException SQLException Si hay error lanza la excepción
     * pertinente
     */
    abstract int writeObject(Connection con) throws Exception;

    /**
     * Crea un nuevo registro en la BD con los datos del objeto.
     *
     * @param con Conexión a utilizar.
     * @return Devuelve 0 si todo es correcto o un valor negativo en caso de
     * error.
     * @throws SQLException Si hay error lanza la excepción pertinente
     */
    abstract int writeNewObject(Connection con) throws Exception;

    /**
     * Crea un objeto con los datos del registro del resultset.
     *
     * @param rs ResultSet a utilizar. Debe estar inicializado (rs.next())
     * @return Devuelve 0 si todo es correcto o un valor negativo en caso de
     * error.
     * @throws SQLException Si hay error lanza la excepción pertinente
     */
    abstract Object readNewObject(ResultSet rs) throws Exception;

    /**
     * Obtiene todos los objetos de este tipo de la base de datos.
     * @param con
     * @return
     * @throws SQLException 
     */
    abstract  ArrayList<Object> readObjects(Connection con)
            throws Exception;

}

