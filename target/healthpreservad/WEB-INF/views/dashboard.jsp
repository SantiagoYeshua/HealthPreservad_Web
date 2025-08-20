<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HealthPreservad - Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="header">
        <h1>HealthPreservad</h1>
    </div>

    <div class="container">
        <div class="dashboard-container fade-in">
            <h2 class="dashboard-title">Resumo de Atividades e Saúde</h2>
            
            <div class="dashboard-buttons">
                <a href="${pageContext.request.contextPath}/physical-data" class="btn btn-primary dashboard-btn">
                    Dados Físicos
                </a>
                
                <a href="${pageContext.request.contextPath}/activities" class="btn btn-primary dashboard-btn">
                    Atividade
                </a>
                
                <a href="${pageContext.request.contextPath}/food-intake" class="btn btn-primary dashboard-btn">
                    Alimentação
                </a>
                
                <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger dashboard-btn">
                    Sair
                </a>
            </div>
        </div>
    </div>

    <script>
        // Adicionar efeito de hover mais suave
        document.querySelectorAll('.dashboard-btn').forEach(function(btn) {
            btn.addEventListener('mouseenter', function() {
                this.style.transform = 'translateY(-3px) scale(1.02)';
            });
            
            btn.addEventListener('mouseleave', function() {
                this.style.transform = 'translateY(0) scale(1)';
            });
        });

        // Verificar se o usuário está logado
        <c:if test="${empty sessionScope.loggedUser}">
            window.location.href = '${pageContext.request.contextPath}/login';
        </c:if>
    </script>
</body>
</html>

