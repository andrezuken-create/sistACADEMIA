/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UsuarioDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Usuario;
import util.PasswordUtil;

/**
 * Servlet (Controller) para Módulo de Autenticação (RF01).
 * RNF02: Servlet que gerencia o fluxo.
 */
public class LoginServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // O GET é usado para o Logout (RF01)
        String action = request.getServletPath(); // Pega a URL (/login ou /logout)

        if (action.equals("/logout")) {
            HttpSession session = request.getSession(false); // Pega a sessão se existir
            if (session != null) {
                session.invalidate(); // Invalida a sessão (desloga)
            }
            // Redireciona para a tela de login
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        } else {
            // Se for /login via GET, apenas redireciona para a página de login
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // O POST é usado para a tentativa de Login (RF01)
        
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        if (email == null || email.isEmpty() || senha == null || senha.isEmpty()) {
            // Validação básica de campos vazios
            request.setAttribute("errorMessage", "Email e senha são obrigatórios.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // 1. Buscar o usuário pelo email
        Usuario usuario = usuarioDAO.findByEmail(email);

        if (usuario != null) {
            // 2. Usuário encontrado, verificar a senha (RF01: Validação)
            if (PasswordUtil.checkPassword(senha, usuario.getSenhaHash())) {
                // Senha correta!
                // 3. Criar a sessão (RF01: Controle de Sessão)
                HttpSession session = request.getSession(); // Cria uma nova sessão
                session.setAttribute("usuarioLogado", usuario);
                session.setMaxInactiveInterval(30 * 60); // 30 minutos

                // 4. Redirecionar para o Dashboard (RF02)
                response.sendRedirect(request.getContextPath() + "/dashboard");
            } else {
                // Senha incorreta
                request.setAttribute("errorMessage", "Senha inválida.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } else {
            // Usuário (email) não encontrado
            request.setAttribute("errorMessage", "Usuário não encontrado.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}