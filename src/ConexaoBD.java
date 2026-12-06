import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Responsável por abrir a conexão com o MySQL. Ajuste USUARIO e SENHA. */
public class ConexaoBD {
    private static final String URL =
        "jdbc:mysql://localhost:3306/agenda_telefonica?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
