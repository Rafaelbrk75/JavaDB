import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConecxaoBanco {
    public static Connection getConecxao() {

        Connection conexao =  null;
        String url = "jdbc:h2:./biblioteca_db";
        String user = "root";
        String password = "";

        try {
            DriverManager.getConnection(url, user, password);
        }catch (SQLException e){
            System.out.println("Erro ao conectar no banco de dados" + e);
        }

        return conexao;
    }
}
