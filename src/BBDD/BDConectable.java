/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package BBDD;

import IO.IOConnector;

/**
 *
 * @author jaime
 */
public interface BDConectable {

    /**
     * Obtiene el conectorBD
     * @return 
     */
    ConectorBD getConectorBD();

    /**
     * Establece el conectorBD
     * @param conectorBD
     */
    void setConectorBD(ConectorBD conectorBD);

    /**
     * Refresca la interfaz con las nuevas conexiones
     */
    void refresh();

    /**
     * Obtiene el conector SFTP
     * @return 
     */
    IOConnector getIOConnector();

    /**
     * establece el conector SFTP
     *
     * @param connector IOConnector
     */
    void setIOConnector(IOConnector connector);

}
