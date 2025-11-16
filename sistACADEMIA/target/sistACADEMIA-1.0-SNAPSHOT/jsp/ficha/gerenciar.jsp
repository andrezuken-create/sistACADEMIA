<%-- 
    Document   : gerenciar
    Created on : 16 de nov. de 2025, 16:09:41
    Author     : andre
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <!-- Aluno e Ficha vêm do FichaServlet -->
    <title>Ficha de ${aluno.nome} - SGA</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
        <h1>SGA - Gerenciar Ficha de Treino</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/aluno?action=listar">Gerenciar Alunos</a>
            <a href="${pageContext.request.contextPath}/perfil?id=${aluno.id}">Voltar ao Perfil</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Sair</a>
        </nav>
    </header>
    
    <div class="container">
        <h2>Ficha de: ${aluno.nome} (RF05)</h2>
        
        <!-- Formulário para Adicionar (RF05 - Criar) -->
        <h3>Adicionar Novo Exercício</h3>
        <form class="ficha-form" action="${pageContext.request.contextPath}/ficha" method="POST">
            <input type="hidden" name="action" value="adicionar">
            <input type="hidden" name="alunoId" value="${aluno.id}">
            
            <div class="ficha-grid">
                <div class="form-group">
                    <label for="diaSemana">Dia da Semana</label>
                    <select id="diaSemana" name="diaSemana" required>
                        <option value="Segunda">Segunda</option>
                        <option value="Terca">Terça</option>
                        <option value="Quarta">Quarta</option>
                        <option value="Quinta">Quinta</option>
                        <option value="Sexta">Sexta</option>
                        <option value="Sabado">Sábado</option>
                        <option value="Domingo">Domingo</option>
                        <option value="Geral">Geral (A/B/C)</option>
                    </select>
                </div>
                <div class="form-group">
                    <label for="agrupamento">Grupo Muscular</label>
                    <select id="agrupamento" name="agrupamento" required>
                        <option value="Peito">Peito</option>
                        <option value="Costas">Costas</option>
                        <option value="Pernas">Pernas (Quadríceps)</option>
                        <option value="Posterior">Pernas (Posterior)</option>
                        <option value="Biceps">Bíceps</option>
                        <option value="Triceps">Tríceps</option>
                        <option value="Ombro">Ombro</option>
                        <option value="Abdomen">Abdômen</option>
                        <option value="Outro">Outro</option>
                    </select>
                </div>
                <div class="form-group">
                    <label for="exercicio">Exercício</label>
                    <input type="text" id="exercicio" name="exercicio" required>
                </div>
                <div class="form-group">
                    <label for="series">Séries</label>
                    <input type="text" id="series" name="series" placeholder="ex: 4">
                </div>
                <div class="form-group">
                    <label for="repeticoes">Repetições</label>
                    <input type="text" id="repeticoes" name="repeticoes" placeholder="ex: 10-12">
                </div>
                <div class="form-group">
                    <label for="observacao">Observações</label>
                    <input type="text" id="observacao" name="observacao" placeholder="ex: Carga leve">
                </div>
            </div>
            <button type="submit" class="btn btn-success">Adicionar à Ficha</button>
        </form>
        
        <!-- Listagem da Ficha (RF05 - Listar) -->
        <h3>Ficha Atual</h3>
        
        <c:choose>
            <c:when test="${not empty ficha}">
                <div class="dashboard-menu"> <!-- Reutilizando a classe do dashboard para o grid -->
                    <c:forEach var="item" items="${ficha}">
                        <div class="ficha-item">
                            <div class="ficha-item-header">
                                <h4>${item.exercicio}</h4>
                                <small>${item.diaSemana} - ${item.agrupamentoMuscular}</small>
                            </div>
                            <div class="ficha-item-body">
                                <p><strong>Séries:</strong> ${item.series}</p>
                                <p><strong>Repetições:</strong> ${item.repeticoes}</p>
                                <p><strong>Obs:</strong> ${empty item.observacao ? 'N/A' : item.observacao}</p>
                            </div>
                            <div style="text-align: right; margin-top: 10px;">
                                <!-- RF05 (Excluir) -->
                                <a href="${pageContext.request.contextPath}/ficha?action=excluir&fichaId=${item.id}&alunoId=${aluno.id}"
                                   class="btn btn-danger"
                                   onclick="return confirm('Deseja remover este exercício da ficha?');">
                                   Excluir
                                </a>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <p style="text-align: center; padding: 20px; background-color: #f9f9f9; border-radius: 8px;">
                    Nenhum exercício cadastrado para este aluno ainda.
                </p>
            </c:otherwise>
        </c:choose>
        
    </div>
</body>
</html>