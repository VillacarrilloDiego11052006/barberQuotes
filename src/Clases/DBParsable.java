/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Clases;

import BBDD.ConectorBD;
import java.util.List;

/**
 *
 * @author PcVIP
 */
public interface DBParsable {

    int readUObject(ConectorBD con) throws Exception;

    int writeUObject(ConectorBD con) throws Exception;

    int writeNewUObject(ConectorBD con) throws Exception;

    Object readNewUObject(ConectorBD con) throws Exception;

    List<Object> readUObjects(ConectorBD con) throws Exception;

    int deleteUObject(ConectorBD con) throws Exception;

    void setUValueAt(int index, Object value) throws Exception;

    int getNextUId(ConectorBD con) throws Exception;
}
