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
import javax.servlet.http.HttpSession;
import model.Aluno;
import model.Usuario;

/**
 * Servlet (Controller) principal para o Módulo de Gestão de Alunos (RF03).
 * Este Servlet controla o CRUD de Alunos.
 */
public class AlunoServlet extends HttpServlet {

    private AlunoDAO alunoDAO = new AlunoDAO();
    private HistoricoDAO historicoDAO = new HistoricoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Usamos um parâmetro "action" para decidir o que fazer
        String action = request.getParameter("action");
        if (action == null) {
            action = "listar"; // Ação padrão
        }

        try {
            switch (action) {
                case "listar":
                    listarAlunos(request, response);
                    break;
                case "cadastrar": // Mostrar o formulário de cadastro
                    mostrarFormCadastro(request, response);
                    break;
                case "editar": // Mostrar o formulário de edição
                    mostrarFormEdicao(request, response);
                    break;
                case "excluir":
                    excluirAluno(request, response);
                    break;
                default:
                    listarAlunos(request, response);
            }
        } catch (Exception e) {
            // Tratar exceções (ex: ID inválido)
            System.err.println("Erro no AlunoServlet (doGet): " + e.getMessage());
            listarAlunos(request, response); // Volta para a lista
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // POST é usado para salvar (cadastrar ou editar)
        String action = request.getParameter("action");

        try {
            if (action.equals("cadastrar")) {
                cadastrarAluno(request, response);
            } else if (action.equals("editar")) {
                editarAluno(request, response);
            }
        } catch (Exception e) {
            System.err.println("Erro no AlunoServlet (doPost): " + e.getMessage());
            // Se der erro, volta para a lista
            response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
        }
    }

    /**
     * RF03 (Listagem e Busca): Busca os alunos e encaminha para a JSP.
     */
    private void listarAlunos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String busca = request.getParameter("busca");
        List<Aluno> listaAlunos = alunoDAO.findAll(busca);
        request.setAttribute("listaAlunos", listaAlunos);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/aluno/listar.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * RF03 (Cadastro): Apenas exibe o formulário.
     */
    private void mostrarFormCadastro(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/aluno/cadastrar.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * RF03 (Editar): Busca o aluno pelo ID e exibe o formulário de edição.
     */
    private void mostrarFormEdicao(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Aluno aluno = alunoDAO.findById(id);
        
        if (aluno == null) {
            // Aluno não encontrado, volta para a lista
            response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
            return;
        }
        
        request.setAttribute("aluno", aluno);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/aluno/editar.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * RF03 (Cadastro - Salvar): Pega os dados do POST e salva.
     */
    private void cadastrarAluno(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Aluno aluno = new Aluno();
        aluno.setNome(request.getParameter("nome"));
        aluno.setIdade(Integer.parseInt(request.getParameter("idade")));
        aluno.setPeso(Double.parseDouble(request.getParameter("peso")));
        aluno.setAltura(Double.parseDouble(request.getParameter("altura")));
        aluno.setEndereco(request.getParameter("endereco"));
        aluno.setEmail(request.getParameter("email"));
        aluno.setTelefone(request.getParameter("telefone"));
        aluno.setTelefoneEmergencia(request.getParameter("telefoneEmergencia"));
        aluno.setFrequenciaSemanal(Integer.parseInt(request.getParameter("frequencia")));
        
        int novoId = alunoDAO.create(aluno);
        
        // RF06: Registrar histórico
        if (novoId > 0) {
            int usuarioId = getUsuarioIdLogado(request);
            historicoDAO.registrar(novoId, usuarioId, "Aluno(a) '" + aluno.getNome() + "' foi cadastrado(a).");
        }
        
        // Redireciona para a lista (evita re-submit do formulário)
        response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
    }

    /**
     * RF03 (Editar - Salvar): Pega os dados do POST e atualiza.
     */
    private void editarAluno(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Aluno aluno = alunoDAO.findById(id); // Pega os dados antigos (para RF06)
        String nomeAntigo = aluno.getNome();
        
        // Atualiza o objeto aluno com os novos dados
        aluno.setNome(request.getParameter("nome"));
        aluno.setIdade(Integer.parseInt(request.getParameter("idade")));
        aluno.setPeso(Double.parseDouble(request.getParameter("peso")));
        aluno.setAltura(Double.parseDouble(request.getParameter("altura")));
        aluno.setEndereco(request.getParameter("endereco"));
        aluno.setEmail(request.getParameter("email"));
        aluno.setTelefone(request.getParameter("telefone"));
        aluno.setTelefoneEmergencia(request.getParameter("telefoneEmergencia"));
        aluno.setFrequenciaSemanal(Integer.parseInt(request.getParameter("frequencia")));
        
        boolean sucesso = alunoDAO.update(aluno);
        
        // RF06: Registrar histórico
        if (sucesso) {
            int usuarioId = getUsuarioIdLogado(request);
            historicoDAO.registrar(id, usuarioId, "Dados do(a) aluno(a) '" + nomeAntigo + "' foram atualizados.");
        }
        
        response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
    }

    /**
     * RF03 (Excluir): Remove o aluno.
     */
    private void excluirAluno(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Aluno aluno = alunoDAO.findById(id); // Pega antes de excluir, para o histórico
        
        boolean sucesso = alunoDAO.delete(id);
        
        // RF06: Registrar histórico
        if (sucesso) {
            int usuarioId = getUsuarioIdLogado(request);
            // Nota: O aluno_id ainda existe no histórico, mesmo que o aluno seja deletado
            // (Graças ao ON DELETE CASCADE, as fichas e históricos seriam deletados, 
            // mas o registro do histórico da exclusão não funcionaria se esperássemos).
            // Para manter o histórico da exclusão, o ideal é não usar ON DELETE CASCADE
            // no histórico, ou fazer "soft delete" (mas isso foge do escopo).
            // Por simplicidade, apenas registramos.
            historicoDAO.registrar(id, usuarioId, "Aluno(a) '" + aluno.getNome() + "' foi excluído(a).");
        }
        
        response.sendRedirect(request.getContextPath() + "/aluno?action=listar");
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
        return 0; // Se não achar, registra como 'Sistema' (ID 0)
    }
}
