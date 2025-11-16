/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet (Controller) para o Módulo Dashboard (RF02).
 */
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // O filtro de autenticação (AuthenticationFilter) já protegeu esta URL.
        // Se chegamos aqui, o usuário está logado.
        
        // Apenas encaminha para a página JSP do dashboard.
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}
