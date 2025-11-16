<%-- 
    Document   : perfil
    Created on : 16 de nov. de 2025, 16:10:14
    Author     : andre
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <!-- Aluno, imcValor, imcClassificacao, historicos vêm do PerfilServlet -->
    <title>Perfil de ${aluno.nome} - SGA</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
        <h1>SGA - Perfil do Aluno</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/aluno?action=listar">Gerenciar Alunos</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Sair</a>
        </nav>
    </header>

    <div class="container">
        <h2>${aluno.nome}</h2>
        
        <div class="perfil-container">
            <!-- Coluna 1: Dados e Ficha -->
            <div>
                <!-- RF04 (Visualização) -->
                <div class="perfil-dados">
                    <h3>Dados Cadastrais</h3>
                    <p><strong>Idade:</strong> ${aluno.idade} anos</p>
                    <p><strong>Peso:</strong> ${String.format("%.2f", aluno.peso)} kg</p>
                    <p><strong>Altura:</strong> ${String.format("%.2f", aluno.altura)} m</p>
                    <p><strong>Endereço:</strong> ${empty aluno.endereco ? 'N/A' : aluno.endereco}</p>
                    <p><strong>E-mail:</strong> ${empty aluno.email ? 'N/A' : aluno.email}</p>
                    <p><strong>Telefone:</strong> ${empty aluno.telefone ? 'N/A' : aluno.telefone}</p>
                    <p><strong>Emergência:</strong> ${empty aluno.telefoneEmergencia ? 'N/A' : aluno.telefoneEmergencia}</p>
                    <p><strong>Frequência:</strong> ${aluno.frequenciaSemanal} dias/semana</p>
                </div>
                
                <!-- RF04 (Acesso às Fichas) -->
                <div class="perfil-ficha" style="margin-top: 20px;">
                    <h3>Ficha de Treino</h3>
                    <p>Gerenciar os exercícios e treinos deste aluno.</p>
                    <a href="${pageContext.request.contextPath}/ficha?action=gerenciar&alunoId=${aluno.id}" class="btn btn-primary">
                        Gerenciar Ficha (RF05)
                    </a>
                </div>
            </div>
            
            <!-- Coluna 2: IMC e Histórico -->
            <div>
                <!-- RF04 (Cálculo de IMC) -->
                <div class="perfil-imc">
                    <h3>IMC</h3>
                    <h4>${imcValor}</h4>
                    <p style="color: <c:choose>
                            <c:when test='${imcClassificacao == "Normal"}'>green</c:when>
                            <c:when test='${imcClassificacao == "Abaixo do peso"}'>orange</c:when>
                            <c:otherwise>red</c:otherwise>
                         </c:choose>;">
                        ${imcClassificacao}
                    </p>
                </div>
                
                <!-- RF04 (Histórico) -->
                <div class="perfil-historico" style="margin-top: 20px;">
                    <h3>Histórico de Alterações (RF06)</h3>
                    <c:choose>
                        <c:when test="${not empty historicos}">
                            <c:forEach var="h" items="${historicos}">
                                <div class="historico-item">
                                    <p>${h.descricao}</p>
                                    <small>
                                        Em: ${h.dataHoraFormatada} 
                                        (Por: ${empty h.nomeUsuario ? 'Sistema' : h.nomeUsuario})
                                    </small>
                                </div>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <p>Nenhum histórico registrado para este aluno.</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>