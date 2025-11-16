<%-- 
    Document   : listar
    Created on : 16 de nov. de 2025, 16:06:38
    Author     : andre
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gerenciar Alunos - SGA</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
        <h1>SGA - Gerenciar Alunos</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/aluno?action=cadastrar" class="btn btn-success">Novo Aluno</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Sair</a>
        </nav>
    </header>

    <div class="container">
        
        <!-- RF03 (Busca) -->
        <form action="${pageContext.request.contextPath}/aluno" method="GET" class="form-container" style="padding: 10px 0;">
            <input type="hidden" name="action" value="listar">
            <div class="form-group" style="display: flex; gap: 10px;">
                <input type="search" name="busca" placeholder="Buscar aluno por nome..." value="${param.busca}">
                <button type="submit" class="btn btn-primary">Buscar</button>
            </div>
        </form>

        <h2>Lista de Alunos (RF03)</h2>
        <table class="data-table">
            <thead>
                <tr>
                    <th>Nome</th>
                    <th>E-mail</th>
                    <th>Telefone</th>
                    <th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <!-- Loop JSTL para exibir os alunos (RNF02: View) -->
                <c:forEach var="aluno" items="${listaAlunos}">
                    <tr>
                        <td>${aluno.nome}</td>
                        <td>${aluno.email}</td>
                        <td>${aluno.telefone}</td>
                        <td class="btn-group">
                            <!-- RF04 (Ver Perfil) -->
                            <a href="${pageContext.request.contextPath}/perfil?id=${aluno.id}" class="btn btn-primary">Ver Perfil</a>
                            <!-- RF03 (Editar) -->
                            <a href="${pageContext.request.contextPath}/aluno?action=editar&id=${aluno.id}" class="btn btn-secondary">Editar</a>
                            <!-- RF03 (Excluir) -->
                            <a href="${pageContext.request.contextPath}/aluno?action=excluir&id=${aluno.id}" 
                               class="btn btn-danger" 
                               onclick="return confirm('Atenção: Excluir um aluno também removerá todas as suas fichas de treino. Deseja continuar?');">
                               Excluir
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                
                <c:if test="${empty listaAlunos}">
                    <tr>
                        <td colspan="4" style="text-align: center;">
                            <c:if test="${not empty param.busca}">
                                Nenhum aluno encontrado para a busca "${param.busca}".
                            </c:if>
                            <c:if test="${empty param.busca}">
                                Nenhum aluno cadastrado ainda.
                            </c:if>
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
