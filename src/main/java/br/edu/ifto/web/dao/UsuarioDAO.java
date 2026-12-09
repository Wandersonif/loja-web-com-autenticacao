package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    public Usuario autenticar(String email, String senha) {
        if (email == null || senha == null || email.isBlank() || senha.isBlank()) {
            return null;
        }
        String sql = "SELECT id, nome, email FROM usuario WHERE ativo AND LOWER(email) = LOWER(?) AND senha = crypt(?, senha)";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, email.trim());
            stmt.setString(2, senha);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNome(rs.getString("nome"));
                    usuario.setEmail(rs.getString("email"));
                    return usuario;
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao consultar usuário", e);
        }
    }
}
