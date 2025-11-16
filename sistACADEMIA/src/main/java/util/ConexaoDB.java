/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitária para gerenciar a conexão com o banco de dados JDBC.
 * Padrão Singleton para garantir uma única instância de conexão (ou pool).
 * * RNF01: Persistência com JDBC simples.
 */
public class ConexaoDB {

    // --- Configurações do Banco de Dados ---
private static final String URL = "jdbc:mysql://localhost:3306/sga_db?useSSL=false&serverTimezone=UTC";
private static final String USER = "root"; // SEU USUÁRIO do MySQL
private static final String PASSWORD = "root"; // SUA SENHA do MySQL
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private static Connection connection = null;

    /**
     * Obtém a conexão com o banco de dados.
     * Se a conexão ainda não foi estabelecida, ela é criada.
     * * @return Uma conexão (Connection) com o banco de dados.
     * @throws SQLException Se ocorrer um erro ao conectar.
     */
    public static Connection getConnection() throws SQLException {
        // Garante que o driver foi carregado
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC do MySQL não encontrado!");
            throw new SQLException("Driver não encontrado", e);
        }

        // Tenta conectar
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
                throw e; // Lança a exceção para ser tratada pela camada superior (DAO)
            }
        }
        return connection;
    }

    /**
     * Fecha a conexão ativa.
     * (Em uma aplicação real, usaríamos um Pool de Conexões, 
     * mas para fins didáticos, fechamos manualmente).
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null; // Reseta a conexão
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão: " + e.getMessage());
            }
        }
    }
}
