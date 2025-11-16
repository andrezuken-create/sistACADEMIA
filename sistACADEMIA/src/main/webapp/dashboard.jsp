<%-- 
    Document   : dashboard
    Created on : 16 de nov. de 2025, 16:22:20
    Author     : andre
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- 
  (RF01: Controle de Sessão) 
  Esta verificação é uma segurança extra, mas o Filtro (AuthenticationFilter)
  é a forma correta e principal de proteção.
-->
<c:if test="${empty sessionScope.usuarioLogado}">
    <% response.sendRedirect(request.getContextPath() + "/login.jsp"); %>
</c:if>

<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - SGA</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <header>
        <h1>SGA - Dashboard</h1>
        <nav>
            Olá, <strong>${sessionScope.usuarioLogado.nome}</strong>
            <!-- RF01 (Logout) -->
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Sair</a>
        </nav>
    </header>

    <div class="container">
        <h2>Acesso Rápido (RF02)</h2>
        
        <div class="dashboard-menu">
            <!-- RF03 (Tela de Cadastro) -->
            <div class="dashboard-card">
                <h3>Cadastrar Novo Aluno</h3>
                <p>Registrar um novo membro na academia.</p>
                <a href="${pageContext.request.contextPath}/aluno?action=cadastrar" class="btn btn-success">Cadastrar</a>
            </div>
            
            <!-- RF03 (Tela de Listagem) -->
            <div class="dashboard-card">
                <h3>Gerenciar Alunos</h3>
                <p>Listar, editar, excluir ou ver perfis dos alunos existentes.</p>
                <a href="${pageContext.request.contextPath}/aluno?action=listar" class="btn btn-primary">Gerenciar</a>
            </div>
        </div>
    </div>

</body>
</html>
