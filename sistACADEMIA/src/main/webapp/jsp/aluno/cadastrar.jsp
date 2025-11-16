<%-- 
    Document   : cadastro
    Created on : 16 de nov. de 2025, 16:06:08
    Author     : andre
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastrar Aluno - SGA</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
        <h1>SGA - Novo Aluno</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/aluno?action=listar">Gerenciar Alunos</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Sair</a>
        </nav>
    </header>

    <div class="container">
        <h2>Formulário de Cadastro (RF03)</h2>
        
        <form class="form-container" action="${pageContext.request.contextPath}/aluno" method="POST">
            <!-- 
              Campo oculto 'action' para dizer ao Servlet o que fazer no POST.
              (RNF02: Controller gerencia o fluxo)
            -->
            <input type="hidden" name="action" value="cadastrar">
            
            <div class="form-group">
                <label for="nome">Nome Completo</label>
                <input type="text" id="nome" name="nome" required>
            </div>
            
            <div class="form-group" style="display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 15px;">
                <div>
                    <label for="idade">Idade</label>
                    <input type="number" id="idade" name="idade" required>
                </div>
                 <div>
                    <label for="peso">Peso (kg)</label>
                    <input type="number" id="peso" name="peso" step="0.01" placeholder="ex: 80.50" required>
                </div>
                 <div>
                    <label for="altura">Altura (m)</label>
                    <input type="number" id="altura" name="altura" step="0.01" placeholder="ex: 1.75" required>
                </div>
            </div>

            <div class="form-group">
                <label for="endereco">Endereço Completo</label>
                <input type="text" id="endereco" name="endereco">
            </div>

            <div class="form-group" style="display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 15px;">
                <div>
                    <label for="email">E-mail</label>
                    <input type="email" id="email" name="email">
                </div>
                <div>
                    <label for="telefone">Telefone</label>
                    <input type="text" id="telefone" name="telefone">
                </div>
                <div>
                    <label for="telefoneEmergencia">Telefone de Emergência</label>
                    <input type="text" id="telefoneEmergencia" name="telefoneEmergencia">
                </div>
            </div>
            
            <div class="form-group">
                <label for="frequencia">Frequência Semanal (dias)</label>
                <select id="frequencia" name="frequencia" required>
                    <option value="1">1 dia</option>
                    <option value="2">2 dias</option>
                    <option value="3" selected>3 dias</option>
                    <option value="4">4 dias</option>
                    <option value="5">5 dias</option>
                    <option value="6">6 dias</option>
                    <option value="7">7 dias</option>
                </select>
            </div>
            
            <button type="submit" class="btn btn-success">Salvar Cadastro</button>
            <a href="${pageContext.request.contextPath}/aluno?action=listar" class="btn btn-secondary">Cancelar</a>
        </form>
    </div>
</body>
</html>
