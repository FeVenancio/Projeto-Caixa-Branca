
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {

        String endereco =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=loja;"
            + "encrypt=true;"
            + "trustServerCertificate=true;"
            + "integratedSecurity=true;";

        try (Connection conexao =
                DriverManager.getConnection(endereco)) {

            System.out.println("Conexao realizada com sucesso!");
            System.out.println("Banco: " + conexao.getCatalog());

        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco:");
            e.printStackTrace();
        }
    }
}
