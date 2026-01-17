package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuariosDAO {
    private String driver = "com.mysql.cj.jdbc.Driver"; 
    private String url = "jdbc:mysql://localhost:3306/loginapp"; 
    private String user = "root";
    private String password = "SENHAAQUI";
    
    // Conexão do banco de dados
    private Connection conectar() throws SQLException, ClassNotFoundException { 
        Class.forName(driver); 
        return DriverManager.getConnection(url, user, password);
    }

    // --- 1. Método de Validação de Login ---
    public boolean validarLogin(String username, String senha) {
        String sql = "SELECT * FROM usuarios WHERE username = ? AND senha = ?";
        
        try (Connection con = conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, senha);
            
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next(); // Retorna true se encontrar a combinação
            }
            
        } catch (SQLException e) {
            System.err.println("Erro SQL ao validar login: " + e.getMessage());
            return false;
        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver JDBC não encontrado. " + e.getMessage());
            return false;
        }
    }
    
    // --- 2. Método de Criação de Novo Usuário ---
    public boolean criarUsuario(String username, String senha) {
        String sql = "INSERT INTO usuarios (username, senha) VALUES (?, ?)";
        
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, senha); 

            int linhasAfetadas = ps.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            // Se o usuário já existir (chave única), esta exceção será lançada.
            System.err.println("Erro SQL ao cadastrar usuário (pode ser duplicidade): " + e.getMessage());
            return false;
        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver JDBC não encontrado. " + e.getMessage());
            return false;
        }
    }
}