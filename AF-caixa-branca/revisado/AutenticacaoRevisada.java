
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AutenticacaoRevisada {

    private String ultimoUsuario = "";

    
    private Connection conectar() throws SQLException {

    String endereco =
        "jdbc:sqlserver://localhost:1433;"
        + "databaseName=loja;"
        + "encrypt=true;"
        + "trustServerCertificate=true;"
        + "integratedSecurity=true;";

    return DriverManager.getConnection(endereco);
}


    public boolean autenticar(String usuario, String senha)
            throws SQLException {

        if (usuario == null || usuario.trim().isEmpty()
                || senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException(
                "Usuário e senha devem ser informados."
            );
        }

        String sql = "SELECT nome FROM usuarios "
                   + "WHERE usuario = ? AND senha = ?";

        try (Connection conexao = conectar();
             PreparedStatement comando =
                 conexao.prepareStatement(sql)) {

            comando.setString(1, usuario);
            comando.setString(2, senha);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {
                    ultimoUsuario = resultado.getString("nome");
                    return true;
                }

                ultimoUsuario = "";
                return false;
            }
        }
    }

    public String getUltimoUsuario() {
        return ultimoUsuario;
    }
}

