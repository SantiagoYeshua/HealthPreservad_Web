<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HealthPreservad - Atividades</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="header">
        <h1>HealthPreservad</h1>
    </div>

    <div class="container">
        <!-- Mensagens de sucesso e erro -->
        <c:if test="${not empty success}">
            <div class="alert alert-success">${success}</div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>

        <!-- Formulário para adicionar atividade -->
        <div class="form-container fade-in">
            <h2>Adicionar Atividade</h2>
            <form:form action="${pageContext.request.contextPath}/activities/add" method="post" modelAttribute="activity">
                <div class="form-row">
                    <div class="form-group">
                        <form:label path="activityType">Tipo de Atividade</form:label>
                        <form:input path="activityType" type="text" class="form-control" placeholder="Corrida, Caminhada, Natação..." required="true"/>
                        <form:errors path="activityType" cssClass="error-message"/>
                    </div>
                    
                    <div class="form-group">
                        <form:label path="durationMinutes">Duração (minutos)</form:label>
                        <form:input path="durationMinutes" type="number" min="1" class="form-control" placeholder="30"/>
                        <form:errors path="durationMinutes" cssClass="error-message"/>
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <form:label path="caloriesBurned">Calorias Queimadas</form:label>
                        <form:input path="caloriesBurned" type="number" min="0" class="form-control" placeholder="350"/>
                        <form:errors path="caloriesBurned" cssClass="error-message"/>
                    </div>
                </div>
                
                <div class="action-buttons">
                    <button type="submit" class="btn btn-primary">Adicionar</button>
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Voltar</a>
                </div>
            </form:form>
        </div>

        <!-- Tabela de atividades -->
        <div class="table-container fade-in">
            <div class="table-header">
                <h2>Registro de Atividades</h2>
            </div>
            
            <c:choose>
                <c:when test="${not empty activities}">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Usuário</th>
                                <th>Tipo de Atividade</th>
                                <th>Duração</th>
                                <th>Calorias</th>
                                <th>Data</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="activity" items="${activities}">
                                <tr>
                                    <td>${activity.id}</td>
                                    <td>${activity.user.id}</td>
                                    <td>${activity.activityType}</td>
                                    <td>${activity.durationMinutes}</td>
                                    <td>${activity.caloriesBurned}</td>
                                    <td>${activity.date}</td>
                                    <td>
                                        <form action="${pageContext.request.contextPath}/activities/delete/${activity.id}" 
                                              method="post" style="display: inline;" 
                                              onsubmit="return confirm('Tem certeza que deseja excluir esta atividade?')">
                                            <button type="submit" class="btn btn-danger btn-sm">Excluir</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <div style="padding: 40px; text-align: center; color: #666;">
                        <p>Nenhuma atividade encontrada. Adicione sua primeira atividade usando o formulário acima.</p>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <script>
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

        // Verificar se o usuário está logado
        <c:if test="${empty sessionScope.loggedUser}">
            window.location.href = '${pageContext.request.contextPath}/login';
        </c:if>

        // Adicionar validação de formulário
        document.querySelector('form').addEventListener('submit', function(e) {
            const activityType = document.querySelector('input[name="activityType"]').value.trim();
            const duration = document.querySelector('input[name="durationMinutes"]').value;
            const calories = document.querySelector('input[name="caloriesBurned"]').value;
            
            if (!activityType) {
                alert('Tipo de atividade é obrigatório');
                e.preventDefault();
                return;
            }
            
            if (duration && duration < 1) {
                alert('Duração deve ser maior que zero');
                e.preventDefault();
                return;
            }
            
            if (calories && calories < 0) {
                alert('Calorias não pode ser negativo');
                e.preventDefault();
                return;
            }
        });

        // Sugestões de atividades
        const activityInput = document.querySelector('input[name="activityType"]');
        const suggestions = ['Corrida', 'Caminhada', 'Natação', 'Ciclismo', 'Musculação', 'Yoga', 'Pilates', 'Futebol', 'Basquete', 'Tênis'];
        
        activityInput.addEventListener('input', function() {
            // Implementar autocomplete simples se necessário
        });
    </script>
</body>
</html>

