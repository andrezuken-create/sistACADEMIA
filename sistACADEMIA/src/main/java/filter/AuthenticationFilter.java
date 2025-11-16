/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Usuario;

/**
 * Filtro de autenticação para proteger páginas restritas.
 * RF01: Controle de Sessão.
 * * Este filtro intercepta requisições e verifica se o usuário está logado
 * antes de permitir o acesso a páginas protegidas.
 */
@WebFilter
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Inicialização
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession(false); // Não cria uma nova sessão

        // Pega a URL que o usuário está tentando acessar
        String requestURI = request.getRequestURI();

        // Verifica se o usuário está na sessão E se a URL não é a de login
        Usuario usuarioLogado = (session != null) ? (Usuario) session.getAttribute("usuarioLogado") : null;

        // Permite o acesso a recursos públicos (login, css, js, etc.)
        boolean isLoginRequest = requestURI.endsWith("/login.jsp") || requestURI.endsWith("/login");
        boolean isPublicResource = requestURI.contains("/css/") || requestURI.contains("/js/");

        if (usuarioLogado != null || isLoginRequest || isPublicResource) {
            // Usuário está logado ou está acessando uma página pública
            // Segue o fluxo normal
            chain.doFilter(request, response);
        } else {
            // Usuário não está logado e tenta acessar uma página protegida
            // Redireciona para o login
            System.out.println("Acesso negado (sem sessão): " + requestURI);
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {
        // Finalização
    }
}