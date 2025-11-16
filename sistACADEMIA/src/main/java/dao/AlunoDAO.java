/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Aluno;
import util.ConexaoDB;

/**
 * DAO para a entidade Aluno.
 * RNF02: Lógica de persistência com JDBC.
 * RF03: Módulo de Gestão de Alunos (CRUD).
 */
public class AlunoDAO {

    /**
     * Cria um novo aluno no banco de dados.
     * RF03: Tela de Cadastro de Aluno.
     * * @param aluno O objeto Aluno preenchido.
     * @return O ID do aluno gerado pelo banco.
     */
    public int create(Aluno aluno) {
        String sql = "INSERT INTO aluno (nome, idade, peso, altura, endereco, email, telefone, telefone_emergencia, frequencia_semanal) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int generatedId = 0;
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.setDouble(3, aluno.getPeso());
            stmt.setDouble(4, aluno.getAltura());
            stmt.setString(5, aluno.getEndereco());
            stmt.setString(6, aluno.getEmail());
            stmt.setString(7, aluno.getTelefone());
            stmt.setString(8, aluno.getTelefoneEmergencia());
            stmt.setInt(9, aluno.getFrequenciaSemanal());
            
            stmt.executeUpdate();
            
            // Recupera o ID gerado
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar aluno: " + e.getMessage());
        }
        return generatedId;
    }

    /**
     * Busca todos os alunos, com filtro opcional por nome.
     * RF03: Tela de Listagem de Alunos e Funcionalidade de Busca.
     * * @param busca Termo de busca (pode ser vazio ou null).
     * @return Lista de Alunos.
     */
    public List<Aluno> findAll(String busca) {
        List<Aluno> alunos = new ArrayList<>();
        // SQL dinâmico para a busca
        String sql = "SELECT * FROM aluno";
        if (busca != null && !busca.trim().isEmpty()) {
            sql += " WHERE nome LIKE ?";
        }
        sql += " ORDER BY nome";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            if (busca != null && !busca.trim().isEmpty()) {
                stmt.setString(1, "%" + busca + "%");
            }
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    alunos.add(mapResultSetToAluno(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar alunos: " + e.getMessage());
        }
        return alunos;
    }

    /**
     * Busca um aluno específico pelo ID.
     * RF04: Módulo de Perfil do Aluno.
     * * @param id O ID do aluno.
     * @return Um objeto Aluno ou null.
     */
    public Aluno findById(int id) {
        String sql = "SELECT * FROM aluno WHERE id = ?";
        Aluno aluno = null;
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    aluno = mapResultSetToAluno(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar aluno por ID: " + e.getMessage());
        }
        return aluno;
    }

    /**
     * Atualiza os dados de um aluno.
     * RF03: Ações por Aluno (Editar).
     * * @param aluno O objeto Aluno com dados atualizados.
     * @return true se a atualização foi bem-sucedida.
     */
    public boolean update(Aluno aluno) {
        String sql = "UPDATE aluno SET nome = ?, idade = ?, peso = ?, altura = ?, " +
                     "endereco = ?, email = ?, telefone = ?, telefone_emergencia = ?, " +
                     "frequencia_semanal = ? WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.setDouble(3, aluno.getPeso());
            stmt.setDouble(4, aluno.getAltura());
            stmt.setString(5, aluno.getEndereco());
            stmt.setString(6, aluno.getEmail());
            stmt.setString(7, aluno.getTelefone());
            stmt.setString(8, aluno.getTelefoneEmergencia());
            stmt.setInt(9, aluno.getFrequenciaSemanal());
            stmt.setInt(10, aluno.getId());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar aluno: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exclui um aluno do banco.
     * RF03: Ações por Aluno (Excluir).
     * * @param id O ID do aluno a ser excluído.
     * @return true se a exclusão foi bem-sucedida.
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM aluno WHERE id = ?";
        
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0; // O ON DELETE CASCADE no DB cuidará das fichas
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir aluno: " + e.getMessage());
            return false;
        }
    }

    /**
     * Método auxiliar para mapear um ResultSet para um objeto Aluno.
     */
    private Aluno mapResultSetToAluno(ResultSet rs) throws SQLException {
        Aluno aluno = new Aluno();
        aluno.setId(rs.getInt("id"));
        aluno.setNome(rs.getString("nome"));
        aluno.setIdade(rs.getInt("idade"));
        aluno.setPeso(rs.getDouble("peso"));
        aluno.setAltura(rs.getDouble("altura"));
        aluno.setEndereco(rs.getString("endereco"));
        aluno.setEmail(rs.getString("email"));
        aluno.setTelefone(rs.getString("telefone"));
        aluno.setTelefoneEmergencia(rs.getString("telefone_emergencia"));
        aluno.setFrequenciaSemanal(rs.getInt("frequencia_semanal"));
        return aluno;
    }
}
