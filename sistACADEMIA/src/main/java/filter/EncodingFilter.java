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

/**
 * Filtro para garantir que todas as requisições e respostas
 * usem o encoding UTF-8, evitando problemas com acentuação.
 */
@WebFilter("/*") // Aplica a todos os padrões de URL
public class EncodingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Método de inicialização (pode ser deixado vazio)
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        // Define o encoding para requisições (dados de formulário)
        request.setCharacterEncoding("UTF-8");
        
        // Define o encoding para respostas (páginas JSP)
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        // Continua o processamento da requisição
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Método de destruição (pode ser deixado vazio)
    }
}
