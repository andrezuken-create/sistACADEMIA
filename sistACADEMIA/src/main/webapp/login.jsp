<%-- 
    Document   : login
    Created on : 16 de nov. de 2025, 16:22:49
    Author     : andre
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - SGA</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="login-container">
        <div class="login-header">
            <h2>SGA - Sistema de Gestão de Academia</h2>
        </div>
        
        <form class="form-container" action="${pageContext.request.contextPath}/login" method="POST">
            
            <!-- Exibe mensagem de erro, se houver (RF01) -->
            <c:if test="${not empty errorMessage}">
                <div class="error-message">
                    <p>${errorMessage}</p>
                </div>
            </c:if>

            <div class="form-group">
                <label for="email">E-mail</label>
                <input type="email" id="email" name="email" value="admin@academia.com" required>
            </div>
            
            <div class="form-group">
                <label for="senha">Senha</label>
                <input type="password" id="senha" name="senha" value="admin" required>
            </div>
            
            <button type="submit" class="btn btn-primary" style="width: 100%;">Entrar</button>
        </form>
    </div>

</body>
</html>
