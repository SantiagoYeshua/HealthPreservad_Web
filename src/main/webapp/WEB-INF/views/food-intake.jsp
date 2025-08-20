<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HealthPreservad - Alimentação</title>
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

        <!-- Formulário para adicionar registro de alimentação -->
        <div class="form-container fade-in">
            <h2>Adicionar Registro de Alimentação</h2>
            <form:form action="${pageContext.request.contextPath}/food-intake/add" method="post" modelAttribute="foodIntake">
                <div class="form-row">
                    <div class="form-group">
                        <form:label path="mealType">Refeição</form:label>
                        <form:input path="mealType" type="text" class="form-control" placeholder="Omelete, Salada, Frango..." required="true"/>
                        <form:errors path="mealType" cssClass="error-message"/>
                    </div>
                    
                    <div class="form-group">
                        <form:label path="calories">Calorias</form:label>
                        <form:input path="calories" type="number" min="0" class="form-control" placeholder="350"/>
                        <form:errors path="calories" cssClass="error-message"/>
                    </div>
                </div>
                
                <div class="action-buttons">
                    <button type="submit" class="btn btn-primary">Adicionar</button>
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Voltar</a>
                </div>
            </form:form>
        </div>

        <!-- Tabela de registros de alimentação -->
        <div class="table-container fade-in">
            <div class="table-header">
                <h2>Registro de Alimentação</h2>
            </div>
            
            <c:choose>
                <c:when test="${not empty foodIntakes}">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Usuário</th>
                                <th>Refeição</th>
                                <th>Calorias</th>
                                <th>Data</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="foodIntake" items="${foodIntakes}">
                                <tr>
                                    <td>${foodIntake.id}</td>
                                    <td>${foodIntake.user.id}</td>
                                    <td>${foodIntake.mealType}</td>
                                    <td>${foodIntake.calories}</td>
                                    <td>${foodIntake.date}</td>
                                    <td>
                                        <form action="${pageContext.request.contextPath}/food-intake/delete/${foodIntake.id}" 
                                              method="post" style="display: inline;" 
                                              onsubmit="return confirm('Tem certeza que deseja excluir este registro?')">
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
                        <p>Nenhum registro de alimentação encontrado. Adicione seu primeiro registro usando o formulário acima.</p>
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
            const mealType = document.querySelector('input[name="mealType"]').value.trim();
            const calories = document.querySelector('input[name="calories"]').value;
            
            if (!mealType) {
                alert('Tipo de refeição é obrigatório');
                e.preventDefault();
                return;
            }
            
            if (calories && calories < 0) {
                alert('Calorias não pode ser negativo');
                e.preventDefault();
                return;
            }
            
            if (calories && calories > 5000) {
                alert('Valor de calorias parece muito alto. Verifique se está correto.');
                if (!confirm('Deseja continuar mesmo assim?')) {
                    e.preventDefault();
                    return;
                }
            }
        });

        // Sugestões de refeições
        const mealInput = document.querySelector('input[name="mealType"]');
        const mealSuggestions = [
            'Café da manhã', 'Almoço', 'Jantar', 'Lanche da manhã', 'Lanche da tarde',
            'Omelete', 'Salada', 'Frango grelhado', 'Peixe', 'Arroz e feijão',
            'Frutas', 'Iogurte', 'Sanduíche', 'Sopa', 'Macarrão'
        ];
        
        mealInput.addEventListener('input', function() {
            // Implementar autocomplete simples se necessário
        });
    </script>
</body>
</html>

