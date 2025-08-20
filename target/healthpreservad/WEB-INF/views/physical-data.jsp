<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HealthPreservad - Dados Físicos</title>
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

        <!-- Formulário para adicionar dados físicos -->
        <div class="form-container fade-in">
            <h2>Adicionar Dados Físicos</h2>
            <form:form action="${pageContext.request.contextPath}/physical-data/add" method="post" modelAttribute="physicalData">
                <div class="form-row">
                    <div class="form-group">
                        <form:label path="heightCm">Altura (cm)</form:label>
                        <form:input path="heightCm" type="number" step="0.01" class="form-control" placeholder="175.5"/>
                        <form:errors path="heightCm" cssClass="error-message"/>
                    </div>
                    
                    <div class="form-group">
                        <form:label path="weightKg">Peso (kg)</form:label>
                        <form:input path="weightKg" type="number" step="0.01" class="form-control" placeholder="70.5"/>
                        <form:errors path="weightKg" cssClass="error-message"/>
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <form:label path="bloodPressure">Pressão Arterial</form:label>
                        <form:input path="bloodPressure" type="text" class="form-control" placeholder="120/80"/>
                        <form:errors path="bloodPressure" cssClass="error-message"/>
                    </div>
                    
                    <div class="form-group">
                        <form:label path="bloodGlucose">Glicemia (mg/dL)</form:label>
                        <form:input path="bloodGlucose" type="number" step="0.01" class="form-control" placeholder="95.0"/>
                        <form:errors path="bloodGlucose" cssClass="error-message"/>
                    </div>
                </div>
                
                <div class="action-buttons">
                    <button type="submit" class="btn btn-primary">Adicionar</button>
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Voltar</a>
                </div>
            </form:form>
        </div>

        <!-- Tabela de dados físicos -->
        <div class="table-container fade-in">
            <div class="table-header">
                <h2>Dados Físicos</h2>
            </div>
            
            <c:choose>
                <c:when test="${not empty physicalDataList}">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Usuário</th>
                                <th>Altura (cm)</th>
                                <th>Peso (kg)</th>
                                <th>Pressão</th>
                                <th>Glicemia</th>
                                <th>Data</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="data" items="${physicalDataList}">
                                <tr>
                                    <td>${data.id}</td>
                                    <td>${data.user.id}</td>
                                    <td>${data.heightCm}</td>
                                    <td>${data.weightKg}</td>
                                    <td>${data.bloodPressure}</td>
                                    <td>${data.bloodGlucose}</td>
                                    <td>${data.date}</td>
                                    <td>
                                        <form action="${pageContext.request.contextPath}/physical-data/delete/${data.id}" 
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
                        <p>Nenhum dado físico encontrado. Adicione seus primeiros dados usando o formulário acima.</p>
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
            const height = document.querySelector('input[name="heightCm"]').value;
            const weight = document.querySelector('input[name="weightKg"]').value;
            
            if (height && (height < 50 || height > 300)) {
                alert('Altura deve estar entre 50 e 300 cm');
                e.preventDefault();
                return;
            }
            
            if (weight && (weight < 20 || weight > 500)) {
                alert('Peso deve estar entre 20 e 500 kg');
                e.preventDefault();
                return;
            }
        });
    </script>
</body>
</html>

