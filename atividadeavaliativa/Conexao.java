package atividadeavaliativa;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexao {
    public static Connection abrir() throws SQLException {
        String arquivo = "banco.properties";
        Properties dados = new Properties();
        try {
            FileInputStream entrada = new FileInputStream(arquivo);
            try {
                dados.load(entrada);
            } finally {
                entrada.close();
            }
        } catch (IOException erro) {
            throw new SQLException("não consegui ler a configuração. copia o arquivo de exemplo para " + arquivo + ".", erro);
        }
        String url = dados.getProperty("db.url");
        String usuario = dados.getProperty("db.usuario");
        String senha = dados.getProperty("db.senha");
        if (url == null || usuario == null || senha == null
                || url.trim().isEmpty() || usuario.trim().isEmpty()) {
            throw new SQLException("confere a URL, o usuário e a senha no arquivo de configuração.");
        }
        return DriverManager.getConnection(url.trim(), usuario.trim(), senha);
    }
}
