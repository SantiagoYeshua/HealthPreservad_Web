<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HealthPreservad - Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="header">
        <h1>HealthPreservad</h1>
    </div>

    <div class="login-container fade-in">
        <div class="login-box">
            <h2>Seja bem-vindo!</h2>
            
            <!-- Mensagens de sucesso e erro -->
            <c:if test="${not empty success}">
                <div class="alert alert-success">${success}</div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>

            <!-- Formulário de Login -->
            <form action="${pageContext.request.contextPath}/login" method="post" id="loginForm">
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" class="form-control" required>
                </div>
                
                <div class="form-group">
                    <label for="password">Senha</label>
                    <input type="password" id="password" name="password" class="form-control" required>
                </div>
                
                <div class="checkbox-container">
                    <input type="checkbox" id="showPassword">
                    <label for="showPassword">Ver senha</label>
                </div>
                
                <button type="submit" class="btn btn-primary">Acessar</button>
            </form>

            <div class="separator">ou</div>

            <!-- Botão para mostrar formulário de registro -->
            <button type="button" class="btn btn-success" onclick="showRegisterForm()">Registrar-se</button>

            <!-- Formulário de Registro (inicialmente oculto) -->
            <div id="registerFormContainer" style="display: none; margin-top: 20px;">
                <h3>Criar Nova Conta</h3>
                <form:form action="${pageContext.request.contextPath}/register" method="post" modelAttribute="user">
                    <div class="form-group">
                        <form:label path="email">Email</form:label>
                        <form:input path="email" type="email" class="form-control" required="true"/>
                        <form:errors path="email" cssClass="error-message"/>
                    </div>
                    
                    <div class="form-group">
                        <form:label path="password">Senha</form:label>
                        <form:password path="password" class="form-control" required="true"/>
                        <form:errors path="password" cssClass="error-message"/>
                    </div>
                    
                    <button type="submit" class="btn btn-success">Registrar</button>
                    <button type="button" class="btn btn-secondary" onclick="hideRegisterForm()">Cancelar</button>
                </form:form>
            </div>
        </div>
    </div>

    <script>
        // Função para mostrar/ocultar senha
        document.getElementById('showPassword').addEventListener('change', function() {
            const passwordField = document.getElementById('password');
            passwordField.type = this.checked ? 'text' : 'password';
        });

        // Funções para mostrar/ocultar formulário de registro
        function showRegisterForm() {
            document.getElementById('loginForm').style.display = 'none';
            document.getElementById('registerFormContainer').style.display = 'block';
            document.querySelector('.separator').style.display = 'none';
            document.querySelector('.btn-success').style.display = 'none';
        }

        function hideRegisterForm() {
            document.getElementById('loginForm').style.display = 'block';
            document.getElementById('registerFormContainer').style.display = 'none';
            document.querySelector('.separator').style.display = 'block';
            document.querySelector('.btn-success').style.display = 'inline-block';
        }

        // Auto-hide alerts after 5 seconds
        setTimeout(function() {
            const alerts = document.querySelectorAll('.alert');
            alerts.forEach(function(alert) {
                alert.style.opacity = '0';
                setTimeout(function() {
                    alert.style.display = 'none';
                }, 300);
            });
        }, 5000);
    </script>
</body>
</html>

