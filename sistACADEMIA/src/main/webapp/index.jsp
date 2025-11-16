<%-- 
    Document   : index
    Created on : 16 de nov. de 2025, 16:23:01
    Author     : andre
--%>

<%--
    Este arquivo (o "welcome-file" definido no web.xml) serve apenas
    para redirecionar o usuário da raiz do projeto ("/") para a tela de login.
--%>
<%
    response.sendRedirect(request.getContextPath() + "/login.jsp");
%>
