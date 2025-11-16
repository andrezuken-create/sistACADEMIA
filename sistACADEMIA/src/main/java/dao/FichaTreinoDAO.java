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
import model.FichaTreino;
import util.ConexaoDB;

/**
 * DAO para a entidade FichaTreino.
 * RNF02: Lógica de persistência com JDBC.
 * RF05: Módulo de Fichas de Treino.
 */
public class FichaTreinoDAO {

    /**
     * Adiciona um novo exercício à ficha de um aluno.
     * RF05: Criar/Adicionar exercício à ficha.
     * * @param ficha O objeto FichaTreino preenchido.
     */
    public void create(FichaTreino ficha) {
        String sql = "INSERT INTO ficha_treino (aluno_id, dia_semana, agrupamento_muscular, " +
                     "exercicio, series, repeticoes, observacao) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, ficha.getAlunoId());
            stmt.setString(2, ficha.getDiaSemana());
            stmt.setString(3, ficha.getAgrupamentoMuscular());
            stmt.setString(4, ficha.getExercicio());
            stmt.setString(5, ficha.getSeries());
            stmt.setString(6, ficha.getRepeticoes());
            stmt.setString(7, ficha.getObservacao());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("Erro ao adicionar exercício na ficha: " + e.getMessage());
        }
    }

    /**
     * Lista todos os exercícios da ficha de um aluno.
     * RF05: Listar todos os exercícios da ficha.
     * * @param alunoId O ID do aluno.
     * @return Lista de FichaTreino.
     */
    public List<FichaTreino> findByAlunoId(int alunoId) {
        List<FichaTreino> fichas = new ArrayList<>();
        String sql = "SELECT * FROM ficha_treino WHERE aluno_id = ?";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, alunoId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    FichaTreino ficha = new FichaTreino();
                    ficha.setId(rs.getInt("id"));
                    ficha.setAlunoId(rs.getInt("aluno_id"));
                    ficha.setDiaSemana(rs.getString("dia_semana"));
                    ficha.setAgrupamentoMuscular(rs.getString("agrupamento_muscular"));
                    ficha.setExercicio(rs.getString("exercicio"));
                    ficha.setSeries(rs.getString("series"));
                    ficha.setRepeticoes(rs.getString("repeticoes"));
                    ficha.setObservacao(rs.getString("observacao"));
                    
                    fichas.add(ficha);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar fichas do aluno: " + e.getMessage());
        }
        return fichas;
    }
    
    /**
     * Exclui um exercício específico da ficha.
     * RF05: Excluir um exercício.
     * * @param fichaId O ID do *exercício* (linha da tabela ficha_treino) a ser excluído.
     * @return true se a exclusão foi bem-sucedida.
     */
    public boolean delete(int fichaId) {
        String sql = "DELETE FROM ficha_treino WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, fichaId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir exercício da ficha: " + e.getMessage());
            return false;
        }
    }
    
    // Obs: A edição (Update) não foi explicitamente detalhada no RF05,
    // mas seguiria o mesmo padrão do AlunoDAO.delete e AlunoDAO.create.
}
