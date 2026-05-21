package BBDD;

import IO.IOConnector;

public class DatosConexion {

    public static final String DefaultIpServidorBD = "5.45.163.43";
    public static final String DefaultTipoBD = ConectorBD.TIPO_MYSQL;
    public static final int DefaultPuertoBD = 110;
    public static final String DefaultNombreBD = "dgaresc1105_BBDD";
    public static final String DefaultUsuarioBD = "dgaresc1105";
    public static final String DefaultPasswordBD = "dgaresc1105_1";

    public static final String DefaultTipoSFTP = IOConnector.TIPO_SFTP_JSCH;
    public static final String DefaultIpServidorSFTP = "5.45.163.43";
    public static final int DefaultPuertoSFTP = 9000;
    public static final String DefaultUsuarioSFTP = "dgaresc1105";
    public static final String DefaultPasswordSFTP = "dgaresc1105_1";

    private static DatosConexion instancia;

    public String tipoBD;
    public String ipServidorBD;
    public int puertoBD;
    public String nombreBD;
    public String usuarioBD;
    public String passwordBD;

    public String tipoSFTP;
    public String ipServidorSFTP;
    public int puertoSFTP;
    public String usuarioSFTP;
    public String passwordSFTP;

    private DatosConexion() {
        this.tipoBD = DefaultTipoBD;
        this.ipServidorBD = DefaultIpServidorBD;
        this.puertoBD = DefaultPuertoBD;
        this.nombreBD = DefaultNombreBD;
        this.usuarioBD = DefaultUsuarioBD;
        this.passwordBD = DefaultPasswordBD;

        this.tipoSFTP = DefaultTipoSFTP;
        this.ipServidorSFTP = DefaultIpServidorSFTP;
        this.puertoSFTP = DefaultPuertoSFTP;
        this.usuarioSFTP = DefaultUsuarioSFTP;
        this.passwordSFTP = DefaultPasswordSFTP;
    }

    public static synchronized DatosConexion getInstancia() {
        if (instancia == null) {
            instancia = new DatosConexion();
        }
        return instancia;
    }

    public static void reset() {
        DatosConexion d = getInstancia();

        d.tipoBD = DefaultTipoBD;
        d.ipServidorBD = DefaultIpServidorBD;
        d.puertoBD = DefaultPuertoBD;
        d.nombreBD = DefaultNombreBD;
        d.usuarioBD = DefaultUsuarioBD;
        d.passwordBD = DefaultPasswordBD;

        d.tipoSFTP = DefaultTipoSFTP;
        d.ipServidorSFTP = DefaultIpServidorSFTP;
        d.puertoSFTP = DefaultPuertoSFTP;
        d.usuarioSFTP = DefaultUsuarioSFTP;
        d.passwordSFTP = DefaultPasswordSFTP;
    }
}
