/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Historico;
import util.ConexaoDB;

/**
 * DAO para a entidade Historico.
 * RNF02: Lógica de persistência com JDBC.
 * RF06: Módulo de Histórico.
 */
public class HistoricoDAO {

    /**
     * Método auxiliar para registrar uma nova entrada de histórico.
     * Este método é usado pelos Servlets para simplificar o RF06.
     * * @param alunoId ID do aluno relacionado.
     * @param usuarioId ID do usuário que fez a ação (pode ser 0 se for 'sistema').
     * @param descricao Ação realizada.
     */
    public void registrar(int alunoId, int usuarioId, String descricao) {
        String sql = "INSERT INTO historico (aluno_id, usuario_id, descricao) VALUES (?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, alunoId);
            stmt.setInt(2, usuarioId); // Se 0, o BD deve aceitar (ou tratar)
            stmt.setString(3, descricao);
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("Erro ao registrar histórico: " + e.getMessage());
        }
    }
    
    /**
     * Busca o histórico de um aluno específico.
     * RF04: Exibir o histórico no perfil.
     * * @param alunoId O ID do aluno.
     * @return Uma lista de objetos Historico.
     */
    public List<Historico> findByAlunoId(int alunoId) {
        List<Historico> historicos = new ArrayList<>();
        // JOIN opcional para buscar o nome do usuário (se necessário)
        String sql = "SELECT h.*, u.nome as nome_usuario " +
                     "FROM historico h " +
                     "LEFT JOIN usuario u ON h.usuario_id = u.id " +
                     "WHERE h.aluno_id = ? ORDER BY h.data_hora DESC";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, alunoId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Historico historico = new Historico();
                    historico.setId(rs.getInt("id"));
                    historico.setAlunoId(rs.getInt("aluno_id"));
                    historico.setUsuarioId(rs.getInt("usuario_id"));
                    historico.setDescricao(rs.getString("descricao"));
                    historico.setDataHora(rs.getTimestamp("data_hora"));
                    historico.setNomeUsuario(rs.getString("nome_usuario")); // Do JOIN
                    
                    historicos.add(historico);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar histórico do aluno: " + e.getMessage());
        }
        
        return historicos;
    }
}
