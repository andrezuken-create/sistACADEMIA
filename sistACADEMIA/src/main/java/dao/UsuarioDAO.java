/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Usuario;
import util.ConexaoDB;

/**
 * DAO para a entidade Usuario.
 * RNF02: Lógica de persistência com JDBC.
 * RF01: Validação de credenciais.
 */
public class UsuarioDAO {

    /**
     * Busca um usuário pelo email (para o login).
     * * @param email O email do usuário.
     * @return Um objeto Usuario se encontrado, ou null se não encontrado.
     */
    public Usuario findByEmail(String email) {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        Usuario usuario = null;

        // try-with-resources garante que a conexão e o statement sejam fechados
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNome(rs.getString("nome"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setSenhaHash(rs.getString("senha_hash"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar usuário por e-mail: " + e.getMessage());
            // Em uma aplicação real, logaríamos o erro
        }
        
        return usuario;
    }
}