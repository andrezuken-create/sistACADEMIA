/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.AlunoDAO;
import dao.FichaTreinoDAO;
import dao.HistoricoDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Aluno;
import model.FichaTreino;
import model.Usuario;

/**
 * Servlet (Controller) para o Módulo de Fichas de Treino (RF05).
 */
public class FichaServlet extends HttpServlet {

    private FichaTreinoDAO fichaDAO = new FichaTreinoDAO();
    private AlunoDAO alunoDAO = new AlunoDAO();
    private HistoricoDAO historicoDAO = new HistoricoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        if (action == null) {
            action = "gerenciar"; // Ação padrão
        }

        try {
            if (action.equals("gerenciar")) {
                mostrarGerenciadorFicha(request, response);
            } else if (action.equals("excluir")) {
                excluirExercicio(request, response);
            }
        } catch (Exception e) {
            System.err.println("Erro no FichaServlet (doGet): " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // POST é usado apenas para adicionar novo exercício
        String action = request.getParameter("action");
        
        if (action != null && action.equals("adicionar")) {
            adicionarExercicio(request, response);
        } else {
            // Se ação for inválida, volta para a lista de alunos
            response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
        }
    }

    /**
     * RF05: Mostra a página de gerenciamento com o formulário e a lista.
     */
    private void mostrarGerenciadorFicha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int alunoId = Integer.parseInt(request.getParameter("alunoId"));
        
        // 1. Busca o aluno (para mostrar o nome)
        Aluno aluno = alunoDAO.findById(alunoId);
        if (aluno == null) {
            response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
            return;
        }
        
        // 2. Busca a ficha existente
        List<FichaTreino> ficha = fichaDAO.findByAlunoId(alunoId);
        
        // 3. Envia para a JSP
        request.setAttribute("aluno", aluno);
        request.setAttribute("ficha", ficha);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/ficha/gerenciar.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * RF05: Adiciona um novo exercício à ficha.
     */
    private void adicionarExercicio(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int alunoId = Integer.parseInt(request.getParameter("alunoId"));
        
        FichaTreino novoExercicio = new FichaTreino();
        novoExercicio.setAlunoId(alunoId);
        novoExercicio.setDiaSemana(request.getParameter("diaSemana"));
        novoExercicio.setAgrupamentoMuscular(request.getParameter("agrupamento"));
        novoExercicio.setExercicio(request.getParameter("exercicio"));
        novoExercicio.setSeries(request.getParameter("series"));
        novoExercicio.setRepeticoes(request.getParameter("repeticoes"));
        novoExercicio.setObservacao(request.getParameter("observacao"));
        
        fichaDAO.create(novoExercicio);
        
        // RF06: Registrar histórico
        int usuarioId = getUsuarioIdLogado(request);
        Aluno aluno = alunoDAO.findById(alunoId); // Precisa do nome
        historicoDAO.registrar(alunoId, usuarioId, "Exercício '" + novoExercicio.getExercicio() + "' adicionado à ficha de " + aluno.getNome() + ".");
        
        // Redireciona de volta para a página da ficha
        response.sendRedirect(request.getContextPath() + "/ficha?action=gerenciar&alunoId=" + alunoId);
    }

    /**
     * RF05: Exclui um exercício da ficha.
     */
    private void excluirExercicio(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int fichaId = Integer.parseInt(request.getParameter("fichaId"));
        int alunoId = Integer.parseInt(request.getParameter("alunoId")); // Necessário para o redirect
        
        fichaDAO.delete(fichaId);
        
        // RF06: Registrar histórico
        int usuarioId = getUsuarioIdLogado(request);
        Aluno aluno = alunoDAO.findById(alunoId);
        historicoDAO.registrar(alunoId, usuarioId, "Exercício da ficha de " + aluno.getNome() + " foi removido.");

        // Redireciona de volta para a página da ficha
        response.sendRedirect(request.getContextPath() + "/ficha?action=gerenciar&alunoId=" + alunoId);
    }
    
    /**
     * Helper para pegar o ID do usuário logado (para o RF06).
     */
    private int getUsuarioIdLogado(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
            if (usuario != null) {
                return usuario.getId();
            }
        }
        return 0;
    }
}
