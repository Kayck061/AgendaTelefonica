package agenda;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Fábrica de conexões com o MySQL. Ajuste USUARIO e SENHA conforme o seu ambiente. */
public class ConexaoBD {
    private static final String URL =
        "jdbc:mysql://localhost:3306/agenda_telefonica?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String SENHA = "1234";

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
