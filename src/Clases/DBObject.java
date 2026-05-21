package Clases;

import IO.IOConnector;

public abstract class DBObject implements DBParsable {

    protected static IOConnector ioCon = null;
    protected javax.swing.ImageIcon icon;

    public javax.swing.ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(javax.swing.ImageIcon icon) {
        this.icon = icon;
    }

    public static IOConnector getIoCon() {
        return ioCon;
    }

    public static void setIoCon(IOConnector ioConector) {
        ioCon = ioConector;
    }
}