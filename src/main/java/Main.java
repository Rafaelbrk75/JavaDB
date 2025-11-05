import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String sql = "CREATE TABLE IF NOT EXISTS autor (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(255) NOT NULL" +
                ");";

        try (
                Connection conexao = ConecxaoBanco.getConecxao();
                Statement veiculo = conexao.createStatement();
                ) {

            veiculo.execute(sql);
            System.out.println("Tabela criada com sucesso!");
            int resultadoEsperado = veiculo.executeUpdate("INSERT INTO autor (nome) VALUES ('Alex');");
            System.out.println(resultadoEsperado);

        }catch (SQLException e) {
            System.out.println("Houve um erro com o banco!");
        }

        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite um nome: ");
        String nome = leitor.nextLine();

        String sqlInsert = "INSERT INTO autor (nome) VALUES (?);";

        try (
                Connection conexao = ConecxaoBanco.getConecxao();
                PreparedStatement veiculoSeguro = conexao.prepareStatement(sqlInsert);
        ){
            veiculoSeguro.setString(1, nome);

            int insertExecutados = veiculoSeguro.executeUpdate();
            System.out.println(insertExecutados + "Autores criados!");

        }catch (SQLException erro){
            System.out.println("Erro para realizar o insert!");
        }
    }
}
