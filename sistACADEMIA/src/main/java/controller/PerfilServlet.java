/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.AlunoDAO;
import dao.HistoricoDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Aluno;
import model.Historico;
import util.CalculadoraIMC;

/**
 * Servlet (Controller) para o Módulo de Perfil do Aluno (RF04).
 */
public class PerfilServlet extends HttpServlet {

    private AlunoDAO alunoDAO = new AlunoDAO();
    private HistoricoDAO historicoDAO = new HistoricoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            // 1. Buscar os dados do Aluno (RF04 - Visualização)
            Aluno aluno = alunoDAO.findById(id);
            
            if (aluno == null) {
                // Aluno não existe, volta para a lista
                response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
                return;
            }
            
            // 2. Calcular o IMC (RF04 - Cálculo)
            String imcValor = CalculadoraIMC.calcular(aluno.getPeso(), aluno.getAltura());
            String imcClassificacao = CalculadoraIMC.getClassificacao(imcValor);
            
            // 3. Buscar o Histórico (RF04 - Histórico)
            List<Historico> historicos = historicoDAO.findByAlunoId(id);
            
            // 4. Enviar tudo para a JSP
            request.setAttribute("aluno", aluno);
            request.setAttribute("imcValor", imcValor);
            request.setAttribute("imcClassificacao", imcClassificacao);
            request.setAttribute("historicos", historicos);
            
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/perfil/perfil.jsp");
            dispatcher.forward(request, response);
            
        } catch (NumberFormatException e) {
            System.err.println("ID de aluno inválido para o perfil.");
            response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
        }
    }
}