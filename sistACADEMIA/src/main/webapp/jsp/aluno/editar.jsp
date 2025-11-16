<%-- 
    Document   : editar
    Created on : 16 de nov. de 2025, 16:06:25
    Author     : andre
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Editar Aluno - SGA</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
        <h1>SGA - Editar Aluno</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/aluno?action=listar">Gerenciar Alunos</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Sair</a>
        </nav>
    </header>

    <div class="container">
        <!-- O Aluno foi enviado pelo Servlet (AlunoServlet -> mostrarFormEdicao) -->
        <c:if test="${not empty aluno}">
            <h2>Editando dados de: ${aluno.nome} (RF03)</h2>
            
            <form class="form-container" action="${pageContext.request.contextPath}/aluno" method="POST">
                <input type="hidden" name="action" value="editar">
                <input type="hidden" name="id" value="${aluno.id}">
                
                <div class="form-group">
                    <label for="nome">Nome Completo</label>
                    <input type="text" id="nome" name="nome" value="${aluno.nome}" required>
                </div>
                
                <div class="form-group" style="display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 15px;">
                    <div>
                        <label for="idade">Idade</label>
                        <input type="number" id="idade" name="idade" value="${aluno.idade}" required>
                    </div>
                     <div>
                        <label for="peso">Peso (kg)</label>
                        <input type="number" id="peso" name="peso" step="0.01" value="${aluno.peso}" required>
                    </div>
                     <div>
                        <label for="altura">Altura (m)</label>
                        <input type="number" id="altura" name="altura" step="0.01" value="${aluno.altura}" required>
                    </div>
                </div>

                <div class="form-group">
                    <label for="endereco">Endereço Completo</label>
                    <input type="text" id="endereco" name="endereco" value="${aluno.endereco}">
                </div>

                <div class="form-group" style="display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 15px;">
                    <div>
                        <label for="email">E-mail</label>
                        <input type="email" id="email" name="email" value="${aluno.email}">
                    </div>
                    <div>
                        <label for="telefone">Telefone</label>
                        <input type="text" id="telefone" name="telefone" value="${aluno.telefone}">
                    </div>
                    <div>
                        <label for="telefoneEmergencia">Telefone de Emergência</label>
                        <input type="text" id="telefoneEmergencia" name="telefoneEmergencia" value="${aluno.telefoneEmergencia}">
                    </div>
                </div>
                
                <div class="form-group">
                    <label for="frequencia">Frequência Semanal (dias)</label>
                    <select id="frequencia" name="frequencia" required>
                        <!-- JSTL para selecionar a opção correta -->
                        <c:forEach var="i" begin="1" end="7">
                            <option value="${i}" ${aluno.frequenciaSemanal == i ? 'selected' : ''}>${i} dia(s)</option>
                        </c:forEach>
                    </select>
                </div>
                
                <button type="submit" class="btn btn-success">Salvar Alterações</button>
                <a href="${pageContext.request.contextPath}/aluno?action=listar" class="btn btn-secondary">Cancelar</a>
            </form>
        </c:if>
        
        <c:if test="${empty aluno}">
            <p class="error-message">Aluno não encontrado.</p>
        </c:if>
    </div>
</body>
</html>
